package gob.inei.enaho.http;

import org.json.JSONObject;

public class HttpResponse {
    private int statusCode;
    private String body;

    public HttpResponse() {
    }

    public HttpResponse(int statusCode, String body) {
        this.statusCode = statusCode;
        this.body = body;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public boolean isSuccess() {
        return statusCode >= 200 && statusCode < 300;
    }
    
    public JSONObject getJson() throws Exception {
        return new JSONObject(body);
    }

    public String getErrorMessage() throws Exception {
        return getJson().optString("error_msg");
    }

    public boolean getStatus() throws Exception {
        return getJson().optBoolean("status");
    }

    public String getTag() throws Exception {
        return getJson().optString("tag");
    }
    
    public String getHour() throws Exception {
        return getJson().optString("hora");
    }

    @Override
    public String toString() {
        return "HttpResponse{statusCode=" + statusCode + ", body='" + body + "'}";
    }
}
