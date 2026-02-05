package tw.brad.h1.tutor;

import java.util.List;
import java.util.Scanner;

import tw.brad.h1.dao.SCDAO;
import tw.brad.h1.entity.Course;
import tw.brad.h1.entity.Student;

public class test {
    public static void main(String[] args) {
        SCDAO dao = new SCDAO();
        Student s1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Student ID: ");
        long sid = scanner.nextLong();

        s1 = dao.getStudentById(sid);
        System.out.printf("Welcome, %s", s1.getSname());

        // 以下可以做選課迴圈
        // J.
        long cid;
        List<Course> courses = dao.getAllCourse();
        do {
            if (courses.isEmpty()) {
                System.out.println("所有課程都已選完！");
                break;
            }

            System.out.println("-------------");
            // 顯示目前還沒選的課程
            for (Course course : courses) {
                System.out.printf("%d. %s\n", course.getId(), course.getCname());
            }
            System.out.println("-------------");
            System.out.println("Which? (0=結束)");

            cid = scanner.nextLong();

            if (cid != 0) {
                // 找到對應課程
                Course selected = null;
                for (Course c : courses) {
                    if (c.getId() == cid) {
                        selected = c;
                        break;
                    }
                }
                if (selected != null) {
                    s1.addCourse(selected);
                    courses.remove(selected); // 選過的課程移除
                } else {
                    System.out.println("課程編號不存在，請重新輸入。");
                }
            }

        } while (cid != 0);

        dao.update(s1);
    }
}
