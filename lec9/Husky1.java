/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec9;

public class Husky1 extends Dog1 {
    int price = 1500;

    void displayPrice() {
        System.out.println("Dog price: " + super.price);
        System.out.println("Husky price: " + price);
    }
}
