package com.example.grading;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class GradeCalculatorTest {

    private GradeCalculator calculator;

    @Before
    public void setUp() {
        calculator = new GradeCalculator();
    }

    // ---------- Grade A (80-100) ----------
    @Test
    public void score100_returnsA() {
        assertEquals("A", calculator.gradeOf(100));
    }

    @Test
    public void score80_lowerBound_returnsA() {
        assertEquals("A", calculator.gradeOf(80));
    }

    @Test
    public void score90_mid_returnsA() {
        assertEquals("A", calculator.gradeOf(90));
    }

    // ---------- Grade B+ (75-79) ----------
    @Test
    public void score79_upperBound_returnsBPlus() {
        assertEquals("B+", calculator.gradeOf(79));
    }

    @Test
    public void score75_lowerBound_returnsBPlus() {
        assertEquals("B+", calculator.gradeOf(75));
    }

    @Test
    public void score77_mid_returnsBPlus() {
        assertEquals("B+", calculator.gradeOf(77));
    }

    // ---------- Grade B (70-74) ----------
    @Test
    public void score74_upperBound_returnsB() {
        assertEquals("B", calculator.gradeOf(74));
    }

    @Test
    public void score70_lowerBound_returnsB() {
        assertEquals("B", calculator.gradeOf(70));
    }

    @Test
    public void score72_mid_returnsB() {
        assertEquals("B", calculator.gradeOf(72));
    }

    // ---------- Grade C+ (65-69) ----------
    @Test
    public void score69_upperBound_returnsCPlus() {
        assertEquals("C+", calculator.gradeOf(69));
    }

    @Test
    public void score65_lowerBound_returnsCPlus() {
        assertEquals("C+", calculator.gradeOf(65));
    }

    @Test
    public void score67_mid_returnsCPlus() {
        assertEquals("C+", calculator.gradeOf(67));
    }

    // ---------- Grade C (60-64) ----------
    @Test
    public void score64_upperBound_returnsC() {
        assertEquals("C", calculator.gradeOf(64));
    }

    @Test
    public void score60_lowerBound_returnsC() {
        assertEquals("C", calculator.gradeOf(60));
    }

    @Test
    public void score62_mid_returnsC() {
        assertEquals("C", calculator.gradeOf(62));
    }

    // ---------- Grade D+ (55-59) ----------
    @Test
    public void score59_upperBound_returnsDPlus() {
        assertEquals("D+", calculator.gradeOf(59));
    }

    @Test
    public void score55_lowerBound_returnsDPlus() {
        assertEquals("D+", calculator.gradeOf(55));
    }

    @Test
    public void score57_mid_returnsDPlus() {
        assertEquals("D+", calculator.gradeOf(57));
    }

    // ---------- Grade D (50-54) ----------
    @Test
    public void score54_upperBound_returnsD() {
        assertEquals("D", calculator.gradeOf(54));
    }

    @Test
    public void score50_lowerBound_returnsD() {
        assertEquals("D", calculator.gradeOf(50));
    }

    @Test
    public void score52_mid_returnsD() {
        assertEquals("D", calculator.gradeOf(52));
    }

    // ---------- Grade F (0-49) ----------
    @Test
    public void score49_upperBound_returnsF() {
        assertEquals("F", calculator.gradeOf(49));
    }

    @Test
    public void score0_lowerBound_returnsF() {
        assertEquals("F", calculator.gradeOf(0));
    }

    @Test
    public void score25_mid_returnsF() {
        assertEquals("F", calculator.gradeOf(25));
    }

    // ---------- Invalid input ----------
    @Test(expected = IllegalArgumentException.class)
    public void scoreMinus1_throwsException() {
        calculator.gradeOf(-1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void score101_throwsException() {
        calculator.gradeOf(101);
    }

    @Test(expected = IllegalArgumentException.class)
    public void scoreMinus100_throwsException() {
        calculator.gradeOf(-100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void score1000_throwsException() {
        calculator.gradeOf(1000);
    }
}
