package christmasapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import christmasapp.model.Category;
import christmasapp.model.Item;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static final Map<String, Deque<Item>> decks = new HashMap<>();

    static Item drawItem(Category category) {
        Deque<Item> deck = decks.computeIfAbsent(category.category(), c -> {
            List<Item> shuffled = new ArrayList<>(category.items());
            Collections.shuffle(shuffled);
            return new ArrayDeque<>(shuffled);
        });
        return deck.poll();
    }

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("primary"), 640, 480);
        stage.setScene(scene);
        scene.getStylesheets().add(App.class.getResource("style.css").toExternalForm());
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    static void showCategory(Category category) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("secondary.fxml"));
        Parent root = loader.load();
        SecondaryController controller = loader.getController();
        controller.setCategory(category);
        scene.setRoot(root);
    }

    public static void main(String[] args) {
        launch();
    }
}
