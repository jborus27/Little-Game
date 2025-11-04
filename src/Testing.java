import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class Testing {
    private Player p1;
    @Before
    public void makeCharacter() {
    p1 = new Player("Josh Robinson", 4, 5, 6, 7);
    System.err.println("Character initialized.");
    }
    @Test
    public void checkInitialized() {
        assertNotNull(p1);
    }

    @Test
    public void testStr() {
        assertEquals(4,p1.getStat("str"));
        System.err.println("Junit is running");
    }
    @Test
    public void testDex() {
        assertEquals(5,p1.getStat("dex"));
    }
    @Test
    public void testWis() {
        assertEquals(6,p1.getStat("wis"));
    }
    @Test
    public void testCha() {
        assertEquals(7,p1.getStat("cha"));
    }
    @Test
    public void testAC() {
        
    }
}

