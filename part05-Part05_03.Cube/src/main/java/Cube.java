/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mbeli
 */
public class Cube {
    private int edgeLength;
    private int volume;
    
    public Cube(int edgeLength) {
        this.edgeLength = edgeLength;
    }
    
    public int volume() {
        return this.volume = edgeLength * edgeLength * edgeLength;
    }
    
    public int getEdgeLength() {
        return this.edgeLength;
    }
    
    public int getVolume() {
        return this.volume;
    } 
    
    public String toString() {
        return "The length of the edge is " + this.edgeLength + " and the volume " + volume();
    }
}
