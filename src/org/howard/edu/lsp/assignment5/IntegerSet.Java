package org.howard.edu.lsp.assignment5;

/*
•	Use standard Java coding practices and provide Javadoc for the class and every public method.
•	No design rationale or separate implementation report is required

•	All operations that return IntegerSet must return a new independent object and must not modify either input set.
*/ 

public class IntegerSet {

    public void clear(){

    }                 
    public int length(){

    }

    //true when both sets contain exactly the same elements, regardless of insertion order
    public boolean equals(IntegerSet b){

    }  
    public boolean contains(int value){

    }

    //return the respective integer; throw IllegalStateException when the set is empty
    public int largest(){

    }  
    
    //return the respective integer; throw IllegalStateException when the set is empty
    public int smallest(){

    }

    //ignores duplicate values
    public void add(int item){

    }
    
    //has no effect if the item is absent
    public void remove(int item){

    }

    //elements in either set
    public IntegerSet union(IntegerSet b){

    }

    //elements shared by both sets
    public IntegerSet intersect(IntegerSet b){
        
    }

    //elements in the current set but not b
    public IntegerSet diff(IntegerSet b){
        
    }

    //elements in b but not the current set (retain this assignment-specific definition)
    public IntegerSet complement(IntegerSet b){
        
    }

    //true when every element of the current set is present in b; an empty set is a subset of every set
    public boolean isSubsetOf(IntegerSet b){
        
    }

    //true when the two sets share no elements; empty sets are disjoint from all sets
    public boolean isDisjoint(IntegerSet b){
        
    }

    //returns a new set containing elements that occur in exactly one of the two sets. 
    // The implementation approach is entirely your choice
    public IntegerSet symmetricDiff(IntegerSet b){

    }

    public boolean isEmpty(){

    }
    
    //Override Object.toString() with @Override. 
    // Return elements in ascending numerical order, separated by a comma and one space, 
    // inside square brackets (for example, [-3, 0, 8, 15]). An empty set must produce [].         
    public String toString(){

    }

   
}