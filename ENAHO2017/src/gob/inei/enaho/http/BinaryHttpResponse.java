package gob.inei.enaho.http;

public class BinaryHttpResponse {
    private int statusCode;
    private byte[] body;

    public BinaryHttpResponse(int statusCode, byte[] body) {
        this.statusCode = statusCode;
        this.body = body;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public byte[] getBody() {
        return body;
    }
}
