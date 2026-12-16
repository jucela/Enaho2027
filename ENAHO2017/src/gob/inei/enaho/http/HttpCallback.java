package gob.inei.enaho.http;

public interface HttpCallback {
    void onSuccess(HttpResponse response);

    void onFailure(Exception e);
}
