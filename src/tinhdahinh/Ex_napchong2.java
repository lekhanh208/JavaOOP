package tinhdahinh;

public class Ex_napchong2 {
//    int add(int a, int b) {
//        return a + b;
//    }

    public double add(double a, double b) {
        return a + b;
    }
    public void add() {}

    public static void main(String[] args) {
        Ex_napchong2 nc2 = new Ex_napchong2();
        System.out.println((int)nc2.add(5,0.5)); //ép kiểu dữ liệu
        System.out.println(String.valueOf(nc2.add(5,0.5))); //ép sang kiểu dữ liệu String
    }
}
