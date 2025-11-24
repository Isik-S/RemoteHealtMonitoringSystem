//Superclass for the patient and doctor class because of their similarities and code reusability
public class Person {
    protected String name;
    protected int age;
    protected String gender;
    protected String id;

    public Person(String name, int age, String gender, String id) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.id = id;
    }
}
