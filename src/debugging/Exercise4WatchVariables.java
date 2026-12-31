// Name: Ishita Srivastava
// HCL Application ID: HCLTFP2158969
package debugging;

public class Exercise4WatchVariables {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        int z = 30;
        x = x + 5;
        y = y * 2;
        z = x + y;
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);
    }
}