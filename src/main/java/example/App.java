package example;

import org.json.JSONObject;

public class App {
    public static void main(String[] args) {
        JSONObject result = new JSONObject("{\"message\":\"Lightwell demo\"}");
        System.out.println(result.getString("message"));
    }
}
