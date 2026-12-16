package gob.inei.enaho.http;

public class HttpException extends Exception {

    private int statusCode;
    private String body;

    public HttpException(int statusCode, String body) {
        super("HTTP " + statusCode);
        this.statusCode = statusCode;
        this.body = body;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getBody() {
        return body;
    }
}
