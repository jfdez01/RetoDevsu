package com.automation.e2e.utils;

import java.util.HashMap;
import java.util.Map;

public class MapUrl {
    private MapUrl() {
        throw new IllegalStateException("Utility class");
    }

    static PropertiesLoader prop = new PropertiesLoader();
    private static final String URLSAUCEDEMO = "URLSAUCEDEMO";

    public static Map<String,String> urlInit() {
        Map<String,String> response = new HashMap<>();
        response.put(URLSAUCEDEMO, prop.getProperty(URLSAUCEDEMO));
        return response;
    }

}
