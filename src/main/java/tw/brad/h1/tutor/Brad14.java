package tw.brad.h1.tutor;

import tw.brad.h1.dao.SCDAO;
import tw.brad.h1.entity.Student;

public class Brad14 {
    public static void main(String[] args) {
        SCDAO dao = new SCDAO();
        dao.save(new Student("Brad"));
        dao.save(new Student("Andy"));
        dao.save(new Student("Peter"));
        Student s1 = dao.getStudentById(1L);
        System.out.println(s1.getSname());
    }
}
