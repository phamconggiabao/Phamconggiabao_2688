/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec8;

public class ConstructorOverloadDemo {
    int id;
    String name;
    int age;

    ConstructorOverloadDemo(int id, String name) {
        this.id = id;
        this.name = name;
    }

    ConstructorOverloadDemo(int id, String name, int age) {
        this(id, name);
        this.age = age;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}
