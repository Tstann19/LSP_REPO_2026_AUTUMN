package org.howard.edu.lsp.assignment6;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
 
/**
 * Assignment 6: JUnit 5 tests for IntegerSet.
 *
 * Complete every Todo. Do not remove, rename, or disable test methods.
 * Each test must contain meaningful assertions and run independently.
 */


public class IntegerSetTest {
 
    // ===== clear() =====
 
    /**
     * Create a populated set; call clear(); assert that it is empty and its length is zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsPopulatedSet() {

        IntegerSet set = new IntegerSet();  // Creates a new IntegerSet object that's populated with some integers
        set.add(1);
        set.add(2);
        set.add(3);

        set.clear();                        // Calls the clear() method to remove all elements from the set

        assertTrue(set.isEmpty());          // Assert that the set is empty
        assertEquals(0, set.length());      // Assert that the length of the set is zero
    }
 
    /**
     * Clear an already empty set; verify it remains empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsEmptySet() {
    
        IntegerSet set = new IntegerSet();      // Creates a new IntegerSet object that's empty
 
        set.clear();                            // Calls the clear() method to remove all elements from the set

        assertTrue(set.isEmpty());              // Assert that the set is still empty
        assertEquals(0, set.length());          // Assert that the length of the set is still zero
    }
 
    // ===== length() =====
 
    /**
     * Add repeated and unique integers; assert the number of distinct elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthCountsUniqueElements() {

        IntegerSet set = new IntegerSet(); //Initialize a new IntegerSet object
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);
        set.add(3);
        set.add(3);

        int length = set.length();          // Call the length() method to get the number of distinct elements in the set
        
        assertEquals(3, length);            // Assert that the length is equal to 3, since there are 3 unique elements (1, 2, 3) in the set
    }
 
    /**
     * Verify a new empty set has length zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthEmptySetLength() {
    
        IntegerSet set = new IntegerSet(); // Initialize a new IntegerSet object

        int length = set.length();          // Call the length() method to get the number of distinct elements in the set

        assertEquals(0, length);            // Assert that the length is equal to 0, since the set is empty
    }
 
    // ===== equals() =====
 
    /**
     * Construct sets with identical elements in different insertion orders; assert equality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {

        IntegerSet set1 = new IntegerSet();     //Initialize set1
        set1.add(1);
        set1.add(2); 

        IntegerSet set2 = new IntegerSet();     //Initialize set2
        set2.add(2);
        set2.add(1);

        boolean areEqual = set1.equals(set2);   // Call the equals() method to check if set1 and set2 are equal
  
        assertTrue(areEqual);                   // Assert that set1 and set2 are equal
    }
 
    /**
     * Construct sets of equal length with different elements; assert inequality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsDetectsDifferentContents() {

        IntegerSet set1 = new IntegerSet();         // Initialize set1
        set1.add(1);
        set1.add(2);
        set1.add(3);

        IntegerSet set2 = new IntegerSet();         // Initialize set2 with different elements
        set2.add(5);
        set2.add(9);
        set2.add(4);

        boolean areEqual = set1.equals(set2);       // Call the equals() method to check if set1 and set2 are equal

        assertFalse(areEqual);                      // Assert that set1 and set2 are not equal
    }
 
    /**
     * Verify two separately constructed empty sets compare equal.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsEmptySetsEqual() {

        IntegerSet set1 = new IntegerSet();                         // Initialize set1
        IntegerSet set2 = new IntegerSet();                         // Initialize set2

        boolean areEqual = set1.equals(set2);                       // Call the equals() method to check if set1 and set2 are equal

        assertTrue(areEqual);                                       // Assert that set1 and set2 are equal
    }
 
    /**
     * Verify a set equals itself and differs from a set of another size.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {

        IntegerSet set1 = new IntegerSet();                         // Initialize set1
        set1.add(1);
        set1.add(2);
        set1.add(3);

        IntegerSet set2 = new IntegerSet();                         // Initialize set2
        set2.add(1);
        set2.add(2);

        boolean areEqualSelf = set1.equals(set1);                   // Call the equals() method to check if set1 equals itself
        boolean areEqual = set1.equals(set2);                       // Call the equals() method to check if set1 and set2 are equal

        assertTrue(areEqualSelf);                                   // Assert that set1 equals itself
        assertFalse(areEqual);                                      // Assert that set1 and set2 are not equal
    }
 
    // ===== contains() =====
 
    /**
     * Verify contains() is true for a present element and false for an absent one.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsPresentAndAbsent() {

        IntegerSet set = new IntegerSet();                             // Initialize a new IntegerSet set
        set.add(1);
        set.add(2);
        set.add(3);

        boolean containsPresent = set.contains(2);              // Check if the set contains the present element
        boolean containsAbsent = set.contains(4);               // Check if the set contains the absent

        assertTrue(containsPresent);                                   // Assert that the set contains the present element
        assertFalse(containsAbsent);                                   // Assert that the set does not contain the absent element
    }
 
    /**
     * Verify an empty set does not contain an arbitrary integer.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsEmptySetContainsNothing() {

        IntegerSet set = new IntegerSet();                               // Initialize a new IntegerSet object
  
        boolean contains = set.contains(5);                       // Check if the empty set contains an arbitrary integer

        assertFalse(contains);                                          // Assert that the empty set does not contain the arbitrary integer
    }
 
    // ===== largest() =====
 
    /**
     * Verify largest() returns the maximum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {

        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet set
        set.add(-10);
        set.add(0);
        set.add(15);

        int largest = set.largest();                // Call the largest() method to get the maximum value in the set

        assertEquals(15, largest);                  // Assert that the largest value is 15
    }   
 
    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestEmptySetThrowsException() {
   
        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet object

        assertThrows(IllegalStateException.class, () -> {
            set.largest();                // Call the largest() method on an empty set
        });
    }
 
    // ===== smallest() =====
 
    /**
     * Verify smallest() returns the minimum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {

        IntegerSet set = new IntegerSet();            // Initialize a new IntegerSet set
        set.add(-10);
        set.add(0);
        set.add(15);

        int smallest = set.smallest();                // Call the smallest() method to get the minimum value in the set

        assertEquals(-10, smallest);                  // Assert that the smallest value is -10
    }
 
    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestEmptySetThrowsException() {

        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet object

        assertThrows(IllegalStateException.class, () -> {
            set.smallest();                         // Call the smallest() method on an empty set
        });

    }
 
    // ===== add() =====
 
    /**
     * Add the same integer repeatedly; verify only one copy exists.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddIgnoresDuplicates() {

        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet set
        set.add(5);
        set.add(5);
        set.add(5);
        set.add(5);

        int length = set.length();                  // Call the length() method to get the number of distinct elements in the set

        assertEquals(1, length);                    // Assert that the length is 1, since only one copy of the integer should exist
    }
 
    /**
     * Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {

        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet object

        set.add(Integer.MIN_VALUE);                 // Add Integer.MIN_VALUE to the set
        set.add(Integer.MAX_VALUE);                 // Add Integer.MAX_VALUE to the set
        set.add(0);                           // Add zero to the set
  
        assertEquals(3, set.length());             // Assert that the length is 3
    }
 
    // ===== remove() =====
 
    /**
     * Remove a present element; verify it is absent and others remain.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveRemovesExistingElement() {
  
        IntegerSet set = new IntegerSet();               // Initialize a new IntegerSet set
        set.add(5);
        set.add(10);
        set.add(15);    

        set.remove(10);                             // Remove the element 10 from the set

        assertFalse(set.contains(10));             // Assert that the set no longer contains the removed element
        assertTrue(set.contains(5));               // Assert that the set still contains the other elements
        assertTrue(set.contains(15));              // Assert that the set still contains the other elements
    }
 
    /**
     * Remove an absent element; verify the set is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {

        IntegerSet set = new IntegerSet();          // Initialize a new IntegerSet set
        set.add(5);
        set.add(10);
        set.add(15);

        set.remove(20);                             // Remove an absent element from the set

        assertTrue(set.contains(5));               // Assert that the set still contains the other elements
        assertTrue(set.contains(10));              
        assertTrue(set.contains(15));              
    }
 
    // ===== union() =====
 
    /**
     * Verify union() contains all distinct elements from two overlapping sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionOverlappingSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(5);
        set1.add(10);
        set1.add(15);

        IntegerSet set2 = new IntegerSet();
        set2.add(10);
        set2.add(15);
        set2.add(20);

        IntegerSet result = set1.union(set2);             // Call the union() method to get the union of set1 and set2

        assertTrue(result.contains(5));            // Assert that the result contains all distinct elements from both sets
        assertTrue(result.contains(10));
        assertTrue(result.contains(15));
        assertTrue(result.contains(20));
        assertEquals(4, result.length());          // Assert that the length of the result is 4
    }
 
    /**
     * Verify union with an empty set and with the same object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testUnionEmptyAndSameOperand() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet(); 

        IntegerSet result1 = set1.union(set2);       // Union with an empty set
        IntegerSet result2 = set1.union(set1);       // Union with the same object

        assertTrue(result1.contains(1));      // Assert that the result of union with an empty set contains the original element
        assertEquals(1, result1.length());          // Assert that the length of the result is 1

        assertTrue(result2.contains(1));      // Assert that the result of union with the same object contains the original element
        assertEquals(1, result2.length());          // Assert that the length of the result is 1
    }
 
    /**
     * Verify both inputs remain unchanged; modify the result and verify the inputs are still unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testUnionDoesNotMutateInputs() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        IntegerSet set2 = new IntegerSet();
        set2.add(2);

        IntegerSet result = set1.union(set2); // Perform union operation
        result.add(3); // Modify the result set

        assertTrue(set1.contains(1)); // Assert that set1 is still unchanged
        assertTrue(set2.contains(2)); // Assert that set2 is still unchanged
        assertFalse(set1.contains(3)); // Assert that set1 does not contain the added element
        assertFalse(set2.contains(3)); // Assert that set2 does not contain the added element
    }
 
    // ===== intersect() =====
 
    /**
     * Verify intersection contains exactly the shared elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectOverlappingSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);

        IntegerSet set2 = new IntegerSet();
        set2.add(2);
        set2.add(3);

        IntegerSet result = set1.intersect(set2);           // Perform intersection operation

        assertTrue(result.contains(2));              // Assert that the result contains the shared element
        assertFalse(result.contains(1));             // Assert that the result does not contain non-shared elements
        assertFalse(result.contains(3));             // Assert that the result does not contain non-shared elements
        assertEquals(1, result.length());                   // Assert that the length of the result is 1
    }
 
    /**
     * Verify disjoint intersection is empty and self-intersection is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIntersectDisjointAndSameOperand() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(2);
  
        IntegerSet disjointResult = set1.intersect(set2);       // Perform intersection on disjoint sets
        IntegerSet selfResult = set1.intersect(set1);           // Perform intersection on the same

        assertTrue(disjointResult.isEmpty());                   // Assert that the intersection is empty
        assertEquals(1, selfResult.length());                   // Assert that the intersection is unchanged and has length 1
        assertTrue(selfResult.contains(1));               // Assert that the intersection contains the original element
    }
 
    /**
     * Modify the intersection result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testIntersectIndependentResult() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);

        IntegerSet result = set1.intersect(set2);                     // Perform intersection operation
        result.add(2);                                          // Modify the result set

        assertTrue(set1.contains(1));                          // Assert that set1 is still unchanged
        assertTrue(set2.contains(1));                          // Assert that set2 is still unchanged
        assertFalse(set1.contains(2));                         // Assert that set1 does not contain the added element
        assertFalse(set2.contains(2));                         // Assert that set2 does not contain the added element
    }
 
    // ===== diff() =====
 
    /**
     * Verify A.diff(B) returns elements in A but not B, and distinguish direction.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffDirectionMatters() {

        IntegerSet setA = new IntegerSet();
        setA.add(1);
        setA.add(2);

        IntegerSet setB = new IntegerSet();
        setB.add(2);

        IntegerSet resultAminusB = setA.diff(setB);
        IntegerSet resultBminusA = setB.diff(setA);

        assertTrue(resultAminusB.contains(1)); // A - B should contain 1
        assertFalse(resultAminusB.contains(2)); // A - B should not contain 2
        assertTrue(resultBminusA.isEmpty()); // B - A should be empty
    }
 
    /**
     * Verify difference with an empty set and difference with itself.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffEmptyAndSameOperand() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        IntegerSet set2 = new IntegerSet();                     // Empty set    

        IntegerSet result1 = set1.diff(set2);                   // Difference with an empty set
        IntegerSet result2 = set1.diff(set1);                   // Difference with itself

        assertTrue(result1.contains(1));                 // Assert that the result of diff contains the original element
        assertEquals(1, result1.length());                      // Assert that the length of the result is 1
        assertTrue(result2.isEmpty());                          // Assert that the result of difference with itself is empty
    }
 
    /**
     * Modify the difference result and verify neither input changes.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testDiffIndependentResult() {
  
        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);
        IntegerSet set2 = new IntegerSet();
        set2.add(2);

        IntegerSet result = set1.diff(set2);
        result.add(3);                           // Modify the result set

        assertTrue(set1.contains(1));           // Assert that set1 is still unchanged
        assertTrue(set1.contains(2));           // Assert that set1 is still unchanged
        assertTrue(set2.contains(2));           // Assert that set2 is still unchanged
        assertFalse(set1.contains(3));          // Assert that set1 does not contain the added element
        assertFalse(set2.contains(3));          // Assert that set2 does not contain the added element

    }
 
    // ===== complement() =====
 
    /**
     * Verify A.complement(B) returns elements in B but not A.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementReverseDifference() {

        IntegerSet setA = new IntegerSet();
        setA.add(1);
        IntegerSet setB = new IntegerSet();
        setB.add(1);
        setB.add(2);
        setB.add(3);

        IntegerSet result = setA.complement(setB);           // Call the complement() method to get the elements in B but not in A

        assertTrue(result.contains(2));               // Assert that the result contains 2
        assertTrue(result.contains(3));               // Assert that the result contains 3
        assertFalse(result.contains(1));              // Assert that the result does not contain 1
    }
 
    /**
     * Verify complement with an empty receiver and with an empty argument.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testComplementEmptyOperands() {

        IntegerSet set1 = new IntegerSet();                 // Empty receiver
        IntegerSet set2 = new IntegerSet();                 // Empty argument
  
        IntegerSet result1 = set1.complement(set2);         // Complement with empty receiver
        IntegerSet result2 = set2.complement(set1);         // Complement with empty argument

        assertTrue(result1.isEmpty());                      // Assert that the result is empty
        assertTrue(result2.isEmpty());                      // Assert that the result is empty
    }
 
    /**
     * Modify the complement result and verify neither input changes.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testComplementIndependentResult() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);

        IntegerSet result = set1.complement(set2);
        result.add(2);                                      // Modify the result set

        assertTrue(set1.contains(1));                      // Assert that set1 is still unchanged
        assertTrue(set2.contains(1));                      // Assert that set2 is still unchanged
        assertFalse(set1.contains(2));                     // Assert that set1 does not contain the added element
        assertFalse(set2.contains(2));                     // Assert that set2 does not contain the added element   
    }
 
    // ===== isSubsetOf() =====
 
    /**
     * Verify a proper subset is recognized.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfProperSubset() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);
        set2.add(2);
        set2.add(3);

        boolean isSubset = set1.isSubsetOf(set2);           // Check if set1 is a subset of set2

        assertTrue(isSubset);                               // Assert that the result is true
    }
 
    /**
     * Verify a set with an element missing from the other set is not a subset.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfNotSubset() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);
        set2.add(3);

        boolean isSubset = set1.isSubsetOf(set2);       // Check if set1 is a subset of set2
  
        assertFalse(isSubset);                          // Assert that the result is false
    }
 
    /**
     * Verify equal sets are subsets of each other.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsSubsetOfEqualSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);
        set2.add(2);

        boolean isSubset = set1.isSubsetOf(set2); 
        boolean areEqual = set1.equals(set2);              // Check if set1 is a subset of set2

        assertTrue(areEqual);                               // Assert that set1 and set2 are equal
        assertTrue(isSubset);                                   // Assert that the result is true
    }
 
    /**
     * Verify the empty set is a subset of a nonempty set, but not vice versa.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfEmptyCases() {

        IntegerSet emptySet = new IntegerSet();                     // Create an empty set

        IntegerSet nonEmptySet = new IntegerSet();                  // Create a non-empty set
        nonEmptySet.add(1); 
        nonEmptySet.add(2);  
  
        boolean isEmptySubsetOfNonEmpty = emptySet.isSubsetOf(nonEmptySet); 
        boolean isNonEmptySubsetOfEmpty = nonEmptySet.isSubsetOf(emptySet); 

        assertTrue(isEmptySubsetOfNonEmpty);                        // Assert that the empty set is a subset of the non-empty set
        assertFalse(isNonEmptySubsetOfEmpty);                       // Assert that the non-empty set is not a subset of the empty set
    }
 
    // ===== isDisjoint() =====
 
    /**
     * Verify disjoint sets return true.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointNoOverlap() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(2);

        boolean isDisjoint = set1.isDisjoint(set2);             // Check if set1 and set2 are disjoint

        assertTrue(isDisjoint);                                 // Assert that the result is true

    }
 
    /**
     * Verify overlapping sets return false.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointOverlap() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(1);

        boolean isDisjoint = set1.isDisjoint(set2);             // Check if set1 and set2 are disjoint

        assertFalse(isDisjoint);                                // Assert that the result is false
    }
 
    /**
     * Verify disjointness with an empty set and with the same nonempty object.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsDisjointEmptyAndSameOperand() {

        IntegerSet set1 = new IntegerSet(); 
        set1.add(1);

        IntegerSet emptySet = new IntegerSet();                         

        boolean isDisjointWithEmpty = set1.isDisjoint(emptySet);        // Check if set1 and emptySet are disjoint
        boolean isDisjointWithSelf = set1.isDisjoint(set1);             // Check if set1 is disjoint with itself

        assertTrue(isDisjointWithEmpty);                               // Assert that the result is true
        assertFalse(isDisjointWithSelf);                               // Assert that the result is false
    }
 
    // ===== symmetricDiff() =====
 
    /**
     * Verify symmetric difference contains elements appearing in exactly one set.
     * Assignment 5 equivalent: 3 point(s).
     */
    @Test
    public void testSymmetricDiffPartiallyOverlappingSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        set1.add(2);    

        IntegerSet set2 = new IntegerSet();
        set2.add(2);
        set2.add(3);

        IntegerSet result = set1.symmetricDiff(set2);           // Perform symmetric difference operation

        assertTrue(result.contains(1));                   // Assert that the result contains 1
        assertTrue(result.contains(3));                   // Assert that the result contains 3
        assertFalse(result.contains(2));                  // Assert that the result does not contain 2
        assertEquals(2, result.length());                       // Assert that the length of the result is 2
    }
 
    /**
     * Verify symmetric difference of identical sets is empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIdenticalSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        IntegerSet set2 = new IntegerSet();
        set2.add(1);

        IntegerSet result = set1.symmetricDiff(set2);           // Perform symmetric difference operation

        assertTrue(result.isEmpty());                           // Assert that the result is empty
    }
 
    /**
     * Verify behavior with an empty set and with disjoint sets.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffEmptyAndDisjointSets() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);

        IntegerSet set2 = new IntegerSet();
        set2.add(2);    
    
        IntegerSet result1 = set1.symmetricDiff(new IntegerSet());  // Symmetric difference with an empty set
        IntegerSet result2 = set1.symmetricDiff(set2);              // Symmetric difference with a disjoint set

        assertTrue(result1.contains(1));                     // Assert that the result contains the original element
        assertEquals(1, result1.length());                          // Assert that the length of the result is 1

        assertTrue(result2.contains(1));                     // Assert that the result contains the original element
        assertTrue(result2.contains(2));                     // Assert that the result contains the other element
        assertEquals(2, result2.length());                          // Assert that the length of the result is 2
    }
 
    /**
     * Modify the result and verify both input sets remain unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSymmetricDiffIndependentResult() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);    
        IntegerSet set2 = new IntegerSet();
        set2.add(2);

        IntegerSet result = set1.symmetricDiff(set2);                 // Perform symmetric difference operation
        result.add(3);                                          // Modify the result set

        assertTrue(set1.contains(1));                          // Assert that set1 is still unchanged
        assertTrue(set2.contains(2));                          // Assert that set2 is still unchanged
        assertFalse(set1.contains(3));                         // Assert that set1 does not contain the added element
        assertFalse(set2.contains(3));                         // Assert that set2 does not contain the added element
    }
 
    // ===== isEmpty() =====
 
    /**
     * Verify a newly constructed set is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyNewSet() {

        IntegerSet set = new IntegerSet();

        boolean isEmptySet = set.isEmpty();

        assertTrue(isEmptySet);             // Assert that the newly constructed set is empty
    }
 
    /**
     * Verify a set with an element is not empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyPopulatedSet() {

        IntegerSet set = new IntegerSet();
        set.add(1);

        boolean isEmptySet = set.isEmpty(); 

        assertFalse(isEmptySet);            // Assert that the set with an element is not empty
    }
 
    /**
     * Clear a populated set and verify it is empty.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testIsEmptyAfterClear() {
    
        IntegerSet set = new IntegerSet();
        set.add(1);
        set.add(3);
     
        set.clear();                    // Clear the set to remove all elements

        assertTrue(set.isEmpty());      // Assert that the cleared set is empty
    }
 
    // ===== toString() =====
 
    /**
     * Verify elements appear in ascending numeric order regardless of insertion order.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringAscendingOrder() {

        IntegerSet set = new IntegerSet();
        set.add(3);
        set.add(1);
        set.add(2);

        String result = set.toString();             // Call the toString() method to get the string representation of the set

        assertEquals("[1, 2, 3]", result);          // Assert that the string representation of the set is in ascending order
    }
 
    /**
     * Verify an empty set formats as [].
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testToStringEmptyFormatting() {

        IntegerSet set = new IntegerSet(); 

        String result = set.toString();             // Call the toString() method to get the string representation of the empty set

        assertEquals("[]", result);                 // Assert that the string representation of the empty set is "[]"
    }
 
    /**
     * Verify comma-space formatting, brackets, and duplicate suppression.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
        // TODO: Arrange - create the required IntegerSet objects.
        IntegerSet set = new IntegerSet();
        set.add(0); 
        // TODO: Act - invoke the operation being tested.
        boolean containsZero = set.contains(0); // Check if the set contains 0
        String result = set.toString(); // Get the string representation of the set
        // TODO: Assert - verify the expected behavior with JUnit assertions.
        
        
    }
 
}
