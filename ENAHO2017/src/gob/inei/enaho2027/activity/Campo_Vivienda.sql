/****** Script para el comando SelectTopNRows de SSMS  ******/
SELECT 
V.anho
,V.Conglome
      ,[Vivienda]
      ,[Manzana]
      ,[NroVivienda]
      ,[TipoVivienda]
      ,[CatVia]
      ,[NombreVia]
      ,[Puerta]
      ,[Interior]
      ,[Piso]
      ,[Mz]
      ,[Lote]
      ,[Km]
      ,[NroBlock]
      ,[Codccpp]
      ,[Nomccpp]
      ,[Telefono]
      ,[EsReemplazo]
      ,[NroReemplazo]
      ,[Apertura]
      ,[NroHogares]
      ,[P101]
      ,[P102A]
      ,[P103]
      ,[P103A]
      ,[P104]
      ,[P104A]
      ,[P104B1]
      ,[P104B2]      
      ,[activo]
	  ,C.TipoSeleccion
  FROM [ENAHO2014_BDCAPTURA].[dbo].[Campo_Vivienda] V
  inner join Campo_Conglomerado C
	on V.Anho=C.Anho and V.Conglome=C.Conglome
  where C.anho='2019' and Telefono is not null and activo=1 and C.TipoSeleccion=3