package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.MockitoAnnotations;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerParameterizedTests extends BurgerTestsBase {

    private final float bunPrice;
    private final float saucePrice;
    private final float fillingPrice;
    private final float expectedPrice;
    private final String bunName;
    private final String sauceName;
    private final String fillingName;

    public BurgerParameterizedTests(float bunPrice, float saucePrice, float fillingPrice,
                                    float expectedPrice, String bunName,
                                    String sauceName, String fillingName) {
        this.bunPrice = bunPrice;
        this.saucePrice = saucePrice;
        this.fillingPrice = fillingPrice;
        this.expectedPrice = expectedPrice;
        this.bunName = bunName;
        this.sauceName = sauceName;
        this.fillingName = fillingName;
    }

    @Parameterized.Parameters(name = "Цена булки: {0}, Цена соуса: {1}, Цена начинки: {2}, Сумма: {3}, Булка : {4}, Соус: {5}, Начинка: {6}")
    public static Object[][] data() {
        return new Object[][]{
                {100f, 50f, 75f, 325f, "black bun", "hot sauce", "cutlet"},
                {200f, 0f, 0f, 400f, "white bun", "sour cream", "dinosaur"},
                {150f, 100f, 200f, 600f, "red bun", "chili sauce", "sausage"}
        };
    }

    @Before
    public void setUpParam() {
        MockitoAnnotations.initMocks(this);

        when(mockBun.getPrice()).thenReturn(bunPrice);
        when(mockBun.getName()).thenReturn(bunName);

        when(mockSauce.getPrice()).thenReturn(saucePrice);
        when(mockSauce.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauce.getName()).thenReturn(sauceName);

        when(mockFilling.getPrice()).thenReturn(fillingPrice);
        when(mockFilling.getType()).thenReturn(IngredientType.FILLING);
        when(mockFilling.getName()).thenReturn(fillingName);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
    }

    @Test
    public void getPriceReturnsCorrectSumTest() {

        float actualPrice = burger.getPrice();
        assertEquals(expectedPrice, actualPrice, 0.001);
    }

    @Test
    public void getReceiptReturnsCorrectFormatTest() {

        String actualReceipt = burger.getReceipt();

        String expectedReceipt =
                String.format("(==== %s ====)%n", bunName) +
                        String.format("= sauce %s =%n", sauceName) +
                        String.format("= filling %s =%n", fillingName) +
                        String.format("(==== %s ====)%n", bunName) +
                        String.format("%nPrice: %f%n", expectedPrice);

        assertEquals(expectedReceipt, actualReceipt);
    }
}