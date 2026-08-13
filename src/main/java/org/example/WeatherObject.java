package org.example;

public class WeatherObject {
    Weather[] weather;
    Main2 main;
    Wind wind;
}

class Weather{
    String description;
}
class Main2{
    String temp;
    double pressure;
}
class Wind{
    double speed;
    double deg;
    double gust;
}