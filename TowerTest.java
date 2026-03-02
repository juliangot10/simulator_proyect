

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

/**
 * The test class TowerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class TowerTest
{
    /**
     * Default constructor for test class TowerTest
     */
    public TowerTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }
    @Test
    public void shouldAddACup(){
        ArrayList<Cup> prove=new ArrayList<>();
        Cup c = new Cup(10, 10, "red");
        prove.add(c);
        Tower t= new Tower(100,100);
        t.pushCup(c);
        assertEquals(prove.get(0), t.getCups().get(0));
        
    }
    

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
}