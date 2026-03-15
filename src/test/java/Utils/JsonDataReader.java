package Utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonDataReader {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T getObject(String fileName, String section, Class<T> clazz) {
        try {
            JsonNode root = mapper.readTree(
                    new File("src/test/resources/testData/" + fileName)
            );
            return mapper.treeToValue(root.get(section), clazz);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON data", e);
        }
    }
}
