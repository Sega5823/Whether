package org.example;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import okhttp3.*;

import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static String key = "03fd05740131862de30cd107efc25d59";
    static OkHttpClient okHttp = new OkHttpClient();
    static void main() {

        Scanner in = new Scanner(System.in);
        System.out.println("city = ");
        String city = in.nextLine();
        WeatherObject weatherObject = getWeather(city);
//        System.out.println(weatherObject.wind.speed);
        System.out.println("Температура " + weatherObject.main.temp);
        System.out.println("Описание " + weatherObject.weather[0].description);
        System.out.println("Скорость ветра " + weatherObject.wind.speed);
    }
    // https://api.openweathermap.org/data/2.5/weather?
    // q=%D0%9F%D0%B8%D1%82%D0%B5%D1%80&appid=03fd05740131862de30cd107efc25d59&units=metric&lang=ru
    static WeatherObject getWeather(String city){
        HttpUrl url = new HttpUrl.Builder()
                .scheme("https")
                .host("api.openweathermap.org")
                .addPathSegments("data/2.5/weather")
                .addQueryParameter("q", city)
                .addQueryParameter("appid", key)
                .addQueryParameter("lang", "ru")
                .addQueryParameter("units", "metric")
                .build();
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();
        try (Response response = okHttp.newCall(request).execute()){
            if (response.code() == 404){
                throw new Exception("не найден ресурс");
            }
            if (response.code() == 401){
                throw new Exception("не найден ключ");
            }

            String json = response.body().string();
            Gson gson = new Gson();
            WeatherObject weatherObject = gson.fromJson(json, WeatherObject.class);
            return weatherObject;

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
        return null;
    }
}
