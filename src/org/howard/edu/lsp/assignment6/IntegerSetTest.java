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

        IntegerSet set = new IntegerSet();  
        set.add(1);
        set.add(2);
        set.add(3);

        set.clear();                        

        assertTrue(set.isEmpty());          
        assertEquals(0, set.length());      
    }
 
    /**
     * Clear an already empty set; verify it remains empty.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testClearClearsEmptySet() {
    
        IntegerSet set = new IntegerSet();      
 
        set.clear();                            

        assertTrue(set.isEmpty());              
        assertEquals(0, set.length());          
    }
 
    // ===== length() =====
 
    /**
     * Add repeated and unique integers; assert the number of distinct elements.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthCountsUniqueElements() {

        IntegerSet set = new IntegerSet(); 
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);
        set.add(3);
        set.add(3);

        int length = set.length();          
        assertEquals(3, length);           
    }
 
    /**
     * Verify a new empty set has length zero.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLengthEmptySetLength() {
    
        IntegerSet set = new IntegerSet(); 
        
        int length = set.length();          
        assertEquals(0, length);            
    }
 
    // ===== equals() =====
 
    /**
     * Construct sets with identical elements in different insertion orders; assert equality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsIgnoresInsertionOrder() {

        IntegerSet set1 = new IntegerSet();    
        set1.add(1);
        set1.add(2); 

        IntegerSet set2 = new IntegerSet();     
        set2.add(2);
        set2.add(1);

        boolean areEqual = set1.equals(set2);   
        assertTrue(areEqual);

        assertEquals(2, set1.length());
        assertEquals(2, set2.length());  
    }                
 
    /**
     * Construct sets of equal length with different elements; assert inequality.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsDetectsDifferentContents() {

        IntegerSet set1 = new IntegerSet();         
        set1.add(1);
        set1.add(2);
        set1.add(3);

        IntegerSet set2 = new IntegerSet();         
        set2.add(5);
        set2.add(9);
        set2.add(4);

        boolean areEqual = set1.equals(set2); 
        assertFalse(areEqual);

        assertEquals(3, set1.length());
        assertEquals(3, set2.length());
    }
 
    /**
     * Verify two separately constructed empty sets compare equal.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsEmptySetsEqual() {

        IntegerSet set1 = new IntegerSet();                         
        IntegerSet set2 = new IntegerSet();                        

        boolean areEqual = set1.equals(set2);                       
        assertTrue(areEqual);                                       
    }
 
    /**
     * Verify a set equals itself and differs from a set of another size.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testEqualsSameObjectAndDifferentSizes() {

        IntegerSet set1 = new IntegerSet();                         
        set1.add(1);
        set1.add(2);
        set1.add(3);

        IntegerSet set2 = new IntegerSet();                         
        set2.add(1);
        set2.add(2);

        boolean areEqualSelf = set1.equals(set1);                   
        boolean areEqual = set1.equals(set2);                       

        assertTrue(areEqualSelf);                                  
        assertFalse(areEqual);                                      
    }
 
    // ===== contains() =====
 
    /**
     * Verify contains() is true for a present element and false for an absent one.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsPresentAndAbsent() {

        IntegerSet set = new IntegerSet();                             
        set.add(1);
        set.add(2);
        set.add(3);

        boolean containsPresent = set.contains(2);              
        boolean containsAbsent = set.contains(4);               

        assertTrue(containsPresent);                                   
        assertFalse(containsAbsent);                                   
    }
 
    /**
     * Verify an empty set does not contain an arbitrary integer.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testContainsEmptySetContainsNothing() {

        IntegerSet set = new IntegerSet();                               
  
        boolean contains = set.contains(5);                       
        assertFalse(contains);                                          
    }
 
    // ===== largest() =====
 
    /**
     * Verify largest() returns the maximum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestNegativeAndPositiveValues() {

        IntegerSet set = new IntegerSet();         
        set.add(-10);
        set.add(0);
        set.add(15);

        int largest = set.largest();                
        assertEquals(15, largest);                  
    }   
 
    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testLargestEmptySetThrowsException() {
   
        IntegerSet set = new IntegerSet();          

        assertThrows(IllegalStateException.class, () -> {
            set.largest();                
        });
    }
 
    // ===== smallest() =====
 
    /**
     * Verify smallest() returns the minimum across negative, zero, and positive values.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestNegativeAndPositiveValues() {

        IntegerSet set = new IntegerSet();            
        set.add(-10);
        set.add(0);
        set.add(15);

        int smallest = set.smallest();                
        assertEquals(-10, smallest);                  
    }
 
    /**
     * Use assertThrows() to verify IllegalStateException for an empty set.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testSmallestEmptySetThrowsException() {

        IntegerSet set = new IntegerSet();          

        assertThrows(IllegalStateException.class, () -> {
            set.smallest();                         
        });

    }
 
    // ===== add() =====
 
    /**
     * Add the same integer repeatedly; verify only one copy exists.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddIgnoresDuplicates() {

        IntegerSet set = new IntegerSet();          
        set.add(5);
        set.add(5);
        set.add(5);
        set.add(5);

        int length = set.length();                  
        assertEquals(1, length);                    
    }
 
    /**
     * Add Integer.MIN_VALUE, Integer.MAX_VALUE, and zero; verify all are represented.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testAddHandlesIntegerBoundaries() {

        IntegerSet set = new IntegerSet();          

        set.add(Integer.MIN_VALUE);                
        set.add(Integer.MAX_VALUE);                 
        set.add(0);                           
  
        assertEquals(3, set.length());
        assertTrue(set.contains(Integer.MIN_VALUE));
        assertTrue(set.contains(Integer.MAX_VALUE));
        assertTrue(set.contains(0));             
    }
 
    // ===== remove() =====
 
    /**
     * Remove a present element; verify it is absent and others remain.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveRemovesExistingElement() {
  
        IntegerSet set = new IntegerSet();               
        set.add(5);
        set.add(10);
        set.add(15);    

        set.remove(10);                             

        assertFalse(set.contains(10));             
        assertTrue(set.contains(5));               
        assertTrue(set.contains(15));              
        assertEquals(2, set.length());
    }
 
    /**
     * Remove an absent element; verify the set is unchanged.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testRemoveIgnoresAbsentElement() {

        IntegerSet set = new IntegerSet();          
        set.add(5);
        set.add(10);
        set.add(15);

        set.remove(20);                             

        assertTrue(set.contains(5));               
        assertTrue(set.contains(10));              
        assertTrue(set.contains(15)); 
        assertEquals(3, set.length());             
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

        IntegerSet result = set1.union(set2);             
        assertTrue(result.contains(5));            
        assertTrue(result.contains(10));
        assertTrue(result.contains(15));
        assertTrue(result.contains(20));
        assertEquals(4, result.length());          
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

        IntegerSet result1 = set1.union(set2);       
        IntegerSet result2 = set1.union(set1);       

        assertTrue(result1.contains(1));      
        assertEquals(1, result1.length());          

        assertTrue(result2.contains(1));      
        assertEquals(1, result2.length());

        assertNotSame(set1, result1);
        assertNotSame(set1, result2);
        assertNotSame(set2, result1);
        assertNotSame(set2, result2);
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

        IntegerSet result = set1.union(set2); 
        result.add(3); 

        assertTrue(set1.contains(1)); 
        assertTrue(set2.contains(2)); 
        assertFalse(set1.contains(3)); 
        assertFalse(set2.contains(3));
        
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());
        assertEquals(3, result.length()); 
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

        IntegerSet result = set1.intersect(set2);          

        assertTrue(result.contains(2));              
        assertFalse(result.contains(1));             
        assertFalse(result.contains(3));

        assertEquals(1, result.length());
        assertEquals(2, set1.length());
        assertEquals(2, set2.length());                   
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
  
        IntegerSet disjointResult = set1.intersect(set2);       
        IntegerSet selfResult = set1.intersect(set1);           

        assertTrue(disjointResult.isEmpty());                   
        assertEquals(1, selfResult.length());                   
        assertTrue(selfResult.contains(1));  
        
        assertNotSame(set1, disjointResult);
        assertNotSame(set1, selfResult);
        assertNotSame(set2, disjointResult);
        assertNotSame(set2, selfResult);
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

        IntegerSet result = set1.intersect(set2);                     
        result.add(2);                                          

        assertTrue(set1.contains(1));                          
        assertTrue(set2.contains(1));                          
        assertFalse(set1.contains(2));                         
        assertFalse(set2.contains(2));                         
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

        assertTrue(resultAminusB.contains(1)); 
        assertFalse(resultAminusB.contains(2)); 
        assertTrue(resultBminusA.isEmpty()); 

        assertEquals(1, resultAminusB.length());
        assertEquals(2, setA.length());
    }
 
    /**
     * Verify difference with an empty set and difference with itself.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testDiffEmptyAndSameOperand() {

        IntegerSet set1 = new IntegerSet();
        set1.add(1);
        IntegerSet set2 = new IntegerSet();                     

        IntegerSet result1 = set1.diff(set2);                   
        IntegerSet result2 = set1.diff(set1);                   

        assertTrue(result1.contains(1));                 
        assertEquals(1, result1.length());                      
        assertTrue(result2.isEmpty());  
        
        assertNotSame(set1, result1);
        assertNotSame(set1, result2);
        assertNotSame(set2, result1);
        assertNotSame(set2, result2);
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
        result.add(3);                           

        assertTrue(set1.contains(1));           
        assertTrue(set1.contains(2));           
        assertTrue(set2.contains(2));           
        assertFalse(set1.contains(3));          
        assertFalse(set2.contains(3));          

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

        IntegerSet result = setA.complement(setB);           

        assertTrue(result.contains(2));               
        assertTrue(result.contains(3)); 

        assertFalse(result.contains(1));
        assertFalse(setA.contains(2));
        assertFalse(setA.contains(2));

        assertEquals(2, result.length());

    }
 
    /**
     * Verify complement with an empty receiver and with an empty argument.
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testComplementEmptyOperands() {

        IntegerSet set1 = new IntegerSet();                 
        IntegerSet set2 = new IntegerSet();                 
  
        IntegerSet result1 = set1.complement(set2);         
        IntegerSet result2 = set2.complement(set1);        

        assertTrue(result1.isEmpty());                      
        assertTrue(result2.isEmpty());                      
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
        result.add(2);                                      

        assertTrue(set1.contains(1));                      
        assertTrue(set2.contains(1));                      
        assertFalse(set1.contains(2));                    
        assertFalse(set2.contains(2));                     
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

        boolean isSubset = set1.isSubsetOf(set2);           

        assertTrue(isSubset);                               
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

        boolean isSubset = set1.isSubsetOf(set2);       
  
        assertFalse(isSubset);                          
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
        boolean areEqual = set1.equals(set2);              

        assertTrue(areEqual);                               
        assertTrue(isSubset);
        
    }
 
    /**
     * Verify the empty set is a subset of a nonempty set, but not vice versa.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testIsSubsetOfEmptyCases() {

        IntegerSet emptySet = new IntegerSet();                     

        IntegerSet nonEmptySet = new IntegerSet();                  
        nonEmptySet.add(1); 
        nonEmptySet.add(2);  
  
        boolean isEmptySubsetOfNonEmpty = emptySet.isSubsetOf(nonEmptySet); 
        boolean isNonEmptySubsetOfEmpty = nonEmptySet.isSubsetOf(emptySet); 

        assertTrue(isEmptySubsetOfNonEmpty);                        
        assertFalse(isNonEmptySubsetOfEmpty);                      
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

        boolean isDisjoint = set1.isDisjoint(set2);             

        assertTrue(isDisjoint);                                
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());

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

        boolean isDisjoint = set1.isDisjoint(set2);             

        assertFalse(isDisjoint);                                
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());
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

        boolean isDisjointWithEmpty = set1.isDisjoint(emptySet);        
        boolean isDisjointWithSelf = set1.isDisjoint(set1);             

        assertTrue(isDisjointWithEmpty);                               
        assertFalse(isDisjointWithSelf); 
        
        assertNotSame(set1, isDisjointWithEmpty);
        assertNotSame(set1, isDisjointWithSelf);
        assertNotSame(emptySet, isDisjointWithEmpty);
        assertNotSame(emptySet, isDisjointWithSelf);

        assertEquals(1, set1.length());
        assertEquals(0, emptySet.length());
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

        IntegerSet result = set1.symmetricDiff(set2);          

        assertTrue(result.contains(1));                   
        assertTrue(result.contains(3));                   
        assertFalse(result.contains(2));                  
        assertEquals(2, result.length());   
        
        assertEquals(2, set1.length());
        assertEquals(2, set2.length());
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

        IntegerSet result = set1.symmetricDiff(set2);           

        assertTrue(result.isEmpty()); 
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());                          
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
    
        IntegerSet result1 = set1.symmetricDiff(new IntegerSet());  
        IntegerSet result2 = set1.symmetricDiff(set2);             

        assertTrue(result1.contains(1));                     
        assertEquals(1, result1.length());                          

        assertTrue(result2.contains(1));                    
        assertTrue(result2.contains(2));                     
        assertEquals(2, result2.length()); 
        
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());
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

        IntegerSet result = set1.symmetricDiff(set2);                 
        result.add(3);                                          

        assertTrue(set1.contains(1));                         
        assertTrue(set2.contains(2));                         
        assertFalse(set1.contains(3));                      
        assertFalse(set2.contains(3));
        
        assertEquals(1, set1.length());
        assertEquals(1, set2.length());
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

        assertTrue(isEmptySet); 
        assertEquals(0, set.length());
         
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

        assertFalse(isEmptySet);          
        assertEquals(1, set.length());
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
     
        set.clear();                    

        assertTrue(set.isEmpty());
        assertEquals(2, set.length());
     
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

        String result = set.toString();            

        assertEquals("[1, 2, 3]", result); 
        assertEquals(3, set.length());
      
    }
 
    /**
     * Verify an empty set formats as [].
     * Assignment 5 equivalent: 1 point(s).
     */
    @Test
    public void testToStringEmptyFormatting() {

        IntegerSet set = new IntegerSet(); 

        String result = set.toString();             

        assertEquals("[]", result);
        assertEquals(0, set.length());
              
    }
 
    /**
     * Verify comma-space formatting, brackets, and duplicate suppression.
     * Assignment 5 equivalent: 2 point(s).
     */
    @Test
    public void testToStringExactSpacingAndDuplicates() {
       IntegerSet set = new IntegerSet();
        set.add(3);
        set.add(1);
        set.add(3);   
        set.add(2);
        set.add(1);   

        assertEquals("[1, 2, 3]", set.toString());  
        assertEquals(3, set.length()); 

        assertEquals(2, set.length());

    }
 
}
