//CSDS233 Data Structures Assignment 1
//@author Zeynep Bastas
//2 October 2022 (I had a one week extension. Thank you for understanding and giving me the extra week :))) I appreciate it! )


import java.util.*;
import java.util.Random;

public class Fibonacci {
  
  // A variable that is accessible by the methods and also updated (You will see what I mean)
  private static int[] fibonacci = {0,1,1,2};
  
  public static int fibonacciRecursion(int n) {
    if (n <= 1) {
      return n;
    }
    else {
      return fibonacciRecursion(n-1)+fibonacciRecursion(n-2);
    }
  }
  // Exponential Time Complexity & Big O Notation ---> O(2^n) for the Recursive method
    
  
   public static int fibonacciIteration(int n) {
     if (n <= 1) {
     return n;
    }
     int oneBefore = 1;
     int twoBefore = 0;
     int current = 1;
     for(int i=1; i<n ; i++) {
       current = oneBefore+twoBefore;
       twoBefore = oneBefore;
       oneBefore = current;
     }
     return current;
   }
  // Linear Time Complexity & Big-O Notation O(n) for the Iterative Method
  // Iterative approach is more efficient. Therefore, I will call it in the main method.
   
   public static void main(String[] args) {
     Fibonacci f = new Fibonacci();
     
     System.out.println("Testing the method that prints out the nth Fibonacci number: \n fibonacciIteration(0): " + fibonacciIteration(0));
     System.out.println(" fibonacciIteration(1): " + fibonacciIteration(1));
     System.out.println(" fibonacciIteration(2): " + fibonacciIteration(2));
     System.out.println(" fibonacciIteration(3): " + fibonacciIteration(3));
     System.out.println(" fibonacciIteration(4): " + fibonacciIteration(4));
     System.out.println(" fibonacciIteration(5): " + fibonacciIteration(5));
     System.out.println(" fibonacciIteration(6): " + fibonacciIteration(6));
     System.out.println(" fibonacciIteration(7): " + fibonacciIteration(7));
     System.out.println(" fibonacciIteration(8): " + fibonacciIteration(8));
     System.out.println(" fibonacciIteration(9): " + fibonacciIteration(9));
     System.out.println(" fibonacciIteration(10): " + fibonacciIteration(10));
     System.out.println("The Original Array I Initialized: " + Arrays.toString(fibonacci));
     System.out.println("Adding the nth Fibonacci number to the array => add(4): " + Arrays.toString(f.add(4)));
     System.out.println("Adding another one - This time it will be added to the new array => add(5): " + Arrays.toString(f.add(5)));
     System.out.println("add(6): " + Arrays.toString(f.add(6)));
     System.out.println("add(7): " + Arrays.toString(f.add(7)));
     System.out.println("add(8): " + Arrays.toString(f.add(8)));
     System.out.println("add(9): " + Arrays.toString(f.add(9)));
     System.out.println("add(10): " + Arrays.toString(f.add(10)));
     System.out.println("Trying to see how many unique numbers are there in the array=> numItems(): " + f.numItems());
     System.out.println("The answer above should be 10");
     System.out.println("Trying to see if a number exists in the array => ifContains(34): " + f.ifContains(34));
     System.out.println("ifContains() returns the index of the element if it exists in the array so the answer above should be 9.");
     System.out.println("Trying to see if another number exists in the array => ifContains(10): " + f.ifContains(10));
     System.out.println("ifContains() returns -1 if the element does not exist in the array so the answer above should be -1");
     System.out.println("Trying to remove an item from the array => remove(21): " + Arrays.toString(f.remove(21)));
     System.out.println("Trying again to see the number of unique elements in the array => numItems(): " + f.numItems());
     System.out.println("The answer above should be 9");
     System.out.println("Trying to remove an item that does not exist in the array => remove(19): " + Arrays.toString(f.remove(19)));
     System.out.println("The answer should be the same array as the previous question where 21 is removed");
     System.out.println("Trying to remove an item that exists twice => remove(1): " + Arrays.toString(f.remove(1)));
     System.out.println("It should only delete one of the 1s in the array. There still should be one 1.");
     System.out.println("numItems(): " + f.numItems());
     System.out.println("The answer above should still be 9 because this method counts duplicates as one and since we had two 1s before, they were already counted once.");
     System.out.println("grab(): " + f.grab());
     System.out.println("grab(): " + f.grab());
     System.out.println("grab(): " + f.grab());
     System.out.println("grab(): " + f.grab());
     System.out.println("The fact that these numbers are random and changes everytine the main method is run shows that the grab() method works"); 
   }
                        
   /** The way I did this assignment is that I put Fibonacci numbers to the array so the add methods input is not directly
     * added to the array but the Fibonacci number at that index is added so I get an array of all Fibonacci numbers.
     * For deletion and finding the element, the input can be anything so it does not have to be a Fibonacci number.
     */
   
   
   //A method that inserts the nth Fibonacci number to the array. 
   public static int[] add(int item) {
     int fibNumber = fibonacciIteration(item); //Finds the itemth Fibonacci number
     int n = fibonacci.length;
     int newFib[]= new int[n+1]; //Creates a new array that is one element linger than the original one
     for (int i = 0; i<n; i++){
       newFib[i] = fibonacci [i]; //copies the elements to the new array
     }
     newFib[n]=fibNumber; //adds the new element
     fibonacci= newFib; //updates the original array so when we add a new element, it is added to the new array so the number of elements does not stay constant
     return newFib;
   }
   
   // A method that counts the number of unique elements in the array
   public static int numItems(){
     int n = fibonacci.length;
     int count =0; //this variable keeps track of the number of elements that are repeated
     // a loop to find the number of elements that are repeated in the array
     for(int i =0; i<n; i++){
       for(int j =i+1; j<n; j++){
         if (fibonacci[i]==fibonacci[j]){
           count++;
         }
       }
     }
     return n-count; //The number of repeated elements is subtracted from the number of elements in the array so every element is counted only once
   }
     

   //A method to see if an item exists in the array that return the index of the element if it exists
   public static int ifContains(int item) {
     // a loop that goes through the array to find matching elements
     for (int index = 0; index < fibonacci.length; index = index + 1) {
       if (item == fibonacci[index]) {
         return index;
       }
     }
     return -1; //it returns -1 if the item does not exist in the array
   }
   
   // a method that removes an item from the list
   public static int[] remove(int item) {
     //Checks if the item exists in the array
     //If it does not, the method returns the array itself without changing anything
     if(ifContains(item) == -1){
       return fibonacci;
     }
     int n = fibonacci.length;
     int newFib[]= new int[n-1]; //a new array with one less element
     int index = ifContains(item); //The index is returned by the ifContains() method so we can just get the index of the element from there
     for (int i = 0; i<index; i++){
       newFib[i] = fibonacci [i]; // a loop that copies the elements until the one that is going to be removed to the new array
     }
     for(int k = index+1; k<n; k++){
       newFib[k-1] = fibonacci[k]; // a loop that copies the elements after the one that is removed to the new array
     }
     fibonacci = newFib; // updating the global variable
     return newFib; 
   }
   
   //a method to randomly draw a number from the list
   public static int grab(){
     int draw = new Random().nextInt(fibonacci.length); //Random was imported to the class
     return fibonacci[draw];
   }
}

/**I used the lecture slides and also lectures notes from previous semester. 
  * I also used some online resources like freecodecamp.org, stackoverflow, and geeksforgeeks 
  * for some inspiration and to learn how to import java.util or Random and how to do the main method etc
  */