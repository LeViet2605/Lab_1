import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        class Student {
            private static int counter = 1; // biến đếm tĩnh, bắt đầu từ 1
            private int id;                 // id là số nguyên
            private String name;
            private int semester;
            private String course;

            public Student(String name, int semester, String course) {
                this.id = counter++;  // mỗi lần new Student thì id tự tăng
                this.name = normalizeName(name); // chuẩn hóa tên
                this.semester = semester;
                this.course = course;
            }

            // --- Getter & Setter ---
            public int getId() { return id; }
            public String getName() { return name; }
            public int getSemester() { return semester; }
            public String getCourse() { return course; }

            public void setName(String name) { this.name = normalizeName(name); }
            public void setSemester(int semester) { this.semester = semester; }
            public void setCourse(String course) { this.course = course; }

            @Override
            public String toString() {
                return String.format("%-10d %-20s %-10d %-10s", id, name, semester, course);
            }

            // --- Hàm chuẩn hóa tên (Nam, nAm, NAM -> Nam) ---
            private String normalizeName(String input) {
                input = input.trim().toLowerCase();
                String[] parts = input.split("\\s+");
                StringBuilder sb = new StringBuilder();
                for (String part : parts) {
                    if (!part.isEmpty()) {
                        sb.append(Character.toUpperCase(part.charAt(0)))
                                .append(part.substring(1))
                                .append(" ");
                    }
                }
                return sb.toString().trim();
            }
        }

        class StudentManagement {
            private List<Student> studentList = new ArrayList<>();
            private Scanner scanner = new Scanner(System.in);

            public void start() {
                while (true) {
                    System.out.println("\nChương Trình Quản Lí Học Sinh");
                    System.out.println("1. Tạo");
                    System.out.println("2. Tìm và sắp sếp");
                    System.out.println("3. Xoá và Update");
                    System.out.println("4. Báo Cáo Danh Sách");
                    System.out.println("5. Thoát");
                    System.out.print("Chọn Từ 1-5: ");
                    String choice = scanner.nextLine();

                    switch (choice) {
                        case "1": createStudent(); break;
                        case "2": findAndSort(); break;
                        case "3": updateOrDelete(); break;
                        case "4": report(); break;
                        case "5": System.out.println("Cảm Ơn Đã Sử Dụng Chương Trình."); return;
                        default: System.out.println("Lựa Chọn Ko Hợp Lệ, Vui Lòng Chọn Lại.");
                    }
                }
            }

            // --- Hàm nhập số nguyên an toàn ---
            private int inputInt(String message) {
                while (true) {
                    System.out.print(message);
                    try {
                        return Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Phải nhập số. Vui lòng nhập lại.");
                    }
                }
            }

            // --- Hàm nhập học kỳ (chỉ nhận 1 hoặc 2) ---
            private int inputSemester(String message) {
                while (true) {
                    int num = inputInt(message);
                    if (num == 1 || num == 2) return num;
                    System.out.println("❌ Chỉ được nhập 1 hoặc 2.");
                }
            }

            private void createStudent() {
                do {
                    System.out.print("Tên: ");
                    String name = scanner.nextLine();

                    int semester = inputSemester("Học kì (1 hoặc 2): ");

                    String course;
                    while (true) {
                        System.out.print("Chọn Ngôn Ngữ (Java/.Net/C/C++): ");
                        course = scanner.nextLine();
                        if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase(".Net")
                                || course.equalsIgnoreCase("C") || course.equalsIgnoreCase("C++")) {
                            break;
                        } else {
                            System.out.println("❌ Lựa Chọn Ko Hợp Lệ, Vui Lòng Chọn Lại.");
                        }
                    }

                    studentList.add(new Student(name, semester, course));

                    if (studentList.size() >= 1) {
                        System.out.print("Bạn Có Muốn Tiếp Tục ko (Y/N)? ");
                        String cont = scanner.nextLine();
                        if (cont.equalsIgnoreCase("N")) break;
                    }
                } while (true);
            }

            private void findAndSort() {
                System.out.print("Nhập tên học sinh hoặc một phần tên để tìm kiếm: ");
                String key = scanner.nextLine().toLowerCase();

                List<Student> result = new ArrayList<>();
                for (Student s : studentList) {
                    if (s.getName().toLowerCase().contains(key)) {
                        result.add(s);
                    }
                }

                if (result.isEmpty()) {
                    System.out.println("Ko Tìm Thấy Học Sinh.");
                    return;
                }

                result.sort(Comparator.comparing(Student::getName));

                System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Tên", "Học Kỳ", "Khóa học");
                for (Student s : result) {
                    System.out.println(s);
                }
            }

            private void updateOrDelete() {
                int id = inputInt("Nhập ID Học Sinh: ");

                Student student = null;
                for (Student s : studentList) {
                    if (s.getId() == id) {
                        student = s;
                        break;
                    }
                }

                if (student == null) {
                    System.out.println("❌ Ko Tìm Thấy Học Sinh.");
                    return;
                }

                String action;
                while (true) {
                    System.out.print("Bạn muốn cập nhật (U) hay xóa (D) học sinh? ");
                    action = scanner.nextLine().trim();
                    if (action.equalsIgnoreCase("U") || action.equalsIgnoreCase("D")) {
                        break; // nhập đúng thì thoát vòng lặp
                    } else {
                        System.out.println("❌ Hành động không hợp lệ. Vui lòng chọn lại.");
                    }
                }

                if (action.equalsIgnoreCase("U")) {
                    System.out.print("Nhập Tên: ");
                    student.setName(scanner.nextLine());

                    student.setSemester(inputSemester("Nhập Học Kì (1 hoặc 2): "));

                    String course;
                    while (true) {
                        System.out.print("Chọn Ngôn Ngữ (Java/.Net/C/C++): ");
                        course = scanner.nextLine();
                        if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase(".Net") ||
                                course.equalsIgnoreCase("C") || course.equalsIgnoreCase("C++")) {
                            student.setCourse(course);
                            break;
                        } else {
                            System.out.println("❌ Lựa Chọn Ko Hợp Lệ, Vui Lòng Chọn Lại.");
                        }
                    }
                    System.out.println("✅ Update Thành Công.");
                } else { // chắc chắn là "D"
                    studentList.remove(student);
                    System.out.println("✅ Xoá Thành Công.");
                }
            }


            private void report() {
                if (studentList.isEmpty()) {
                    System.out.println("Không có học sinh nào.");
                    return;
                }

                // Tìm độ dài lớn nhất của cột "Tên"
                int maxNameLength = "Tên".length();
                for (Student s : studentList) {
                    if (s.getName().length() > maxNameLength) {
                        maxNameLength = s.getName().length();
                    }
                }

                // Tìm độ dài lớn nhất của cột "Khóa học"
                int maxCourseLength = "Khóa học".length();
                for (Student s : studentList) {
                    if (s.getCourse().length() > maxCourseLength) {
                        maxCourseLength = s.getCourse().length();
                    }
                }

                // Tạo format động dựa trên độ dài lớn nhất
                String format = "%-" + (maxNameLength + 2) + "s | %-" + (maxCourseLength + 2) + "s | %-10s\n";

                // In header
                System.out.printf(format, "Tên", "Khóa học", "Tổng số khóa học");

                // In dữ liệu
                List<String> processed = new ArrayList<>();
                for (Student s : studentList) {
                    if (!processed.contains(s.getName())) {
                        long total = studentList.stream()
                                .filter(x -> x.getName().equalsIgnoreCase(s.getName()))
                                .count();
                        System.out.printf(format, s.getName(), s.getCourse(), total);
                        processed.add(s.getName());
                    }
                }
            }


        }

        StudentManagement sm = new StudentManagement();
        sm.start();
    }
}
