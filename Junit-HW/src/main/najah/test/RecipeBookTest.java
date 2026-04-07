package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class RecipeBookTest {
 RecipeBook book;

    @BeforeEach
    void setup() { book = new RecipeBook(); }

    @Test
    @DisplayName("recipe logic")
    void AddAndDeleteTest() {
        Recipe r = new Recipe();
        r.setName("latte");
        assertTrue(book.addRecipe(r));
        assertEquals("latte", book.deleteRecipe(0));
    }
}