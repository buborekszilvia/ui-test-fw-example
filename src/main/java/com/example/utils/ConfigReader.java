package com.example.utils;

public class ConfigReader {
    private static Properties properties;

    static {
        try {
            FileInputStream ip = new FileInputStream("src/main/resources/config.properties");
            properties = new Properties();
            properties.load(ip);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
