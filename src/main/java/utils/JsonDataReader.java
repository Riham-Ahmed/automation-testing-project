package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class JsonDataReader {

    private static JsonNode testData;


    static {

        try {

            ObjectMapper objectMapper = new ObjectMapper();

            InputStream inputStream = JsonDataReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata.json");

            if (inputStream == null) {
                throw new RuntimeException("testdata.json not found");
            }

            testData = objectMapper.readTree(inputStream);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to read testdata.json",
                    e
            );
        }
    }


    public static String getValue(
            String section,
            String key
    ) {

        JsonNode sectionNode = testData.get(section);

        if (sectionNode == null) {
            throw new RuntimeException(
                    "Section not found: " + section
            );
        }

        JsonNode valueNode = sectionNode.get(key);

        if (valueNode == null) {
            throw new RuntimeException(
                    "Key not found: " + key
            );
        }

        return valueNode.asText();
    }
}