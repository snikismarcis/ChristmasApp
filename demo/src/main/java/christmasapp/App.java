package christmasapp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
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

    private static final double DESIGN_W = 1200;
    private static final double ZOOM = 0.8;

    private static Scene scene;
    private static BorderPane shell;
    private static final Map<String, Deque<Item>> decks = new HashMap<>();

    static Item drawItem(Category category) {
        Deque<Item> deck = decks.computeIfAbsent(category.category(), c -> {
            List<Item> shuffled = new ArrayList<>(category.items());
            Collections.shuffle(shuffled);
            return new ArrayDeque<>(shuffled);
        });
        Item item = deck.poll();
        if (item != null && "Sajaukts vārds".equals(category.category())) {
            return new Item(item.prompt().toUpperCase(), item.answer());
        }
        return item;
    }

    @Override
    public void start(Stage stage) throws IOException {
        Font.loadFont(App.class.getResourceAsStream("fonts/Nunito-Regular.ttf"), 14);
        Font.loadFont(App.class.getResourceAsStream("fonts/Nunito-Bold.ttf"), 14);
        Font.loadFont(App.class.getResourceAsStream("fonts/Fraunces_72pt-Bold.ttf"), 14);

        shell = new BorderPane();
        shell.getStyleClass().add("app-shell");

        Region stripe = new Region();
        stripe.getStyleClass().add("window-stripe");
        shell.setTop(stripe);

        scene = new Scene(shell, 1280, 800);
        scene.getStylesheets().add(App.class.getResource("style.css").toExternalForm());

        stage.setScene(scene);
        stage.setMaximized(true);
        setRoot("primary");
        stage.show();
    }

private static Parent scaled(Parent content) {
    Group group = new Group(content);
    StackPane holder = new StackPane(group);
    holder.setMinSize(0, 0);
    holder.layoutBoundsProperty().addListener((obs, old, b) -> {
        double s = b.getWidth() / DESIGN_W * ZOOM;
        content.setScaleX(s);
        content.setScaleY(s);
        if (content instanceof Region r) {
            double w = b.getWidth() / s;
            double h = b.getHeight() / s;
            r.setMinSize(w, h);
            r.setPrefSize(w, h);
            r.setMaxSize(w, h);
        }
    });
    return holder;
}

    static void setRoot(String fxml) throws IOException {
        shell.setCenter(scaled(loadFXML(fxml)));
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
        shell.setCenter(scaled(root));
    }

    public static void main(String[] args) {
        launch();
    }
}