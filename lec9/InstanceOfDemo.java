

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec9;

import java.util.ArrayList;

public class InstanceOfDemo {
    public static void main(String[] args) {
        ArrayList<Animal3> list = new ArrayList<>();
        list.add(new Dog4());
        list.add(new Cat3());

        for (Animal3 a : list) {
            if (a instanceof Dog4) {
                System.out.println("This is Dog");
            } else if (a instanceof Cat3) {
                System.out.println("This is Cat");
            }
        }
    }
}
