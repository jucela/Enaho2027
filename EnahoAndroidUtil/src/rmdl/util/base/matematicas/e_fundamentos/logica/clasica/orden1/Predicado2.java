package rmdl.util.base.matematicas.e_fundamentos.logica.clasica.orden1;

//Es una condición sobre dos objetos
public interface Predicado2<A,B> {
	boolean valorVerdad(A objeto1, B objeto2);
}
