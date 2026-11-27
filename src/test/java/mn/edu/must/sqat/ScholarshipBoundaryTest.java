package mn.edu.must.sqat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScholarshipBoundaryTest {
    private final ScholarshipCalculator calc = new ScholarshipCalculator();

    @ParameterizedTest
    @CsvSource({
        "100,A", "90,A", "89.99,B", "80,B", "79.99,C",
        "70,C", "69.99,D", "60,D", "59.99,F", "0,F"
    })
    void letterGrade_checksBoundaries(double score, String expected) {
        assertEquals(expected, calc.letterGrade(score));
    }

    @ParameterizedTest
    @CsvSource({"95,4", "85,3", "75,2", "65,1", "55,0"})
    void gpa_checksEachGrade(double score, double expected) {
        assertEquals(expected, calc.gpa(new double[]{score}), 0.000001);
    }

    @ParameterizedTest(name = "gpa={0}, credits={1}, expected={2}")
    @CsvSource({
        "3.8,15,100", "3.799,15,70", "3.8,14,70",
        "3.4,12,70", "3.399,12,50", "3.4,11,50",
        "3.0,0,50", "2.999,15,0",
        "0,15,0", "4,15,100"
    })
    void scholarship_checksGpaAndCreditBoundaries(
            double gpa, int credits, int expected) {
        assertEquals(expected, calc.scholarship(gpa, credits, false));
    }

    @Test
    void scholarship_rejectsNegativeGpa() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.scholarship(-0.01, 15, false));
    }
}