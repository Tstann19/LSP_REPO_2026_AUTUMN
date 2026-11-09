package org.howard.edu.lsp.assignment6;

import java.util.TreeSet;
import java.util.SortedSet;

/**
 * This class represents a set of integers and provides various operations to manipulate and query the set.
 * IntegerSet
 */
public class IntegerSet {

    private SortedSet<Integer> elements = new TreeSet<>();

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

    /**
     * Finds and returns the largest element in the IntegerSet.
     * 
     * @return the largest element in the IntegerSet
     * @throws IllegalStateException if the set is empty
     */
    //return the respective integer; throw IllegalStateException when the set is empty
    public int largest(){
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        // Return the last (largest) element in the TreeSet
        return elements.last();
    }  
    
    /**
     * Finds and returns the smallest element in the IntegerSet.
     * 
     * @return the smallest element in the IntegerSet
     * @throws IllegalStateException if the set is empty
     */
    public int smallest(){
        if (elements.isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }
        // Return the first (smallest) element in the TreeSet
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


    /**
     * Returns a new IntegerSet that is the union of the current set and the specified set.
     * 
     * @param b
     * @return a new IntegerSet that is the union of the current set and the specified set
     */
    public IntegerSet union(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        resultSet.elements.addAll(b.elements);
        return resultSet;
    }

    /**
     * Returns a new IntegerSet that is the intersection of the current set and the specified set.
     * 
     * 
     * @param b
     * @return a new IntegerSet that is the intersection of the current set and the specified set
     */
    public IntegerSet intersect(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        resultSet.elements.retainAll(b.elements);
        return resultSet;
    }

    /**
     * Returns a new IntegerSet that is the difference of the current set and the specified set.
     * The difference of two sets A and B is the set of elements that are in A but not in B.
     * 
     * @param b
     * @return a new IntegerSet that is the difference of the current set and the specified set
     */
    public IntegerSet diff(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        resultSet.elements.removeAll(b.elements);
        return resultSet;
    }

    /**
     * Returns a new IntegerSet that is the complement of the current set with respect to the specified set.
     * Complement of A with respect to B is defined as the set of elements in B that are not in A.
     * 
     * @param b
     * @return a new IntegerSet that is the complement of the current set with respect to the specified set
     */
    public IntegerSet complement(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(b.elements);
        resultSet.elements.removeAll(this.elements);
        return resultSet;
    }

    /**
     * Checks if the current IntegerSet is a subset of the specified IntegerSet.
     * Empty sets are considered subsets of all sets.
     * 
     * @param b
     * @return true if the current IntegerSet is a subset of the specified IntegerSet, false otherwise
     */
    public boolean isSubsetOf(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        if (resultSet.elements.isEmpty()) {
            return true; 
        }
        return b.elements.containsAll(resultSet.elements);
    }

    /**
     * Checks if the current IntegerSet is disjoint from the specified IntegerSet.
     * Disjoint sets have no elements in common. Empty sets are considered disjoint from all sets.
     * 
     * @param b
     * @return true if the current IntegerSet is disjoint from the specified IntegerSet, false otherwise
     */
    public boolean isDisjoint(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        return resultSet.elements.stream().noneMatch(b.elements::contains);
    }

    /**
     * Returns a new IntegerSet that is the symmetric difference of the current set and the specified set.
     * The symmetric difference is the set of elements that are in either of the sets, but not in both.
     * 
     * @param b
     * @return a new IntegerSet that is the symmetric difference of the current set and the specified set
     */
    public IntegerSet symmetricDiff(IntegerSet b){
        IntegerSet resultSet = new IntegerSet();
        resultSet.elements.addAll(this.elements);
        resultSet.elements.removeAll(b.elements);

        SortedSet<Integer> tempSet = new TreeSet<>(b.elements);
        tempSet.removeAll(this.elements);
        
        resultSet.elements.addAll(tempSet);
        return resultSet;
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
