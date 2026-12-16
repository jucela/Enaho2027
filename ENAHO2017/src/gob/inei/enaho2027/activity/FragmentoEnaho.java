package gob.inei.enaho2027.activity;

import gob.inei.dnce.components.FragmentForm;
import gob.inei.enaho.fragment.AvanzarRetrocederFragment;
import gob.inei.enaho.fragment.FinSeccionFragment;
import gob.inei.enaho.fragment.IncentivosFragment;
import gob.inei.enaho.fragment.MarcoFragment;
import gob.inei.enaho.fragment.PercepcionFuncionarioCampoFragment;
import gob.inei.enaho.fragment.PlantillaFragment;
import gob.inei.enaho.fragment.SeguridadAlimentariaFragment1;
import gob.inei.enaho.fragment.SeguridadAlimentariaFragment2;
import gob.inei.enaho.fragment.SeguridadAlimentariaFragment3;
import gob.inei.enaho.fragment.SeguridadAlimentariaFragment4;
import gob.inei.enaho.fragment.consistencia.ConsistenciaBalanceHogarFragment;
import gob.inei.enaho.fragment.consistencia.ConsistenciaBalanceIngresosFragment;
import gob.inei.enaho.fragment.consistencia.ConsistenciaConsumoPerCapitaFragment;
import gob.inei.enaho.fragment.consistencia.ConsistenciaPreciosExtremosFragment;
import gob.inei.enaho.fragment.enaho01.Cap100_1Fragment_P101;
import gob.inei.enaho.fragment.enaho01.Cap100_2Fragment_P105;
import gob.inei.enaho.fragment.enaho01.Cap100_3Fragment_P110;
import gob.inei.enaho.fragment.enaho01.Cap100_4Fragment_P117;
import gob.inei.enaho.fragment.enaho01.Cap100_5Fragment_P118;
import gob.inei.enaho.fragment.enaho01.Cap100_5_AguaSeguraFragment;
import gob.inei.enaho.fragment.enaho01.Cap200Fragment;
import gob.inei.enaho.fragment.enaho01.Cap200_AFragment;
import gob.inei.enaho.fragment.enaho01.Cap200_BFragment;
import gob.inei.enaho.fragment.enaho01.Cap300Fragment_005_reducido_311_312;
import gob.inei.enaho.fragment.enaho01.Cap400Fragment_006A_reducido_P414;
import gob.inei.enaho.fragment.enaho01.Cap600Fragment;
import gob.inei.enaho.fragment.enaho01.Cap601ConsumoPercapitaFragment;
import gob.inei.enaho.fragment.enaho01.Cap601Fragment;
import gob.inei.enaho.fragment.enaho01.Cap601RecuperacionFragment;
import gob.inei.enaho.fragment.enaho01.Cap602Fragment;
import gob.inei.enaho.fragment.enaho01.Cap603Fragment;
import gob.inei.enaho.fragment.enaho01.Cap604Fragment;
import gob.inei.enaho.fragment.enaho01.Cap605Fragment;
import gob.inei.enaho.fragment.enaho01.Cap606DFragment;
import gob.inei.enaho.fragment.enaho01.Cap606Fragment;
import gob.inei.enaho.fragment.enaho01.Cap607Fragment;
import gob.inei.enaho.fragment.enaho01.Cap609Fragment;
import gob.inei.enaho.fragment.enaho01.Cap610Fragment;
import gob.inei.enaho.fragment.enaho01.Cap611Fragment;
import gob.inei.enaho.fragment.enaho01.Cap612Fragment;
import gob.inei.enaho.fragment.enaho01.Cap612IFragment;
import gob.inei.enaho.fragment.enaho01.Cap700AFragment;
import gob.inei.enaho.fragment.enaho01.Cap700Fragment;
import gob.inei.enaho.fragment.enaho01.Cap800Fragment;
import gob.inei.enaho.fragment.enaho01.CapMigracionFragment;
import gob.inei.enaho.fragment.enaho01.Hogar1Fragment;
import gob.inei.enaho.fragment.enaho01.Vivienda1Fragment;
import gob.inei.enaho.fragment.enaho01.Vivienda2Fragment;
import gob.inei.enaho.fragment.enaho01a.Cap300AFragment_001_P317_ECE;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_001_P300A;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_002_P303;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_003_P310A;
import gob.inei.enaho.fragment.enaho01a.Cap300Fragment_004_P314A;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_001_P400A;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_002_P401C;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_003_P401;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_004_P413B;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_005_P419;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_006_PostCenso;
import gob.inei.enaho.fragment.enaho01a.Cap400Fragment_007_P88;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_001_P501;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_002_P505;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_003A_P516;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_003_P514;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_004A_P521C;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_004B_P522A;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_004_P519;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_005_P523;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_005A_P529H;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_006_P530;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_007_P537;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_008_P538;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_009_P541;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_010_P544;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_011_P545;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_012_P552;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_013_P556;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_014_P557;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_015_P558;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_016_P558A;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_017_P558E;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_018_P558H;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_019_P559;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_020_P560;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_A;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_C;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_D;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_D1;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_E;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_F;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_G;
import gob.inei.enaho.fragment.enaho01a.Cap500Fragment_H;
import gob.inei.enaho.fragment.enaho01a.Caratula01AFragment;
import gob.inei.enaho.fragment.enaho01a.Fin01AFragment;
import gob.inei.enaho.fragment.enaho01b.Caratula01BFragment;
import gob.inei.enaho.fragment.enaho01b.CorrupcionFragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad1Fragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad2Fragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad3Fragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad4Fragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad5Fragment;
import gob.inei.enaho.fragment.enaho01b.Gobernabilidad6Fragment;
import gob.inei.enaho.fragment.enaho01b.GobernabilidadFragment;
import gob.inei.enaho.fragment.enaho01b.PercepcionHogarFragment1;
import gob.inei.enaho.fragment.enaho01b.PercepcionProgramasFragment;
import gob.inei.enaho.fragment.enaho01b.PercepcionProgramasFragment1;
import gob.inei.enaho.fragment.enaho02.Cap2000Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2000Fragment_002;
import gob.inei.enaho.fragment.enaho02.Cap2100Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2200Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2300Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2300Fragment_002;
import gob.inei.enaho.fragment.enaho02.Cap2400Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2500Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2500Fragment_002;
import gob.inei.enaho.fragment.enaho02.Cap2600Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2700Fragment_001;
import gob.inei.enaho.fragment.enaho02.Cap2800AFragment;
import gob.inei.enaho.fragment.enaho02.Cap2800BFragment;
import gob.inei.enaho.fragment.enaho02.Caratula02Fragment;
import gob.inei.enaho.fragment.enaho04.Cap10Fragment_001;
import gob.inei.enaho.fragment.enaho04.Cap10Fragment_002;
import gob.inei.enaho.fragment.enaho04.Cap10Fragment_003;
import gob.inei.enaho.fragment.enaho04.Cap20Fragment_001;
import gob.inei.enaho.fragment.enaho04.Cap20Fragment_002;
import gob.inei.enaho.fragment.enaho04.Cap20Fragment_003;
import gob.inei.enaho.fragment.enaho04.Cap20Fragment_A;
import gob.inei.enaho.fragment.enaho04.Cap30Fragment_001;
import gob.inei.enaho.fragment.enaho04.Cap30Fragment_002;
import gob.inei.enaho.fragment.enaho04.Cap30Fragment_003;
import gob.inei.enaho.fragment.enaho04.Cap30Fragment_A;
import gob.inei.enaho.fragment.enaho04.Cap40Fragment_001;
import gob.inei.enaho.fragment.enaho04.Cap40Fragment_002;
import gob.inei.enaho.fragment.enaho04.Cap40Fragment_003;
import gob.inei.enaho.fragment.enaho04.Cap40Fragment_A;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_001;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_002;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_002A;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_003;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_003A;
import gob.inei.enaho.fragment.enaho04.Cap50Fragment_A;
import gob.inei.enaho.fragment.enaho04.Caratula04Fragment;
import gob.inei.enaho.fragment.supervisor.Hogar0aFragment;
import gob.inei.enaho.fragment.supervisor.Hogar0bFragment1_enaho01;
import gob.inei.enaho.fragment.supervisor.Hogar0bFragment2_enaho01a;
import gob.inei.enaho.fragment.supervisor.Hogar0bFragment3_enaho01b;
import gob.inei.enaho.fragment.supervisor.Hogar0bFragment4_enaho_02_04;
//import gob.inei.enaho.fragment.consistencia.ConsistenciaRelacionPreciosHogarFragment;
import gob.inei.enaho.fragment.supervisor.SupervisorManejoCuestionario;

public enum FragmentoEnaho {
//	COBERTURA(CoberturaFragment.class),
	MARCO(MarcoFragment.class)
	,MARCO1(PlantillaFragment.class)
	,APERTURA_VIVIENDA1(Vivienda1Fragment.class)//modo Campo, Supervisor, reentrevista
	,APERTURA_VIVIENDA2(Vivienda2Fragment.class)//modo Campo, Supervisor, reentrevista
	,APERTURA_HOGAR0A(Hogar0aFragment.class)//modo Supervisor  (visitas)
	,APERTURA_HOGAR0A_(AvanzarRetrocederFragment.class)
	,APERTURA_HOGAR0B1(Hogar0bFragment1_enaho01.class)//modo Supervisor
	,APERTURA_HOGAR0B1_(AvanzarRetrocederFragment.class)
	,APERTURA_HOGAR0B2(Hogar0bFragment2_enaho01a.class)//modo Supervisor
	,APERTURA_HOGAR0B2_(AvanzarRetrocederFragment.class)
	,APERTURA_HOGAR0B3(Hogar0bFragment3_enaho01b.class)//modo Supervisor
	,APERTURA_HOGAR0B3_(AvanzarRetrocederFragment.class)
	,APERTURA_HOGAR0B4(Hogar0bFragment4_enaho_02_04.class)//modo Supervisor
	,APERTURA_HOGAR1(Hogar1Fragment.class)//modo CAMPO, reentrevista (visitas)
//ENAHO01
	,CAP100_1(Cap100_1Fragment_P101.class)//4
	,CAP100_2(Cap100_2Fragment_P105.class)
	,CAP100_3(Cap100_3Fragment_P110.class)
	,CAP100_4(Cap100_4Fragment_P117.class)
	,CAP100_5_AGUA_SEGURA(Cap100_5_AguaSeguraFragment.class)
	,CAP100_5(Cap100_5Fragment_P118.class)
	//,CAP109_1SEG_ALIM(SeguridadAlimentariaFragment1.class)
	,CAP200(Cap200Fragment.class)
	,CAP200_A(Cap200_AFragment.class)//10
	,CAP200_B(Cap200_BFragment.class)
	,CAP200_C(PlantillaFragment.class)//artificio para que no aparezca cap600 al pasar de persona a persona en cap200B
	//,CAP109_2SEG_ALIM(SeguridadAlimentariaFragment2.class)
	,CAP600(Cap600Fragment.class)
	,CAP601(Cap601Fragment.class)
	,CAP601_RECUPERACION(Cap601RecuperacionFragment.class)
	,CAP601P(Cap601ConsumoPercapitaFragment.class)
	,CAP602(Cap602Fragment.class)
	,CAP603(Cap603Fragment.class)
	,CAP604(Cap604Fragment.class)
	,CAP605(Cap605Fragment.class)
	,CAP606(Cap606Fragment.class)
	,CAP606D(Cap606DFragment.class)//20
	,CAP607(Cap607Fragment.class)
	,CAP609(Cap609Fragment.class)
	,CAP610(Cap610Fragment.class)
	,CAP611(Cap611Fragment.class)
	,CAP612(Cap612Fragment.class)
	,CAP612I(Cap612IFragment.class)
	//,CAP109_3SEG_ALIM(SeguridadAlimentariaFragment3.class)
	,CAP700(Cap700Fragment.class)
	,CAP700A(Cap700AFragment.class)
	,CAP800(Cap800Fragment.class)	
//	,CAP900(Cap900Fragment.class)	,
	,CAP109_4SEG_ALIM(SeguridadAlimentariaFragment4.class)
//	,CAPMIGRACION(CapMigracionFragment.class)
//	,CAP300_5(Cap300Fragment_005_reducido_311_312.class)
//	,CAP400_6A(Cap400Fragment_006A_reducido_P414.class)
//	,CAP_TELEFONOS(CapTelefonosFragment.class)
//ENAHO01A	
	,C01A_CARATULA(Caratula01AFragment.class)//30
	,CAP300_1(Cap300Fragment_001_P300A.class)
	,CAP300_2(Cap300Fragment_002_P303.class)
	,CAP300_3(Cap300Fragment_003_P310A.class)
	,CAP300_4(Cap300Fragment_004_P314A.class)
//	,CAP300A_A(Cap300AFragment_A.class)
	,CAP300A_1(Cap300AFragment_001_P317_ECE.class)
	,CAP400_1(Cap400Fragment_001_P400A.class)
	,CAP400_2(Cap400Fragment_002_P401C.class)
	,CAP400_3(Cap400Fragment_003_P401.class)
	,CAP400_4(Cap400Fragment_004_P413B.class)
	,CAP400_5(Cap400Fragment_005_P419.class)//40
	,CAP400_6(Cap400Fragment_006_PostCenso.class)
	
	,CAP400_7(Cap400Fragment_007_P88.class)
	,CAP500_1(Cap500Fragment_001_P501.class)
	,CAP500_A(Cap500Fragment_A.class)
	,CAP500_2(Cap500Fragment_002_P505.class)
	,CAP500_3(Cap500Fragment_003_P514.class)
	,CAP500_C(Cap500Fragment_C.class)
	,CAP500_3A(Cap500Fragment_003A_P516.class)
	,CAP500_D(Cap500Fragment_D.class)
	,CAP500_4(Cap500Fragment_004_P519.class)//I
	,CAP500_D1(Cap500Fragment_D1.class)
	,CAP500_4A(Cap500Fragment_004A_P521C.class)
	,CAP500_E(Cap500Fragment_E.class)
	,CAP500_4B(Cap500Fragment_004B_P522A.class)
	,CAP500_5(Cap500Fragment_005_P523.class)
	,CAP500_5A(Cap500Fragment_005A_P529H.class)
	,CAP500_6(Cap500Fragment_006_P530.class)
	,CAP500_F(Cap500Fragment_F.class)
	,CAP500_7(Cap500Fragment_007_P537.class)
	,CAP500_8(Cap500Fragment_008_P538.class)
	,CAP500_9(Cap500Fragment_009_P541.class)
	,CAP500_10(Cap500Fragment_010_P544.class)
	,CAP500_G(Cap500Fragment_G.class)
    ,CAP500_11(Cap500Fragment_011_P545.class)
	,CAP500_12(Cap500Fragment_012_P552.class)
	,CAP500_13A(Cap500Fragment_H.class)
	,CAP500_13(Cap500Fragment_013_P556.class)//F
	,CAP500_14(Cap500Fragment_014_P557.class)
	,CAP500_15(Cap500Fragment_015_P558.class)
	,CAP500_16(Cap500Fragment_016_P558A.class)
	,CAP500_17(Cap500Fragment_017_P558E.class)	
	,CAP500_18(Cap500Fragment_018_P558H.class)
	,CAP500_19(Cap500Fragment_019_P559.class)
	,CAP500_19A(AvanzarRetrocederFragment.class)//artificio para crear el fragmento CAP500_19 al retroceder desde CAP500_20
	,CAP500_20(Cap500Fragment_020_P560.class)
	,C01A_FIN(Fin01AFragment.class)
	
//ENAHO01B	
	,C01B_CARATULA(Caratula01BFragment.class)	
	,GOBERNABILIDAD(GobernabilidadFragment.class)
	,GOBERNABILIDAD_1(Gobernabilidad1Fragment.class)
	,GOBERNABILIDAD_2(Gobernabilidad2Fragment.class)
	,GOBERNABILIDAD_3(Gobernabilidad3Fragment.class)
	,GOBERNABILIDAD_4(Gobernabilidad4Fragment.class)	
	,GOBERNABILIDAD_5(Gobernabilidad5Fragment.class)
	,GOBERNABILIDAD_6(Gobernabilidad6Fragment.class)
	,CORRUPCION(CorrupcionFragment.class)
	,PERCEPCIONHOGAR1(PercepcionHogarFragment1.class)
	,PERCEPCIONPROGRAMAS(PercepcionProgramasFragment.class)
	,PERCEPCIONPROGRAMAS1(PercepcionProgramasFragment1.class)
	
//ENAHO02	
	,C02_CARATULA(Caratula02Fragment.class)
	,CAP2000_1(Cap2000Fragment_001.class)
	,CAP2000_2(Cap2000Fragment_002.class)
	,CAP2100_1(Cap2100Fragment_001.class)
	,CAP2200_1(Cap2200Fragment_001.class)
	,CAP2300_1(Cap2300Fragment_001.class)
	,CAP2300_2(Cap2300Fragment_002.class)
	,CAP2400_1(Cap2400Fragment_001.class)
	,CAP2500_1(Cap2500Fragment_001.class)
	,CAP2500_2(Cap2500Fragment_002.class)
	,CAP2600_1(Cap2600Fragment_001.class)
	,CAP2700_1(Cap2700Fragment_001.class)	
	,CAP2800_A(Cap2800AFragment.class)
	,CAP2800_B(Cap2800BFragment.class)	
//ENAHO04	
	,C04_CARATULA(Caratula04Fragment.class)
	,CAP10_1A(Cap10Fragment_001.class)
	,CAP10_1A1(Cap10Fragment_002.class)
	,CAP10_1A2(Cap10Fragment_003.class)
	,CAP20_A(Cap20Fragment_A.class)
	,CAP20_1(Cap20Fragment_001.class)
	,CAP20_2(Cap20Fragment_002.class)
	,CAP20_3(Cap20Fragment_003.class)
	,CAP30_A(Cap30Fragment_A.class)
	,CAP30_1(Cap30Fragment_001.class)
	,CAP30_2(Cap30Fragment_002.class)
	,CAP30_3(Cap30Fragment_003.class)	
	,CAP40_A(Cap40Fragment_A.class)
	,CAP40_1(Cap40Fragment_001.class)
	,CAP40_2(Cap40Fragment_002.class)
	,CAP40_3(Cap40Fragment_003.class)
	,CAP50_A(Cap50Fragment_A.class)
	,CAP50_1(Cap50Fragment_001.class)
	,CAP50_2A(Cap50Fragment_002A.class)
	,CAP50_2(Cap50Fragment_002.class)
	,CAP50_3A(Cap50Fragment_003A.class)
	,CAP50_3(Cap50Fragment_003.class)
//Reporte Hogar
	,REPORTE_HOGAR(Caratula02Fragment.class)
//////////////
	,SUP_MANEJO_CUESTIONARIO(SupervisorManejoCuestionario.class)
	//,PRECIOS_CARATULA(ConsistenciaRelacionPreciosHogarFragment.class) //DESCARTADO y reemplazado por PRECIOSEXTREMOS_CARATULA
	,PERCAPITA_CARATULA(ConsistenciaConsumoPerCapitaFragment.class)
	,PRECIOSEXTREMOS_CARATULA(ConsistenciaPreciosExtremosFragment.class)
	//,PRECIOSEXTREMOS2_CARATULA(ReporteExtremosFragment.class)
	,BALANCEHOGAR_CARATULA(ConsistenciaBalanceHogarFragment.class)
	,BALANCEINGRESOS_CARATULA(ConsistenciaBalanceIngresosFragment.class)
	,INCENTIVOS(IncentivosFragment.class)
	,PERCEPCION_FUNCIONARIO(PercepcionFuncionarioCampoFragment.class)
//Agua
	//,AGUA(CapAguaFragment.class)
/////////////
	,FINREPORTES(FinSeccionFragment.class)	
	,FIN(FinSeccionFragment.class)
	;
	
////////////////////////////////////////
	
	private final Class<? extends FragmentForm> clase;
	
	private FragmentoEnaho(Class<? extends FragmentForm> clase) {
		this.clase = clase;
	}
	
	public FragmentForm newInstance() throws InstantiationException, IllegalAccessException {
		return clase.newInstance();
	}
}
