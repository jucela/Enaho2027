package gob.inei.enaho.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//Fuente: https://docs.oracle.com/javase/tutorial/java/annotations/predefined.html

@Target(
		{ElementType.ANNOTATION_TYPE
			,ElementType.CONSTRUCTOR
			,ElementType.FIELD
			,ElementType.LOCAL_VARIABLE 
			,ElementType.METHOD 
			,ElementType.PACKAGE 
			,ElementType.PARAMETER 
			,ElementType.TYPE 
		})
@Retention(RetentionPolicy.SOURCE)
@Documented
public @interface Observacion {
	public String documento();
	public String observacion();
	public String fecha() default "";
	public String programador() default "";
	public String usuario() default "";
}
