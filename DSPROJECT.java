
import java.util.Scanner;

public class DSPROJECT {
    
    // Array to store student roll numbers
    private int[] rollNumbers;
    private int size;
    
    // Constructor to initialize the array
    public DSPROJECT(int capacity) {
        rollNumbers = new int[capacity];
        size = 0;
    }
    
    // Method to add a roll number
    public void addRollNumber(int rollNumber) {
        if (size < rollNumbers.length) {
            rollNumbers[size] = rollNumber;
            size++;
        } else {
            System.out.println("Array is full!");
        }
    }
    
    // Selection Sort Implementation
    public void selectionSort() {
        for (int i = 0; i < size - 1; i++) {
            // Find the minimum element in remaining unsorted array
            int minIndex = i;
            for (int j = i + 1; j < size; j++) {
                if (rollNumbers[j] < rollNumbers[minIndex]) {
                    minIndex = j;
                }
            }
            
            // Swap the found minimum element with the first element
            if (minIndex != i) {
                int temp = rollNumbers[i];
                rollNumbers[i] = rollNumbers[minIndex];
                rollNumbers[minIndex] = temp;
            }
        }
    }
    
    // Method to display roll numbers
    public void displayRollNumbers() {
        System.out.println("\nRoll Numbers:");
        for (int i = 0; i < size; i++) {
            System.out.print(rollNumbers[i] + " ");
        }
        System.out.println();
    }
    
    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of students: ");
        int n = scanner.nextInt();
        
        DSPROJECT system = new DSPROJECT(n);
        
        System.out.println("Enter roll numbers:");
        for (int i = 0; i < n; i++) {
            System.out.print("Roll number " + (i + 1) + ": ");
            int rollNumber = scanner.nextInt();
            system.addRollNumber(rollNumber);
        }
        
        System.out.println("\n--- Before Sorting ---");
        system.displayRollNumbers();
        
        system.selectionSort();
        
        System.out.println("\n--- After Sorting (Ascending Order) ---");
        system.displayRollNumbers();
        
        scanner.close();
    }
}
