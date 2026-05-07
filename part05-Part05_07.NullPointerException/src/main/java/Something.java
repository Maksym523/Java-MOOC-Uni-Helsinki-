/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mbeli
 */
public class Something {
    int number;
    
    public Something(int value) {
        this.number = value;
    }
    
    public int increaseBy(int number) {
        return this.number += number; 
    }
    
    public String toString() {
        return "The value of object is " + this.number;
    }
}
