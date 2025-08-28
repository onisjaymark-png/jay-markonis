/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gillo;

/**
 *
 * @author BED
 */
public class Gillo {

    /**
     * @param args the command line arguments
     */

    // Static variables to make them class-level (accessible without an object)
    private static int[] array;
    private static int size;
    private static final int INITIAL_CAPACITY = 10;

    // Static constructor (not really necessary in this case)
    public static void initialize() {
        array = new int[INITIAL_CAPACITY];
        size = 0;
    }

    // Static methods
    public static void add(int value) {
        if (size == array.length) {
            int[] newArray = new int[array.length * 2];
            System.arraycopy(array, 0, newArray, 0, array.length);
            array = newArray;
        }
        array[size] = value;
        size++;
    }

    public static int poll() {
        if (size == 0) return -1;
        int firstElement = array[0];
        for (int i = 1; i < size; i++) {
            array[i - 1] = array[i];
        }
        size--;
        return firstElement;
    }

    public static int peek() {
        if (size == 0) return -1;
        return array[0];
    }

    public static int pop() {
        if (size == 0) return -1;
        int lastElement = array[size - 1];
        size--;
        return lastElement;
    }

    public static void main(String[] args) {
        initialize();  // Initialize the array and size
        add(10);
        add(20);
        add(30);
        add(40);
        add(50);
        
        System.out.println("Peek: " + peek());
        System.out.println("Poll: " + poll());
        System.out.println("Poll: " + poll());
        System.out.println("Peek: " + peek());
        System.out.println("Pop: " + pop());
        System.out.println("Pop: " + pop());
        System.out.println("Poll: " + poll());
        System.out.println("Poll: " + poll());  // Should return -1
    }
}
