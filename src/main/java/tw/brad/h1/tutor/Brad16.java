package tw.brad.h1.tutor;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

import tw.brad.h1.dao.SCDAO;
import tw.brad.h1.entity.Course;
import tw.brad.h1.entity.Student;

public class Brad16 {
    public static void main(String[] args) {
        SCDAO dao = new SCDAO();
        Student s1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Student ID: ");
        long sid = scanner.nextLong();

        s1 = dao.getStudentById(sid);
        System.out.printf("Welcome, %s", s1.getSname());

        // 以下可以做選課迴圈
        while (true) {
            List<Course> courses = dao.getAllCourse();
            for (Course course : courses) {
                if (!isExist(s1, course.getStudent())) {
                    System.out.printf("%d. %s\n", course.getId(), course.getCname());
                }
            }
            System.out.println("-------------");
            System.out.println("Which? (0: for EXIST)");
            long cid = scanner.nextLong();
            
            if (cid <= 0) break;

            s1.addCourse(dao.getCourseById(cid));
            dao.update(s1);
        }
    }

    static boolean isExist(Student s, Set<Student> students) {
        return students.stream()
                .anyMatch(student -> student.getId().equals(s.getId()));
    }

}
