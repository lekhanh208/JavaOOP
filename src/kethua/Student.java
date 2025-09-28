package kethua;

public class Student extends Person {
    //trong Java chỉ cho ke thừa từ 1 class
    String universityName;

    //Hàm xây dựng
    public Student(String name2, int age2, float height2, String universityName) {
        //Nếu lớp cha có hàm xây dựng thì lớp con
        //phải dùng từ khóa super để truyền vào đủ tham số
        //đúng với kiểu dữ liệu của hàm xây dựng lớp cha
        //Không cần giống tên
        super(name2, age2, height2); // nó truyền ngược về class cha
        //Nếu lớp cha ko có hàm xây dựng thì ko cần dùng super
        //hoặc có dùng thì khỏi truyền tham số vào

        this.universityName = universityName;
        //this. là lấy tên thuộc tính trong class = tên tham số trong phương thức
    }

    public void getInfoChild() {
        super.getInfo(); //của Person thông qua khóa super
        System.out.println("University Name:" + this.universityName);
    }

    public static void main(String[] args) {
        Student student = new Student("Nhung", 40, 160, "FTU");
        student.getInfoChild();
        //Nếu dùng get Info thì lấy của class cha
        //chỉ gọi 3 thằng name, age, height
        student.getSchoolName();
        //Chúng ta đc phép kế thừa liên hoàn từ lớp cha
        //VD: school > Person > Student
    }

}
