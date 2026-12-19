package christmasapp;

import java.io.IOException;
import java.io.UncheckedIOException;

import christmasapp.data.CategoryRepository;
import christmasapp.model.Category;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class PrimaryController {

    @FXML
    private VBox categoryBox;

    @FXML
    public void initialize() {
        for (Category category : new CategoryRepository().loadAll()) {
            Button button = new Button(category.category());
            button.setMaxWidth(Double.MAX_VALUE);
            button.setOnAction(action -> openCategory(category));
            categoryBox.getChildren().add(button);
        }
    }

    private void openCategory(Category category) {
        try {
            App.showCategory(category);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
