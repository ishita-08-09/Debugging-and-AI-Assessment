// Name: Ishita Srivastava
// HCL Application ID: HCLTFP2158969
package debugging;

public class Exercise5AIDebugging {
    public static void main(String[] args) {
        int[] marks = {80, 75, 90};
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        System.out.println("Total = " + total);
    }
}