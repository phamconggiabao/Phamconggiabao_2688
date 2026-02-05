
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec8;


public class OverloadByOrder {
    void show(String name, int age) {
        System.out.println(name + " - " + age);
    }

    void show(int age, String name) {
        System.out.println(age + " - " + name);
    }
}
