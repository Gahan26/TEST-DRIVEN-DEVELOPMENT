/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication53;

/**
 *
 * @author HP
 */

import java.util.Scanner;

class Calculator {

   
    public int add(int a, int b) {
        return a + b;
    }

    
    public int subtract(int a, int b) {
        return a + b;
    }

    
    public int multiply(int a, int b) {
        return a * b;
    }

    
    public int divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a / b;
    }
}
change this code so that red green refactor  order will be subtraction multiplication addition division and tell how to fail the test 




