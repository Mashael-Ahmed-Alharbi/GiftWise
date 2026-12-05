package com.giftwise.api;
import org.junit.jupiter.api.*;
import java.net.*;
import java.net.http.*;
import java.util.regex.*;
import static org.junit.jupiter.api.Assertions.*;
class RecommendationApiTest {
    @Test void rejectsGuestsAndReturnsJsonForSignedInUser() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("giftwise.e2e"));String base=System.getProperty("giftwise.baseUrl","http://localhost:8080/GiftWise");HttpClient c=HttpClient.newBuilder().cookieHandler(new CookieManager(null,CookiePolicy.ACCEPT_ALL)).followRedirects(HttpClient.Redirect.NORMAL).build();
        String url=base+"/api/recommendations?age=23&occasion=2&interest=1&interest=2&budget=150";
        assertEquals(401,c.send(HttpRequest.newBuilder(URI.create(url)).GET().build(),HttpResponse.BodyHandlers.ofString()).statusCode());
        String html=c.send(HttpRequest.newBuilder(URI.create(base+"/login")).GET().build(),HttpResponse.BodyHandlers.ofString()).body();Matcher m=Pattern.compile("name=\"csrf\" value=\"([^\"]+)\"").matcher(html);assertTrue(m.find());
        var login=HttpRequest.newBuilder(URI.create(base+"/login")).header("Content-Type","application/x-www-form-urlencoded").POST(HttpRequest.BodyPublishers.ofString("csrf="+m.group(1)+"&email=giftwise.noura%40gmail.com&password=12345678")).build();assertEquals(200,c.send(login,HttpResponse.BodyHandlers.ofString()).statusCode());
        var response=c.send(HttpRequest.newBuilder(URI.create(url)).GET().build(),HttpResponse.BodyHandlers.ofString());assertEquals(200,response.statusCode());assertTrue(response.headers().firstValue("Content-Type").orElse("").contains("application/json"));assertTrue(response.body().contains("\"recommendations\""));assertTrue(response.body().contains("\"reason\""));
        assertEquals(400,c.send(HttpRequest.newBuilder(URI.create(base+"/api/recommendations?age=-1&occasion=2&interest=1")).GET().build(),HttpResponse.BodyHandlers.ofString()).statusCode());
        assertEquals(403,c.send(HttpRequest.newBuilder(URI.create(base+"/admin")).GET().build(),HttpResponse.BodyHandlers.ofString()).statusCode());
    }
}
