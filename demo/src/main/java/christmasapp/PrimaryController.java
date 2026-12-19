package christmasapp;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;

import christmasapp.data.CategoryRepository;
import christmasapp.model.Category;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class PrimaryController {

    @FXML
    private GridPane grid;
    String[] colors = {"pink", "green", "yellow"};

    @FXML
    public void initialize() {
        List<Category> categories = new CategoryRepository().loadAll();
        for (int i  = 0; i < categories.size(); i++) {
            grid.add(buildCard(categories.get(i), i), i % 3, i / 3);
        }
        for (int i = 0; i < 3; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setPercentWidth(100.0 / 3);
            grid.getColumnConstraints().add(cc);
        }
    }

    private VBox buildCard(Category c, int colorIndex) {
        Label title = new Label(c.category());
        title.getStyleClass().add("card-title");
        title.setWrapText(true);
        title.setAlignment(Pos.CENTER_LEFT);

        Label desc = new Label(c.description());
        desc.getStyleClass().add("card-desc");
        desc.setWrapText(true);
        desc.setAlignment(Pos.CENTER_LEFT);

        Label playText = new Label("Spēlēt");
        playText.getStyleClass().add("play-text");
        Region btnSpacer = new Region();
        HBox.setHgrow(btnSpacer, Priority.ALWAYS);
        Label arrow = new Label("→");
        arrow.getStyleClass().add("play-arrow");
        HBox play = new HBox(playText, btnSpacer, arrow);
        play.getStyleClass().add("play-btn");
        play.setAlignment(Pos.CENTER_LEFT);
        play.setOnMouseClicked(e -> openCategory(c));

        VBox card = new VBox(14, title, desc, play);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(23));
        card.setMinSize(352, 286);
        card.setPrefSize(352, 286);
        card.setMaxSize(352, 286);
        card.getStyleClass().addAll("card", "card-" + colors[colorIndex % 3]);
        return card;
    }

    private void openCategory(Category category) {
        try {
            App.showCategory(category);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
