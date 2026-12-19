package christmasapp.data;

import christmasapp.model.Category;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public class CategoryRepository {

    private static final List<String> IDS =
            List.of("wordpuzzle", "charade", "quiz", "challenge", "blinddraw", "riddle");

    private final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public List<Category> loadAll() {
        return IDS.stream().map(this::load).toList();
    }

    public Category load(String id) {
        String path = "/data/" + id + ".json";
        try (InputStream in = CategoryRepository.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Resource not found: " + path);
            }
            return mapper.readValue(in, Category.class);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + path, e);
        }
    }
}
