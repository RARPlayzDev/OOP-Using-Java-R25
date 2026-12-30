public class p2 {

    public static void main(String[] args) {


        try {
            int a = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }


        try {
            int arr[] = {10, 20, 30};
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        }


        try {
            int n = Integer.parseInt("ABC");
        }
        catch (NumberFormatException e) {
            System.out.println("Number Format Exception");
        }


        try {
            String s = null;
            System.out.println(s.length());
        }
        catch (NullPointerException e) {
            System.out.println("Null Pointer Exception");
        }


        try {
            String str = "Java";
            System.out.println(str.charAt(10));
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println("String Index Exception");
        }
    }
}