package tinhdonggoi;

public class LearnTinhDongGoi {
    public static void main(String[] args) {
        Student std = new Student();
        System.out.println(std.getSchoolName());

        //Set thông tin vào cho class student
        std.setName("Khanh");
        std.setAge(120);
        std.setId("17005340");
        //Lay ra thông tin
        System.out.println(std.getId());
        System.out.println(std.getName());
        System.out.println(std.getAge());
        System.out.println(std.getGender());
        System.out.println(std.getEmail());
    }
}
