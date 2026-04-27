package com.qa.restfullbooker.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonReader {

    private static ObjectMapper objectMapper = new ObjectMapper();

    public static JsonNode getJsonData(String filePath) {
        try {
            return objectMapper.readTree(new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JsonNode getTestData(String key) {
        String path = System.getProperty("user.dir") + "/src/test/resources/data.json";
        JsonNode rootNode = getJsonData(path);
        return rootNode.get(key);
    }
}

