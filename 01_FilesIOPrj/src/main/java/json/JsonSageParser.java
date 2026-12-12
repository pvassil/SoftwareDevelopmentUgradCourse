package json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonSageParser {
    public List<Sage> parse(Path input) throws IOException {
        Gson gson = new GsonBuilder().setStrictness(Strictness.STRICT).create();
        try (Reader reader = Files.newBufferedReader(input, StandardCharsets.UTF_8)) {
            JsonElement root = gson.fromJson(reader, JsonElement.class);
            if (root == null || !root.isJsonArray()) {
                throw new IOException("Expected a JSON array of sages");
            }
            List<Sage> sages = new ArrayList<Sage>();
            int record = 0;
            for (JsonElement element : root.getAsJsonArray()) {
                record++;
                if (!element.isJsonObject()) {
                    throw new IOException("Expected a sage object at record " + record);
                }
                JsonObject object = element.getAsJsonObject();
                sages.add(new Sage(
                        text(object, "name", record), text(object, "city", record),
                        text(object, "birthDate", record), text(object, "deathDate", record),
                        text(object, "famousQuote", record)));
            }
            return sages;
        } catch (JsonParseException e) {
            throw new IOException("Invalid sages JSON in " + input, e);
        }
    }

    private String text(JsonObject object, String field, int record) throws IOException {
        JsonElement value = object.get(field);
        if (value == null || !value.isJsonPrimitive()
                || !value.getAsJsonPrimitive().isString()
                || value.getAsString().trim().isEmpty()) {
            throw new IOException("Expected non-empty text for " + field + " at record " + record);
        }
        return value.getAsString();
    }
}
