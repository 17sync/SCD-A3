public class GradeTracker {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "24P-0001", new int[]{85, 90, 78});
        Student s2 = new Student("Sara", "24P-0002", new int[]{92, 88, 95});
        Student s3 = new Student("Ahmed", "24P-0003", new int[]{70, 65, 80});

        Student[] students = {s1, s2, s3};

        for (Student s : students) {
            System.out.printf("%s (%s): average = %.2f%n",
                    s.getName(), s.getRollNumber(), s.average());
        }
    }
}