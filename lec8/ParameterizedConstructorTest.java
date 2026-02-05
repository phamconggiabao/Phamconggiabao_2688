

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec8;

public class ParameterizedConstructorTest {
    public static void main(String[] args) {
        ParameterizedConstructorDemo s1 =
                new ParameterizedConstructorDemo(111, "Karan");
        ParameterizedConstructorDemo s2 =
                new ParameterizedConstructorDemo(222, "Aryan");

        s1.display();
        s2.display();
    }
}

