package tinhdahinh;

//Tạo class phụ ngoài class chính
//Class phụ ko có phạm vi truy cập
class Vehicle {
    void run() {
        System.out.println("Vehicle is running");
    }
}

public class Ex_ghide extends Vehicle {
    void run() {
        System.out.println("Bike is running safely");
    }

    public static void main(String[] args) {
        Ex_ghide gd = new Ex_ghide();
        gd.run();
        Vehicle nvh = new Vehicle();
        nvh.run();
        System.out.println(BROWSER.Chrome);
    }
}

enum BROWSER { //chứa 3 giá trị, tạo tạm thời
    Chrome, Edge, Safari
}
