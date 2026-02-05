/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec8;
public class StudentInstanceTest {
    public static void main(String[] args) {
        StudentInstance s1 = new StudentInstance();
        StudentInstance s2 = new StudentInstance();

        s1.name = "Nam";
        s1.age = 20;

        s2.name = "Lan";
        s2.age = 21;

        s1.show();
        s2.show();
    }
}
