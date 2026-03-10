import com.google.gson.JsonObject;

public class Teste {

    public static void main(String[] args) {

        JsonObject json = new JsonObject();

        json.addProperty("nome", "Junior");

        System.out.println(json);

    }

}
