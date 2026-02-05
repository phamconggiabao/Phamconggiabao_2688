/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec11;

public class Person1 {
    public String name;
    private double weight;

    public void setWeight(double weight) {
        if (weight < 0)
            System.out.println("Weight can not negative");
        else
            this.weight = weight;
    }
}

