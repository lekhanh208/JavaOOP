package phamvitruycap;

public class ClassB {
    protected int data = 40;

    protected void msg() {
        System.out.println("Hello java");
    }

    public static void main(String[] args) {
        ClassB obj = new ClassB(); //private chỉ sử dụng trong
        //nội bộ class
        //protected chỉ sử dụng trong nội bộ package
        //Ngoài class nhưng trong nội bộ package
        obj.msg();
    }
}

