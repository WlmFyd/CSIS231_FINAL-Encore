package com.example.midterm_cinema.service;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import java.net.URI;import java.net.http.*;import java.nio.charset.StandardCharsets;import java.util.Base64;

/** JavaFX-side HTTP transport. It deliberately has no persistence or JDBC operations. */
public final class ApiClient {
    private static final HttpClient HTTP=HttpClient.newHttpClient();
    private static final ObjectMapper JSON=new ObjectMapper().findAndRegisterModules().setVisibility(PropertyAccessor.FIELD,Visibility.ANY);
    private static final String BASE=System.getProperty("encore.api",System.getenv().getOrDefault("ENCORE_API","http://localhost:8081/api"));
    private static volatile String authorization="";
    private ApiClient(){}

    public static void credentials(String username,String password) {
        String normalized=username.trim().toLowerCase(java.util.Locale.ROOT);
        authorization="Basic "+Base64.getEncoder().encodeToString((normalized+":"+password).getBytes(StandardCharsets.UTF_8));
    }

    public static void clearCredentials(){authorization="";}

    public static JsonNode request(String method,String path,Object body) {
        try{HttpRequest.Builder b=HttpRequest.newBuilder(URI.create(BASE+path)).header("Accept","application/json");
            if(!authorization.isEmpty())b.header("Authorization",authorization);
            if (body==null) b.method(method,HttpRequest.BodyPublishers.noBody());
            else b.header("Content-Type","application/json")
                    .method(method,HttpRequest.BodyPublishers.ofString(JSON.writeValueAsString(body)));
            HttpResponse<String> r=HTTP.send(b.build(),HttpResponse.BodyHandlers.ofString());
            if (r.statusCode()<200||r.statusCode()>=300) {
                String message;
                try{
                    message=JSON.readTree(r.body()).path("error").asText(r.body());
                } catch (Exception e) { message=r.body(); }
                throw new IllegalStateException(message.isBlank()?"API request failed ("+r.statusCode()+")":message);
            }
            return r.body().isBlank()?JSON.createObjectNode():JSON.readTree(r.body());
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("API request interrupted.",e);
        } catch (java.io.IOException e) {
            throw new IllegalStateException("Could not reach the Encore API at "+BASE+". Start the Spring server and try again.",e);
        }
    }

    public static <T>T read(JsonNode node,Class<T> type){
        try {
            return JSON.treeToValue(node,type);
        } catch(Exception e) {
            throw new IllegalStateException("Invalid API response for "+type.getSimpleName(),e);
        }
    }

    public static JsonNode json(Object value){ return JSON.valueToTree(value); }
}
