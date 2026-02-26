package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTests extends BurgerTestsBase {

    @Test
    public void setBunsSuccessTest() {

        burger.setBuns(mockBun);
        assertEquals(mockBun, burger.bun);
    }

    @Test
    public void addSingleIngredientSuccessTest() {

        burger.addIngredient(mockSauce);
        assertEquals(1, burger.ingredients.size());
        assertEquals(mockSauce, burger.ingredients.get(0));
    }

    @Test
    public void addMultipleIngredientsSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        assertEquals(2, burger.ingredients.size());
        assertEquals(mockSauce, burger.ingredients.get(0));
        assertEquals(mockFilling, burger.ingredients.get(1));
    }

    @Test
    public void removeLastIngredientSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.removeIngredient(0);
        assertEquals(0, burger.ingredients.size());
    }

    @Test
    public void removeNotLastIngredientSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertEquals(mockFilling, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientFromEmptyListFailureTest() {

        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.removeIngredient(0);
        });
    }

    @Test
    public void removeIngredientTwiceFailureTest() {

        burger.addIngredient(mockSauce);
        burger.removeIngredient(0);
        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.removeIngredient(0);
        });
    }

    @Test
    public void moveIngredientForwardSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(0, 1);
        assertEquals(mockFilling, burger.ingredients.get(0));
        assertEquals(mockSauce, burger.ingredients.get(1));
    }

    @Test
    public void moveIngredientBackwardSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(1, 0);
        assertEquals(mockFilling, burger.ingredients.get(0));
        assertEquals(mockSauce, burger.ingredients.get(1));
    }

    @Test
    public void moveIngredientToSamePositionSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(1, 1);
        assertEquals(mockSauce, burger.ingredients.get(0));
        assertEquals(mockFilling, burger.ingredients.get(1));
    }

    @Test
    public void moveIngredientInvalidIndexFailureTest() {

        burger.addIngredient(mockSauce);
        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.moveIngredient(5, 0);
        });
    }

}