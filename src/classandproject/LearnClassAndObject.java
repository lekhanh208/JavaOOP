package classandproject;

public class LearnClassAndObject {
    static String name = "Khanh";
    public void getName(){
        System.out.println(name);
    }

    //Cách tạo ra hàm get (bôi đen) chọn chuột phải --> getter

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public int age;
    public String city;
    public String address;

    public static void main(String[] args) {

        //gọi thành phần lớp khác thông qua tên class
        //phải có trạng thái static
        //Thông qua anonymous, phải có ()
        new LearnClassAndObject().getName();
    }
}
