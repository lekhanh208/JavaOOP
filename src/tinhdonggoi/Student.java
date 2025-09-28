package tinhdonggoi;

public class Student {
    //biến thể hiện giá trị của sinh viên
    private String id;
    private String name;
    private int age;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private final String schoolName = "FTU"; // Biến hằng

    //Get value
    //Chỉ tạo đưc hàm get ở biến hằng
    public String getSchoolName() {
        return schoolName;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    //Set value
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 100) {
            System.out.println("Tuổi không được quá 100");
        } else {
            this.age = age;
        }
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
