/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec9;
public class PolymorphismDemo {
    public static void main(String[] args) {
        Animal2 a1 = new Dog3();
        Animal2 a2 = new Cat2();

        a1.makeSound();
        a2.makeSound();
    }
}
