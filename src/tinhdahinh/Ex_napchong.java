package tinhdahinh;

public class Ex_napchong {
    public void tinhTong(int a, int b){
        System.out.println(a+b);
    }

    public void tinhTong(int a, int b, int c){
        System.out.println(a+b+c);

    }
// Tính đa hình thể hiện qua : Nạp choofng và ghi đè
    //+ thay đổi số lượng tham số
    //+ thay đổi kiểu dữ liệu tham số
    public static void main(String[] args) {
        Ex_napchong nc = new Ex_napchong();
        //Điền bao nhiu tham số tự động lấy hàm tương ứng
        nc.tinhTong(1,2);
    }
}
