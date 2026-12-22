package in.samarth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


public class student {
    String name;
    int age;

    public student(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void getInfo(){
        System.out.println("student name is "+name);
        System.out.println("student age is "+age);
    }

}
