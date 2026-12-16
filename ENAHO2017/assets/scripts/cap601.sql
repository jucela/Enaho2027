

select
categoria, count(categoria)
from PRODUCTO
group by categoria

--SI y NO, existentes, por categoria
select
categoria
,sum(n601b_si) as n601b_si
,sum(n601b_no) as n601b_no
from
(
select
SUBSTR(P601A,0,2) as categoria
,SUBSTR(P601A,3,4) as producto
,case when P601B='1' then 1 else 0 end as n601b_si
,case when P601B='2' then 1 else 0 end as n601b_no
, *
from CAMPOENA01_CAP_601
where exists (select * from PRODUCTO where codigo=producto)
and Conglome='1749' and Vivienda='006' and Hogar='2') P
group by categoria


--REPORTE
select *
from
(select
CATEGORIA, count(CATEGORIA) as total
from PRODUCTO
group by CATEGORIA
) P
left join
(select
categoria1
,sum(n601b_si) as n601b_si
,sum(n601b_no) as n601b_no
from
(
select
SUBSTR(P601A,0,2) as categoria1
,SUBSTR(P601A,3,4) as producto
,case when P601B='1' then 1 else 0 end as n601b_si
,case when P601B='2' then 1 else 0 end as n601b_no
from CAMPOENA01_CAP_601
where Conglome='1749' and Vivienda='006' and Hogar='2'
and exists (select * from PRODUCTO where CATEGORIA=categoria1 and CODIGO=producto)) P
group by categoria1
) C
on P.CATEGORIA = C.categoria1
