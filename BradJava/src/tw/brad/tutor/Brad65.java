package tw.brad.tutor;

public class Brad65 {
    public static void main(String[] args) {
        Point p = new Point(12, 34);
        System.out.println(p.x() + ":" + p.y());
        System.out.println(p.x() + p.y());
        System.out.println(p.x() - p.y());
        System.out.println(p.x() * p.y());
        System.out.println(p.x() / p.y()+ "..." + p.x() % p.y());
    }
}
