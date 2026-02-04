package tw.brad.h1.tutor;

import tw.brad.h1.dao.SCDAO;
import tw.brad.h1.entity.Course;

public class Brad15 {
    public static void main(String[] args) {
        SCDAO dao = new SCDAO();
        dao.save(new Course("Java"));
        dao.save(new Course("Tomcat"));
        dao.save(new Course("Hibernate"));
        dao.save(new Course("JDBC"));
        dao.save(new Course("Spring"));
    }
}
