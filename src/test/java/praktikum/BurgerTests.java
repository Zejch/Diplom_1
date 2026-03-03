package praktikum;

import org.assertj.core.api.SoftAssertions;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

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

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.size())
                    .as("Размер списка должен быть 1")
                    .isEqualTo(1);

            softly.assertThat(burger.ingredients.get(0))
                    .as("Добавленный ингредиент должен быть mockSauce")
                    .isEqualTo(mockSauce);
        });
    }

    @Test
    public void addMultipleIngredientsSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.size())
                    .as("Размер списка должен быть 2")
                    .isEqualTo(2);

            softly.assertThat(burger.ingredients.get(0))
                    .as("Первый ингредиент должен быть mockSauce")
                    .isEqualTo(mockSauce);

            softly.assertThat(burger.ingredients.get(1))
                    .as("Второй ингредиент должен быть mockFilling")
                    .isEqualTo(mockFilling);
        });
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

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.size())
                    .as("Размер списка должен стать 1")
                    .isEqualTo(1);

            softly.assertThat(burger.ingredients.get(0))
                    .as("Оставшийся ингредиент должен быть mockFilling")
                    .isEqualTo(mockFilling);
        });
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

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.get(0))
                    .as("Первый элемент должен стать mockFilling")
                    .isEqualTo(mockFilling);

            softly.assertThat(burger.ingredients.get(1))
                    .as("Второй элемент должен стать mockSauce")
                    .isEqualTo(mockSauce);
        });
    }

    @Test
    public void moveIngredientBackwardSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(1, 0);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.get(0))
                    .as("Первый элемент должен стать mockFilling")
                    .isEqualTo(mockFilling);

            softly.assertThat(burger.ingredients.get(1))
                    .as("Второй элемент должен стать mockSauce")
                    .isEqualTo(mockSauce);
        });
    }

    @Test
    public void moveIngredientToSamePositionSuccessTest() {

        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(1, 1);

        SoftAssertions.assertSoftly(softly -> {
            softly.assertThat(burger.ingredients.get(0))
                    .as("Первый элемент должен остаться mockSauce")
                    .isEqualTo(mockSauce);

            softly.assertThat(burger.ingredients.get(1))
                    .as("Второй элемент должен остаться mockFilling")
                    .isEqualTo(mockFilling);
        });
    }

    @Test
    public void moveIngredientInvalidIndexFailureTest() {

        burger.addIngredient(mockSauce);
        assertThrows(IndexOutOfBoundsException.class, () -> {
            burger.moveIngredient(5, 0);
        });
    }

}