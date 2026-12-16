package gob.inei.enaho.http;

public interface BinaryHttpCallback {
	
    void onSuccess(BinaryHttpResponse response);
    void onFailure(Exception e);
}
