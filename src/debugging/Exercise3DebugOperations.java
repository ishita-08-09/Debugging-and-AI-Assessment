// Name: Ishita Srivastava
// HCL Application ID: HCLTFP2158969
package debugging;

public class Exercise3DebugOperations {
    public static void main(String[] args) {
        int result = add(5, 10);
        int squared = square(result);
        display(squared);
        System.out.println("Done");
    }

    static int add(int a, int b) {
        int sum = a + b;
        return sum;
    }

    static int square(int n) {
        return n * n;
    }

    static void display(int value) {
        System.out.println("Result = " + value);
    }
}