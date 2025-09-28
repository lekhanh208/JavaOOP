package phamvitruycap;

import phamvitruycap.package_child.ClassC;

public class LearnProtected extends ClassC {
    public static void main(String[] args) {
        ClassB classB = new ClassB();

        classB.msg();
        System.out.println(classB.data);
//Gọi hàm protected ngoài package - thông qua kế thừa ClassC
        LearnProtected learnProtected = new LearnProtected();
        learnProtected.showInfo();



    }
}
