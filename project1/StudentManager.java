import java.io.*;
import java.util.ArrayList;
import java.util.List;

class StudentManager {
 private final List<Student> students = new ArrayList<>();
 private final String fileName;
 public StudentManager(String fileName) {
 this.fileName = fileName;
 loadFromFile();
 }
 public boolean addStudent(Student student) {
 if (findById(student.getId()) != null) {
 return false; // duplicate ID
 }
 students.add(student);
 saveToFile();
 return true;
 }
 public Student findById(int id) {
 for (Student s : students) {
 if (s.getId() == id) {
 return s;
 }
 }
 return null;
 }
 public boolean updateStudent(int id, String name, int age, String course, double marks) {
 Student s = findById(id);
 if (s == null) {
 return false;
 }
 s.setName(name);
 s.setAge(age);
 s.setCourse(course);
 s.setMarks(marks);
 saveToFile();
 return true;
 }
 public boolean deleteStudent(int id) {
 Student s = findById(id);
 if (s == null) {
 return false;
 }
 students.remove(s);
 saveToFile();
 return true;
 }
 public List<Student> getAllStudents() {
 return students;
 }
 private void loadFromFile() {
 File file = new File(fileName);
 if (!file.exists()) {
 return;
 }
 try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
 String line;
 while ((line = reader.readLine()) != null) {
 if (!line.trim().isEmpty()) {
 students.add(Student.fromFileString(line));
 }
 }
 } catch (IOException | NumberFormatException e) {
 System.out.println("Could not load saved data: " + e.getMessage());
 }
 }
 private void saveToFile() {
 try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
 for (Student s : students) {
 writer.write(s.toFileString());
 writer.newLine();
 }
 } catch (IOException e) {
 System.out.println("Could not save data: " + e.getMessage());
 }
 }
}
