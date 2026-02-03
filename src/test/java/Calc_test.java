import org.example.Calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Calc_test {
    @Test
    void test_division(){
        Calculator calc = new Calculator();
        assertEquals(9, calc.divide(90,10));
    }
    @Test
    void test_division2(){
        Calculator calc = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calc.divide(90,0));
    }
}
