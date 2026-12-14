//202412892
class Student {
    // Public attributes
    public String name;
    public int age;
}

public class Main {
    public static void main(String[] args) {

        // Question 33: Count values greater than 50
        int[] numbers = { 25, 60, 75, 40, 90, 55 };
        int count = 0;

        for (int number : numbers) {
            if (number > 50) {
                count++;
            }
        }

        System.out.println("Values greater than 50: " + count);

        // Question 34: Calculate average and check Pass or Fail
        int[] marks = { 75, 45, 90, 50, 30 };
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        double average = (double) sum / marks.length;

        System.out.println("\nAverage: " + average);

        for (int mark : marks) {
            if (mark >= 50) {
                System.out.println(mark + " = Pass");
            } else {
                System.out.println(mark + " = Fail");
            }
        }

        // Question 41: Create Student object
        Student student = new Student();

        student.name = "Ahmed";
        student.age = 20;

        System.out.println("\nStudent Information:");
        System.out.println("Name: " + student.name);
        System.out.println("Age: " + student.age);
    }
}