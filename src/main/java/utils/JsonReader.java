package utils;

import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {

    private static final String TEST_DATA_PATH = "src/test/resources/testData/";

    private final String jsonContent;


    public JsonReader(String fileName) {

        try (FileReader reader = new FileReader(TEST_DATA_PATH + fileName + ".json")) {

            JSONObject jsonObject = (JSONObject) new JSONParser().parse(reader);

            jsonContent = jsonObject.toJSONString();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to read test data file: " + fileName + ".json",
                    e
            );

        }

    }


    public String getJsonData(String jsonPath) {

        try {

            return JsonPath.read(jsonContent, jsonPath);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to read json path: " + jsonPath,
                    e
            );

        }

    }


    public String getJsonContent() {

        return jsonContent;

    }

}