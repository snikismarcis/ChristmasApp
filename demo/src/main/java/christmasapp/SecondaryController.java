package christmasapp;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import christmasapp.model.Item;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import christmasapp.model.Category;



public class SecondaryController {

    @FXML private Label promptLabel;
    @FXML private Label answerLabel;
    @FXML private Button revealButton;

    private List<Item> items;
    private int index = 0;

    public void setCategory(Category category) {
        items = new ArrayList<>(category.items());
        Collections.shuffle(items);
        index = 0;
        showItem();
    }

    private void showItem() {
        Item item = items.get(index);
        promptLabel.setText(item.prompt());
        answerLabel.setText(item.answer() == null ? "" : item.answer());
        answerLabel.setVisible(false);
        revealButton.setVisible(item.answer() != null);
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
