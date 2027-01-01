import java.util.List;
import java.util.Scanner;

public class Main {
 public static void main(String[] args) {
 StudentManager manager = new StudentManager("students.csv");
 Scanner scanner = new Scanner(System.in);
 while (true) {
 System.out.println("\n1. Add 2. View All 3. Find 4. Update 5. Delete 6. Exit");
 System.out.print("Choice: ");
 String choice = scanner.nextLine().trim();
 switch (choice) {
 case "1": {
 int id = readInt(scanner, "ID: ");
 System.out.print("Name: ");
 String name = scanner.nextLine().trim();
 int age = readInt(scanner, "Age: ");
 System.out.print("Course: ");
 String course = scanner.nextLine().trim();
 double marks = readDouble(scanner, "Marks: ");
 boolean added = manager.addStudent(new Student(id, name, age, course, marks));
 System.out.println(added ? "Student added." : "ID already exists.");
 break;
 }
 case "2": {
 List<Student> all = manager.getAllStudents();
 if (all.isEmpty()) {
 System.out.println("No students saved yet.");
 } else {
 for (Student s : all) {
 System.out.println(s);
 }
 }
 break;
 }
 case "3": {
 int id = readInt(scanner, "ID: ");
 Student s = manager.findById(id);
 System.out.println(s != null ? s : "Student not found.");
 break;
 }
 case "4": {
 int id = readInt(scanner, "ID to update: ");
 System.out.print("New Name: ");
 String name = scanner.nextLine().trim();
 int age = readInt(scanner, "New Age: ");
 System.out.print("New Course: ");
 String course = scanner.nextLine().trim();
 double marks = readDouble(scanner, "New Marks: ");
 boolean updated = manager.updateStudent(id, name, age, course, marks);
 System.out.println(updated ? "Student updated." : "Student not found.");
 break;
 }
 case "5": {
 int id = readInt(scanner, "ID to delete: ");
 System.out.println(manager.deleteStudent(id) ? "Student deleted." : "Student not found.");
 break;
 }
 case "6":
 scanner.close();
 return;
 default:
 System.out.println("Enter a number from 1 to 6.");
 }
 }
 }
 private static int readInt(Scanner scanner, String prompt) {
 while (true) {
 System.out.print(prompt);
 try {
 return Integer.parseInt(scanner.nextLine().trim());
 } catch (NumberFormatException e) {
 System.out.println("Please enter a valid whole number.");
 }
 }
 }
 private static double readDouble(Scanner scanner, String prompt) {
 while (true) {
 System.out.print(prompt);
 try {
 return Double.parseDouble(scanner.nextLine().trim());
 } catch (NumberFormatException e) {
 System.out.println("Please enter a valid number.");
 }
 }
 }
}
