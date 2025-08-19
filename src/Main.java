//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Person {
    private String Name;
    private String Surname;
    private int Age;
    private String Address;
    private String City;
    private int Zipcode;

    public Person(){
        Name = "John";
        Surname = "Doe";
        Age = 24;
        Address = "1234 W Jackson Blvd";
        City = "Buckeye";
        Zipcode = 80123;
    }

    public void displayInfo(){
        System.out.println(Name + " " + Surname);
        System.out.println(Age + " year(s) old.");
        System.out.println("Address: " + Address + ", " + City + " " + Zipcode);
    }
}

public class Main {
    public static void main(String[] args) {
        Person person = new Person();
        person.displayInfo();
    }
}