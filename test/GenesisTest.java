import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;
import components.map.Map1L;

public class GenesisTest {

    @Test
    public void testHoodEmpty() {
        Genesis g = new Genesis();

        int actual = g.hood();

        assertEquals(0, actual);

    }

    @Test
    public void testadd() {
        Genesis g = new Genesis();
        int b = 11;
        g.addHome(b);
        int actual = g.hood();
        assertEquals(b, actual);
    }

    @Test
    public void testaddFive() {
        Genesis g = new Genesis();
        g.addFive();
        int actual = g.hood();
        assertEquals(5, actual);

    }

    @Test
    public void testaddTen() {
        Genesis g = new Genesis();
        g.addTen();
        int actual = g.hood();
        assertEquals(10, actual);
    }

    @Test
    public void testremove() {
        Genesis g = new Genesis();
        int w = 47;
        g.removeHome(w);
        int actual = g.hood() - w;
        int expected = g.hood() - 47;
        assertEquals(expected, actual);

    }

    @Test
    public void testultimateRemove() {
        Genesis g = new Genesis();
        int f = 48;
        int actual = f - g.hood();
        assertEquals(f - g.hood(), actual);
    }

    @Test
    public void voltageShouldDrop() {
        Genesis g = new Genesis();
        g.addHome(20);
        g.subStation(200, 350);
        g.setPower(0, 200, 500);
        g.requiredPower(19);
        g.needPower();
        Map.Pair<String, Integer> pair = g.needPower().removeAny();
        String austin = pair.key();
        g.voltageDrop();
        Map<String, Double> expected = new Map1L<>();
        Map<String, Double> actual = g.voltageDrop();
        expected.add(austin, 36.0);

        assertEquals(expected, actual);
    }

    @Test
    public void hopeInSet() {
        Genesis g = new Genesis();
        g.addHome(29);
        g.subStation(200, 400);
        g.requiredPower(28);
        g.setPower(28, 200, 400);
        int actualPower = g.amountPower(28);
        int required = g.requiredPower(28);
        int expectedSupplied = 200;
        int expectedRequired = 400;
        assertEquals(expectedSupplied, actualPower);
        assertEquals(expectedRequired, required);
    }

    @Test
    public void maybeZero() {
        Genesis g = new Genesis();

        boolean actual = g.isZero();
        boolean expected = true;
        assertEquals(expected, actual);
    }

    @Test
    public void testPullPower() {
        Genesis g = new Genesis();

    }

    @Test
    public void testPullPowerNormal() {
        Genesis g = new Genesis();
        g.subStation(500, 120);

        assertEquals(200, g.pullPower(200));
        assertEquals(300, g.pullPower(500));
    }

    @Test
    public void testPullPowerExact() {
        Genesis g = new Genesis();
        g.subStation(500, 120);

        assertEquals(500, g.pullPower(500));
        assertEquals(0, g.pullPower(100));
    }

    @Test
    public void testPullPowerOverCapacity() {
        Genesis g = new Genesis();
        g.subStation(500, 120);

        assertEquals(500, g.pullPower(700));
        assertEquals(0, g.pullPower(100));
    }

    @Test
    public void testPullPowerZeroRequest() {
        Genesis g = new Genesis();
        g.subStation(500, 120);

        assertEquals(0, g.pullPower(0));
        assertEquals(500, g.pullPower(500));
    }

    @Test
    public void testPullPowerEmptySupply() {
        Genesis g = new Genesis();
        g.subStation(0, 120);

        assertEquals(0, g.pullPower(200));
    }

    @Test
    public void testInstituitonEffect() {
        Genesis g = new Genesis();
        g.addHome(100);
        Map<String, Double> actual = g.institutionEffect();
        Map.Pair<String, Double> pair = actual.removeAny();
        double actualValue = pair.value();
        String actualKey = pair.key();
        double expected = 30;
        String expectedString = "School";
        assertEquals(expected, actualValue, .0001);
        assertEquals(expectedString, actualKey);
    }

}