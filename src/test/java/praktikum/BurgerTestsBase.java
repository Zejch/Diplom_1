package praktikum;

import org.junit.Before;
import org.mockito.Mock;

public abstract class BurgerTestsBase {

    @Mock
    protected Bun mockBun;

    @Mock
    protected Ingredient mockSauce;

    @Mock
    protected Ingredient mockFilling;

    protected Burger burger;

    @Before
    public void setUpBase() {
        burger = new Burger();
    }
}