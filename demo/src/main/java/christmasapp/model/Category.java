package christmasapp.model;

import java.util.List;

public record Category(String category, String prompt, String answer, List<Item> items) {}