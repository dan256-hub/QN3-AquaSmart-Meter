import static org.junit.Assert.*;
import org.junit.Test;

public class SmartMeterTest {

    // Test 1: Loading a token reopens a closed valve
    @Test
    public void testLoadTokenReopensValve() {

        SmartMeter meter = new SmartMeter("SM001", 100);

        meter.recordConsumption(3); // Costs 150, closes valve

        assertFalse(meter.isValveOpen());

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());
    }

    // Test 2: Consumption beyond available credit closes valve
    @Test
    public void testConsumptionClosesValve() {

        SmartMeter meter = new SmartMeter("SM002", 200);

        meter.recordConsumption(5); // Costs 250

        assertEquals(0, meter.getCreditBalance(), 0.001);

        assertFalse(meter.isValveOpen());
    }
}

