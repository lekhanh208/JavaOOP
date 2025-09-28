package kethua;

public class Person extends School{

    public String name;
    public int age;
    public float height;

    public String address;

    //Hàm xây dựng (constructor) khởi tạo và truyền tham số
    //Nhận giá trị từ từ khóa ở class con
    public Person(String name, int age, float height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        this.height = height;
    }
//Có thể xây dựng nhiều hàm xây dựng cho 1 class (dùng cho BT nếu bị vướng protected)
    public Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.address = address;
    }
    //Có thể dùng nhìu hàm xây dựng nhưng khác tham số
    //Hàm xây dựng khi cần truyền giá trị khác nhau cho thuộc tính sau mỗi lần khởi tạo class
    //có giá trị multi hơn khi khởi tạo class với nhìu bộ data

    public void getInfo() {
        System.out.println("Name:" + this.name);
        System.out.println("Age:" + this.age);
        System.out.println("Height:" + this.height);
        System.out.println("Address:" + this.address);

    }

    public static void main(String[] args) {
        Person ps = new Person("An",20,"HCM");
        ps.getInfo();

        Person ps2 = new Person("Minh",21,60);
        ps2.getInfo();
    }
}