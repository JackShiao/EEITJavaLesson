package tw.brad.h2;

import tw.brad.h2.entity.User;

public class Brad07 {
    public static void main(String[] args) {
        User user = new User.UserBuilder("Brad")
                .id(1)
                .age(18)
                .gender(true)
                .build();
        System.out.printf("%d:%s,%d,%b\n",
                user.getId(),
                user.getName(),
                user.getAge(),
                user.isGender());
        System.out.println("------------");

        User user2 = User.builder("Amy")
                .id(2)
                .age(20)
                .gender(false)
                .build();
        System.out.printf("%d:%s,%d,%b\n",
                user2.getId(),
                user2.getName(),
                user2.getAge(),
                user2.isGender());
    }
}
