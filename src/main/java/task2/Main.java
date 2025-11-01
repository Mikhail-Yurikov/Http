package task2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHeaders;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.entity.ContentType;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import task1.Notation;

import java.io.*;
import java.util.List;

public class Main {
    public static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) throws IOException, InterruptedException {
        CloseableHttpClient httpClient = HttpClientBuilder.create()
                .setDefaultRequestConfig(RequestConfig.custom()
                        .setConnectTimeout(5000)    // максимальное время ожидание подключения к серверу
                        .setSocketTimeout(30000)    // максимальное время ожидания получения данных
                        .setRedirectsEnabled(false) // возможность следовать редиректу в ответе
                        .build())
                .build();
        HttpGet request = new HttpGet("https://api.nasa.gov/planetary/apod?api_key=gQfJa4E3RkkBBV4DF9HQqgY9laxmAkPJjIBG557s");
        request.setHeader(HttpHeaders.ACCEPT, ContentType.APPLICATION_JSON.getMimeType());
        CloseableHttpResponse response = httpClient.execute(request);
        NasaNotation nasaNotation = mapper.readValue(response.getEntity().getContent().readAllBytes(), new TypeReference<>() {
        });
        HttpGet requestTwo = new HttpGet(nasaNotation.getUrl());
        Thread.sleep(10000);
        CloseableHttpResponse responseTwo = httpClient.execute(requestTwo);
        String fileName = nasaNotation.getUrl().substring(nasaNotation.getUrl().lastIndexOf('/') + 1);
        File file = new File(fileName);
        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            responseTwo.getEntity().writeTo(outputStream);
        }
        httpClient.close();
        responseTwo.close();
        response.close();
    }
}
