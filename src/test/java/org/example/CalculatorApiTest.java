package org.example;


import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@RestController
public class CalculatorApiTest {
    private final HttpClient client = HttpClient.newHttpClient();
    private final String baseUrl = "http://localhost:8081";

    @Test
    @Description("Проверка открытия главной страницы калькулятора")
    void testMainPageLoads() throws Exception {
        HttpResponse<String> response = sendGet("/");
        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("Калькулятор для CI/CD"));
    }

    @Test
    @Description("Проверка сложения чисел через API")
    void testAddEndpoint() throws Exception {
        HttpResponse<String> response = sendGet("/add?a=10&b=15");
        assertEquals(200, response.statusCode());
        assertEquals("25", response.body());
    }

    @Step("Отправка GET-запроса на {path}")
    private HttpResponse<String> sendGet(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + path))
                .GET()
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}
