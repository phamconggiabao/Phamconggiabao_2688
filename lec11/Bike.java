/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec11;

public class Bike {
    final int speedlimit = 90;

    void run() {
        speedlimit = 400; // Compile Time Error
    }

    public static void main(String[] args) {
        Bike obj = new Bike();
        obj.run();
    }
}
