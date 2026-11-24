package com.example.grading;

/**
 * GradeCalculator - โจทย์ฝึก TDD
 *
 * ข้อกำหนดของ gradeOf(score):
 *   80-100 -> "A"      75-79 -> "B+"
 *   70-74  -> "B"      65-69 -> "C+"
 *   60-64  -> "C"      55-59 -> "D+"
 *   50-54  -> "D"      0-49  -> "F"
 *   score < 0 หรือ > 100 -> IllegalArgumentException
 */
public class GradeCalculator {

    public String gradeOf(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("score must be between 0 and 100, got: " + score);
        }

        if (score >= 80) {
            return "A";
        } else if (score >= 75) {
            return "B+";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 65) {
            return "C+";
        } else if (score >= 60) {
            return "C";
        } else if (score >= 55) {
            return "D+";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
