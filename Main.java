import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create an ArrayList to store Student objects
        ArrayList<Student> students = new ArrayList<>();

        // Create and add 10 Student objects with mixed order
        students.add(new Student(105, "John Smith", "123 Main St"));
        students.add(new Student(102, "Emma Johnson", "456 Oak Ave"));
        students.add(new Student(108, "Michael Brown", "789 Pine Rd"));
        students.add(new Student(101, "Sarah Davis", "321 Elm St"));
        students.add(new Student(110, "David Wilson", "654 Maple Dr"));
        students.add(new Student(103, "Lisa Anderson", "987 Cedar Ln"));
        students.add(new Student(107, "James Taylor", "147 Birch Rd"));
        students.add(new Student(104, "Emily White", "258 Walnut Ave"));
        students.add(new Student(109, "Robert Martin", "369 Spruce St"));
        students.add(new Student(106, "Jessica Brown", "741 Pine Ct"));

        // Print original student list
        System.out.println("=== Original Student List ===");
        printStudents(students);

        // Sort by roll number using SelectionSort with StudentComparators
        System.out.println("\n=== Sorting by Roll Number ===");
        SelectionSort.selectionSort(students, new StudentComparators.ByRollno());
        System.out.println("Students sorted by Roll Number:");
        printStudents(students);

        // Sort by name using SelectionSort with StudentComparators
        System.out.println("\n=== Sorting by Name ===");
        SelectionSort.selectionSort(students, new StudentComparators.ByName());
        System.out.println("Students sorted by Name:");
        printStudents(students);
    }

    /**
     * Helper method to print all students
     */
    public static void printStudents(ArrayList<Student> students) {
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            System.out.printf("Student %d: Roll No: %d, Name: %-20s, Address: %s%n",
                    i + 1, student.getRollno(), student.getName(), student.getAddress());
        }
    }
}