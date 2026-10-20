package org.howard.edu.lsp.assignment5;

import java.util.Set;
import java.util.TreeSet;

/*
•	Use standard Java coding practices and provide Javadoc for the class and every public method.
•	No design rationale or separate implementation report is required

	All operations that return IntegerSet must return a new independent object and must not modify either input set.

*/ 

public class IntegerSet {

    private Set<Integer> elements = new TreeSet<>();

    /**
     * Clears the IntegerSet, removing all elements.
     */
    public void clear(){
        elements.clear();
    } 
    
    /**
     * Returns the number of elements in the IntegerSet.
     * 
     * @return the number of elements in the IntegerSet
     */
    public int length(){
        return elements.size();
    }

    /**
     * Checks if the current IntegerSet has the same elements as the specified IntegerSet.
     * 
     * @param b
     * @return true if the two IntegerSets are equal, false otherwise
     */
    public boolean equals(IntegerSet b){
        return elements.equals(b.elements);
    }
    
    /**
     * Checks if the IntegerSet contains the specified value.
     * 
     * @param value
     * @return true if the IntegerSet contains the specified value, false otherwise
     */
    public boolean contains(int value){
        return elements.contains(value);
    }

    //return the respective integer; throw IllegalStateException when the set is empty
    public int largest(){
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return elements.max();
    }  
    
    //return the respective integer; throw IllegalStateException when the set is empty
    public int smallest(){
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        return elements.first();
    }

    /**
     * Adds the specified element to the set. 
     * If the element already exists, it will not be added again.
     * 
     * @param item
     */
    public void add(int item){
        elements.add(item);
    }
    
    /**
     * Removes the specified element from the set.
     * Has no effect if the item is absent
     * 
     * @param item the element to be removed
     */
    public void remove(int item){
        elements.remove(item);
    }

    //elements in either set
    public IntegerSet union(IntegerSet b){
        elements.addAll(b.elements);
        return this;
    }

    //elements shared by both sets
    public IntegerSet intersect(IntegerSet b){
        elements.retainAll(b.elements);
        return this;
    }

    //elements in the current set but not b
    public IntegerSet diff(IntegerSet b){
        elements.removeAll(b.elements);
        return this;
    }

    //elements in b but not the current set (retain this assignment-specific definition)
    public IntegerSet complement(IntegerSet b){
        elements.removeAll(b.elements);
        return this;
    }

    //true when every element of the current set is present in b; an empty set is a subset of every set
    public boolean isSubsetOf(IntegerSet b){
        return elements.containsAll(b.elements);
    }

    //true when the two sets share no elements; empty sets are disjoint from all sets
    public boolean isDisjoint(IntegerSet b){
        return elements.retainAll(b.elements);
    }

    //returns a new set containing elements that occur in exactly one of the two sets. 
    // The implementation approach is entirely your choice
    public IntegerSet symmetricDiff(IntegerSet b){

    }

    /**
     * Checks if the IntegerSet is empty.
     * 
     * @return true if the IntegerSet is empty, false otherwise
     */
    public boolean isEmpty(){
        return elements.isEmpty();
    }

    @Override
    /**   
     * Return elements in ascending numerical order, separated by a comma and one space; inside square brackets
     * 
     * @return String representation of the IntegerSet in ascending order
     */        
    public String toString(){
        return elements.toString();
    }

}