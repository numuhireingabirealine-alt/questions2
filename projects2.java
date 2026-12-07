/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.projects2;

/**
 *
 * @author PC
 */
class Rectangle {
    int length;
    int width;

    int calculateArea() {
        return length * width;
    }
}

public class projects2 {
    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle();

        rectangle1.length = 10;
        rectangle1.width = 5;

        System.out.println("Area = " + rectangle1.calculateArea());
    }
}
