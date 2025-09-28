package phamvitruycap;

public class ClassA {
    private int data = 40;

    private void msg(){
        System.out.println("Hello java");
    }

    public static void main(String[] args) {
        ClassA classA = new ClassA(); //private chỉ sử dụng trong
        //nội bộ class
        //protected chỉ sử dụng trong nội bộ package
        //Ngoài class nhưng trong nội bộ package
        classA.msg();
    }
}
