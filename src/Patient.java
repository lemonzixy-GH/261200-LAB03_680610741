//680610741 Chayanon Pongklang
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group
    private String phoneNumber; // patient's phone number

    // constructor เดิม (5 พารามิเตอร์) เรียกต่อไปยัง constructor ตัวเต็ม
    public Patient(int id, String name, int birthYear, double height, double weight){
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // constructor ตัวเต็ม (7 พารามิเตอร์)
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber){
        this.id = id;
        this.name = name;
        if (birthYear <= 2026) //ปีเกิดน้อยกว่าเท่ากับ 2026 ให้พิมพ์ปีเกิด
        {this.birthYear = birthYear;} else {this.birthYear = 2000;} //ไม่ใช่พิมพ์ปี 2000
        if (height >= 30 && height <= 300) //ส่วนสูงอยู่ในช่วง 30 - 300 พิมพ์ส่วนสูง
        {this.height = height;}else {this.height = 150;} //ถ้าไม่พิมพ์ 150
        if (weight >= 0.5 && weight <= 300) //น้ำหนัก 0.5- 300 พิมพ์น้ำหนัก
        {this.weight = weight;}else {this.weight = 50;} //ถ้าไม่พิมพ์ 50
        if (bloodGroup != null && bloodGroup.matches("A|B|AB|O")) //กรุ๊ปเลือดต้องเป็น A, B, AB หรือ O
        {this.bloodGroup = bloodGroup;} else {this.bloodGroup = "Unknown";} //ถ้าไม่ใช่เก็บ Unknown
        if (phoneNumber != null && phoneNumber.matches("\\d{3}-\\d{3}-\\d{4}")) //รูปแบบ xxx-xxx-xxxx
        {this.phoneNumber = phoneNumber;} else {this.phoneNumber = "Unknown";} //ถ้าไม่ใช่เก็บ Unknown
    }

    public int getId () {
        return id;
    }

    public String getName () {
        return name;
    }

    public int getBirthYear () {
        return birthYear;
    }

    public double getHeight () {
        return height;
    }

    public double getWeight () {
        if (weight >= 0){return weight;} //ถ้าน้ำหนักน้อยกว่าหรือเท่ากับ 0 พิมพ์ค่า -1
        else{return -1;}
    }

    public String getBloodGroup () {
        return bloodGroup;
    }

    public String getPhoneNumber () {
        return phoneNumber;
    }

    public double getBMI () {
        double heightInMeters = height / 100.0; //แปลงเซนติเมตรเป็นเมตร
        return weight / (heightInMeters * heightInMeters);
    }

    public int getAge ( int currentYear){
        // verify currentyear
        if (currentYear > 2000) { //ถ้าปีเกิด มากกว่า 2000 ได้ค่า ปีปัจจุบัน - ปีเกิด
            return currentYear - birthYear;
        } else {
            return -1; //ถ้าไม่ได้ค่า -1
        }
    }
    public String getDetails ( int currentYear){
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
    }
}