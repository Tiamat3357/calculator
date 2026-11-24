# GradeCalculator — โจทย์ฝึก TDD (JUnit 4.13.2)

แปลงคะแนนสอบ (0-100) เป็นเกรด ตามข้อกำหนด:

| ช่วงคะแนน | เกรด |
|---|---|
| 80-100 | A |
| 75-79 | B+ |
| 70-74 | B |
| 65-69 | C+ |
| 60-64 | C |
| 55-59 | D+ |
| 50-54 | D |
| 0-49 | F |

คะแนนที่น้อยกว่า 0 หรือมากกว่า 100 จะโยน `IllegalArgumentException`

## โครงสร้างโปรเจกต์

```
src/main/java/com/example/grading/GradeCalculator.java   <- โค้ดหลัก
src/test/java/com/example/grading/GradeCalculatorTest.java <- เทสต์ (JUnit 4)
```

## วิธีรัน

ถ้ามี Maven ติดตั้งอยู่:

```
mvn test
```

## หมายเหตุ

โค้ดนี้เขียนตามลำดับ TDD (Red → Green → Refactor) ตามที่บันทึกไว้ในชีต `TDD`
ของไฟล์ test case ประกอบ (สำเนาของ TestCase Template บน Google Sheets)
