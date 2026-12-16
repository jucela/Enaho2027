package gob.inei.enaho.http;


public interface ConsultaHoraListener {
	
    void onSuccess(String hora);
    void onFailure(Exception e);
}
