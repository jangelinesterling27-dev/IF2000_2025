/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package if2000_introduccionprogra;
public class Person {
    
     
    private String Name;
    private String lastName;
    private String id;
    private String phone;
    private int age;

    public Person() {
    }

    public Person(String Name, String lastName, String id, String phone, int age) {
        this.Name = Name;
        this.lastName = lastName;
        this.id = id;
        this.phone = phone;
        this.age = age;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "Name=" + Name + ", lastName="
                + lastName + ", id="
                + id + ", phone=" + phone 
                + ", age=" + age + '}';
    }
    
}
