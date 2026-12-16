package gob.inei.enaho.http;

public interface ExportacionListener {
    void onSuccess(String mensaje);
    void onFailure(int statusCode, String response, Exception e);
}
