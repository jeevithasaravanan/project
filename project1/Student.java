import java.util.ArrayList;
import java.util.List;

class Student {
 private final int id;
 private String name;
 private int age;
 private String course;
 private double marks;
 public Student(int id, String name, int age, String course, double marks) {
 this.id = id;
 this.name = name;
 this.age = age;
 this.course = course;
 this.marks = marks;
 }
 public int getId() {
 return id;
 }
 public String getName() {
 return name;
 }
 public void setName(String name) {
 this.name = name;
 }
 public int getAge() {
 return age;
 }
 public void setAge(int age) {
 this.age = age;
 }
 public String getCourse() {
 return course;
 }
 public void setCourse(String course) {
 this.course = course;
 }
 public double getMarks() {
 return marks;
 }
 public void setMarks(double marks) {
 this.marks = marks;
 }
 public String toFileString() {
 return id + "," + escape(name) + "," + age + "," + escape(course) + "," + marks;
 }
 public static Student fromFileString(String line) {
 String[] parts = splitRecord(line);
 if (parts.length != 5) {
 throw new NumberFormatException("Invalid record: " + line);
 }
 int id = Integer.parseInt(parts[0].trim());
 String name = parts[1];
 int age = Integer.parseInt(parts[2].trim());
 String course = parts[3];
 double marks = Double.parseDouble(parts[4].trim());
 return new Student(id, name, age, course, marks);
 }
 private static String escape(String value) {
 return value.replace("\\", "\\\\").replace(",", "\\,");
 }
 // Splits on commas, treating "\," as a literal comma and "\\" as a literal backslash.
 private static String[] splitRecord(String line) {
 List<String> parts = new ArrayList<>();
 StringBuilder current = new StringBuilder();
 for (int i = 0; i < line.length(); i++) {
 char c = line.charAt(i);
 if (c == '\\' && i + 1 < line.length()) {
 current.append(line.charAt(++i));
 } else if (c == ',') {
 parts.add(current.toString());
 current.setLength(0);
 } else {
 current.append(c);
 }
 }
 parts.add(current.toString());
 return parts.toArray(new String[0]);
 }
 @Override
 public String toString() {
 return String.format("ID: %-5d Name: %-20s Age: %-4d Course: %-15s Marks: %.2f",
 id, name, age, course, marks);
 }
}
