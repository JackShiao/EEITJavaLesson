// List<Course> courses = dao.getAllCourse();
// long cid;
// do {
//     if (courses.isEmpty()) {
//         System.out.println("所有課程都已選完！");
//         break;
//     }

//     // 顯示目前還沒選的課程
//     for (Course course : courses) {
//         System.out.printf("%d. %s\n", course.getId(), course.getCname());
//     }
//     System.out.println("-------------");
//     System.out.println("Which? (0=結束)");

//     cid = scanner.nextLong();

//     if (cid != 0) {
//         // 找到對應課程
//         Course selected = null;
//         for (Course c : courses) {
//             if (c.getId() == cid) {
//                 selected = c;
//                 break;
//             }
//         }
//         if (selected != null) {
//             s1.addCourse(selected);
//             dao.update(s1);
//             courses.remove(selected); // 選過的課程移除
//         } else {
//             System.out.println("課程編號不存在，請重新輸入。");
//         }
//     }

// } while (cid != 0);