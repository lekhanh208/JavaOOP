package tinhtruutuong;

public abstract class Sharp {
    //có cả phương thức abstract vs thường
    public void getColor(){
        System.out.println("red");
    };//Thường thì xài bth

    abstract double area(); //Phương thức abstract
    //abstract thì phải khai báo lại
//Abstract, Interface có tác dụng nhìn vô là biết luồng chạy
}
