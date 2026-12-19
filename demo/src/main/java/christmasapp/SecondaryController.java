package christmasapp;

import java.io.IOException;

import christmasapp.model.Category;
import christmasapp.model.Item;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SecondaryController {

    @FXML private Label categoryLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label promptLabel;
    @FXML private Label answerLabel;
    @FXML private VBox answerBox;
    @FXML private Button revealButton;

    public void setCategory(Category category) {
        categoryLabel.setText(category.category());
        descriptionLabel.setText(category.description() == null ? "" : category.description());
        Item item = App.drawItem(category);
        if (item == null) {
            showFinished();
        } else {
            showItem(item);
        }
    }

    private void showItem(Item item) {
        promptLabel.setText(item.prompt());
        String answer = item.answer();
        boolean hasAnswer = answer != null && !answer.isBlank();
        answerLabel.setText(hasAnswer ? answer : "");
        setShown(answerBox, false);
        setShown(revealButton, hasAnswer);
    }

    private void showFinished() {
        promptLabel.setText("Šajā kategorijā vairāk nekā nav.");
        setShown(answerBox, false);
        setShown(revealButton, false);
    }

    @FXML
    private void reveal() {
        setShown(answerBox, true);
        setShown(revealButton, false);
    }

    @FXML
    private void back() throws IOException {
        App.setRoot("primary");
    }

    private static void setShown(Node node, boolean shown) {
        node.setVisible(shown);
        node.setManaged(shown);
    }
}
