public class p5 {

    public static void main(String[] args) {

        try {
            System.out.println("Outer try block");

            try {
                int a = 10 / 0;
            }
            catch (ArithmeticException e) {
                System.out.println("Arithmetic Exception caught");
            }

            int arr[] = {10, 20, 30};
            System.out.println(arr[5]);

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception caught");
        }
        catch (Exception e) {
            System.out.println("General Exception caught");
        }

        System.out.println("Program completed");
    }
}