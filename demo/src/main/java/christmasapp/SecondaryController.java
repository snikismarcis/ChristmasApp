package christmasapp;

import java.io.IOException;

import christmasapp.model.Item;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import christmasapp.model.Category;



public class SecondaryController {

    @FXML private Label promptLabel;
    @FXML private Label answerLabel;
    @FXML private Button revealButton;

    public void setCategory(Category category) {
        Item item = App.drawItem(category);
        if (item == null) {
            showFinished();
        } else {
            showItem(item);
        }
    }

    private void showItem(Item item) {
        promptLabel.setText(item.prompt());
        answerLabel.setText(item.answer() == null ? "" : item.answer());
        answerLabel.setVisible(false);
        revealButton.setVisible(item.answer() != null);
    }

    private void showFinished() {
        promptLabel.setText("Šajā kategorijā vairāk nekā nav.");
        answerLabel.setVisible(false);
        revealButton.setVisible(false);
    }

    @FXML
    private void reveal() {
        answerLabel.setVisible(true);
    }

    @FXML
    private void back() throws IOException {
        App.setRoot("primary");
    }

}
