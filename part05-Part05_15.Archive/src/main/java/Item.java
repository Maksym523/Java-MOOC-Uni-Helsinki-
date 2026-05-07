/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mbeli
 */
public class Item {
    private String identifier;
    private String name;
    
    public Item(String identifier, String name) {
        this.identifier = identifier;
        this.name = name;
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean equals(Object compareItem) {
        if (this == compareItem) {
            return true;
        }
        
        if (!(compareItem instanceof Item)) {
            return false;
        }
        
        Item compare = (Item) compareItem;
        
        if (this.identifier.equals(compare.identifier)) {
            return true;
        }
        
        return false;
    }
    @Override   
    public String toString() {
        return this.identifier + ": " + this.name;
    }
}
