package datamodel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTests {

    private final Calculator calculator = Calculator.getInstance();

    @Test
    void test_010_includedVAT_case100() {
        double rate = 0.19;

        assertEquals(1597, calculator.includedVAT(10000, rate)); // 100.00 €
        assertEquals(1900, calculator.includedVAT(11900, rate)); // 119.00 €
    }

    @Test
    void test_011_includedVAT_regular() {
        Object[][] data = {
            {299L, 0.19, 48L},
            {149L, 0.19, 24L},
            {1999L, 0.19, 319L},
            {4990L, 0.07, 326L},
            {7995L, 0.07, 523L},
            {4999L, 0.19, 798L},
            {16900L, 0.19, 2698L},
            {695L, 0.07, 45L},
            {10000L, 0.19, 1597L}
        };

        for (Object[] row : data) {
            long gross = (long) row[0];
            double rate = (double) row[1];
            long expected = (long) row[2];

            assertEquals(expected, calculator.includedVAT(gross, rate));
        }
    }

    @Test
    void test_020_includedVAT_rounding() {
        long[] gross = {
            0,1,2,3,4,5,6,7,8,9,
            10,11,12,13,14,15,16,17,18,19,
            20,21,22,23,24,25,26,27,28,29,
            30,31,32,33,34,35,36,37,38,39,
            40,41,42,43,44,45,46,47,48,49,
            50,51,52,53,54,55,56,57,58,59,
            60,61,62,63,64,65,66,67,68,69,
            70,71,72,73,74,75,76,77,78,79,
            80,81,82,83,84,85,86,87,88,89,
            90,91,92,93,94,95,96,97,98,99,
            100
        };

        long[] exp = {
            0,0,0,0,1,1,1,1,1,1,
            2,2,2,2,2,2,3,3,3,3,
            3,3,4,4,4,4,4,4,4,5,
            5,5,5,5,5,6,6,6,6,6,
            6,7,7,7,7,7,7,8,8,8,
            8,8,8,8,9,9,9,9,9,9,
            10,10,10,10,10,10,11,11,11,11,
            11,11,11,12,12,12,12,12,12,13,
            13,13,13,13,13,14,14,14,14,14,
            14,15,15,15,15,15,15,15,16,16,
            16
        };

        for (int i = 0; i < gross.length; i++) {
            assertEquals(exp[i], calculator.includedVAT(gross[i], 0.19));
        }
    }

    @Test
    void test_021_includedVAT_rounding() {
        long[] gross = {
            5000,5001,5002,5003,5004,5005,5006,5007,5008,5009,
            5010,5011,5012,5013,5014,5015,5016,5017,5018,5019,
            5020,5021,5022,5023,5024,5025,5026,5027,5028,5029,
            5030,5031,5032,5033,5034,5035,5036,5037,5038,5039,
            5040,5041,5042,5043,5044,5045,5046,5047,5048,5049,
            5050,5051,5052,5053,5054,5055,5056,5057,5058,5059
        };

        long[] exp = {
            798,798,799,799,799,799,799,799,800,800,
            800,800,800,800,801,801,801,801,801,801,
            802,802,802,802,802,802,802,803,803,803,
            803,803,803,804,804,804,804,804,804,805,
            805,805,805,805,805,806,806,806,806,806,
            806,806,807,807,807,807,807,807,808,808
        };

        for (int i = 0; i < gross.length; i++) {
            assertEquals(exp[i], calculator.includedVAT(gross[i], 0.19));
        }
    }

    @Test
    void test_022_includedVAT_rounding_extreme() {
        double rate = 0.19;

        assertEquals(16, calculator.includedVAT(100, rate));
        assertEquals(160, calculator.includedVAT(1000, rate));
        assertEquals(1597, calculator.includedVAT(10000, rate));
        assertEquals(15966, calculator.includedVAT(100000, rate));
        assertEquals(159664, calculator.includedVAT(1000000, rate));
        assertEquals(1596639, calculator.includedVAT(10000000, rate));
        assertEquals(15966387, calculator.includedVAT(100000000, rate));
        assertEquals(159663866, calculator.includedVAT(1000000000, rate));
        assertEquals(1596638655L, calculator.includedVAT(10000000000L, rate));
        assertEquals(15966386555L, calculator.includedVAT(100000000000L, rate));
        assertEquals(159663865546L, calculator.includedVAT(1000000000000L, rate));
        assertEquals(1596638655462L, calculator.includedVAT(10000000000000L, rate));
    }

    @Test
    void test_030_negative_gross() {
        assertEquals(0, calculator.includedVAT(-1, 0.19));
        assertEquals(0, calculator.includedVAT(-100, 0.19));
    }

    @Test
    void test_031_negative_rate() {
        assertEquals(0, calculator.includedVAT(1000, -0.19));
        assertEquals(0, calculator.includedVAT(1000, 0));
    }

    @Test
    void test_040_corner_cases() {
        double rate = 0.19;

        assertEquals(147263923277513248L, calculator.includedVAT(Long.MAX_VALUE / 10L, rate));
        assertEquals(14726392327751324L, calculator.includedVAT(Long.MAX_VALUE / 100L, rate));
        assertEquals(1472639232775133L, calculator.includedVAT(Long.MAX_VALUE / 1000L, rate));
        assertEquals(147263923277513L, calculator.includedVAT(Long.MAX_VALUE / 10000L, rate));
        assertEquals(14726392327751L, calculator.includedVAT(Long.MAX_VALUE / 100000L, rate));
        assertEquals(1472639232775L, calculator.includedVAT(Long.MAX_VALUE / 1000000L, rate));
        assertEquals(147263923277L, calculator.includedVAT(Long.MAX_VALUE / 10000000L, rate));
        assertEquals(14726392328L, calculator.includedVAT(Long.MAX_VALUE / 100000000L, rate));
        assertEquals(1472639233L, calculator.includedVAT(Long.MAX_VALUE / 1000000000L, rate));
        assertEquals(147263923L, calculator.includedVAT(Long.MAX_VALUE / 10000000000L, rate));
        assertEquals(14726392L, calculator.includedVAT(Long.MAX_VALUE / 100000000000L, rate));
        assertEquals(1472639L, calculator.includedVAT(Long.MAX_VALUE / 1000000000000L, rate));
    }

    @Test
    void test_041_corner_cases_extreme() {
        double rate = 0.19;

        assertEquals(1472639232775132416L, calculator.includedVAT(Long.MAX_VALUE - 510L, rate));
        assertEquals(1472639232775132416L, calculator.includedVAT(Long.MAX_VALUE - 509L, rate));
        assertEquals(1472639232775132416L, calculator.includedVAT(Long.MAX_VALUE - 508L, rate));
        assertEquals(1472639232775132160L, calculator.includedVAT(Long.MAX_VALUE - 507L, rate));
        assertEquals(1472639232775132160L, calculator.includedVAT(Long.MAX_VALUE - 506L, rate));
    }
}
