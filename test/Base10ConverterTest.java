import org.junit.Test;
import static org.junit.Assert.*;

public class Base10ConverterTest {

    @Test
    public void testCharToInteger_five() {
        assertEquals(5, Base10Converter.charToInteger('5'));
    }

    @Test
    public void testCharToInteger_zero() {
        assertEquals(0, Base10Converter.charToInteger('0'));
    }

    @Test
    public void testArrayToInteger_base10_bigEndian() {
        char[] digits = {'5', '4', '6', '7'};
        assertEquals(5467, Base10Converter.arrayToInteger(digits, 10, true));
    }

    @Test
    public void testArrayToInteger_base10_littleEndian() {
        char[] digits = {'5', '4', '6', '7'};
        assertEquals(7645, Base10Converter.arrayToInteger(digits, 10, false));
    }

    @Test
    public void testArrayToInteger_base8_bigEndian() {
        char[] digits = {'5', '4', '6', '7'};
        assertEquals(2871, Base10Converter.arrayToInteger(digits, 8, true));
    }

    @Test
    public void testArrayToInteger_base2_bigEndian() {
        char[] digits = {'1', '0', '1', '1'};
        assertEquals(11, Base10Converter.arrayToInteger(digits, 2, true));
    }

    @Test
    public void testIntegerToChar_five() {
        assertEquals('5', Base10Converter.integerToChar(5));
    }

    @Test
    public void testIntegerToChar_zero() {
        assertEquals('0', Base10Converter.integerToChar(0));
    }

    @Test
    public void testLog_base2_1024() {
        assertEquals(10.0, Base10Converter.log(1024, 2), 0.0001);
    }

    @Test
    public void testLog_base10_1000() {
        assertEquals(3.0, Base10Converter.log(1000, 10), 0.0001);
    }

    @Test
    public void testIntegerToArray_5467_base10_bigEndian() {
        assertArrayEquals(new char[]{'5', '4', '6', '7'}, Base10Converter.integerToArray(5467, 10, true));
    }

    @Test
    public void testIntegerToArray_11_base2_bigEndian() {
        assertArrayEquals(new char[]{'1', '0', '1', '1'}, Base10Converter.integerToArray(11, 2, true));
    }
}