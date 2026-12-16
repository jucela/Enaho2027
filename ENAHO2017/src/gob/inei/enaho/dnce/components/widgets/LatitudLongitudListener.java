package gob.inei.enaho.dnce.components.widgets;

public interface LatitudLongitudListener {
	void onSetCoordenadasGPSNoMissing(String latitud, String longitud, boolean existenCoordenadasPreviamente) throws Exception;
}
