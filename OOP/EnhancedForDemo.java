// File: EnhancedForDemo.java
public class EnhancedForDemo {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        for (int n : nums) System.out.print(n + " ");
        System.out.println();

        String[] names = {"Rahim", "Karim", "Salma"};
        for (String s : names) System.out.println("Hello, " + s);

        java.util.List<String> list = java.util.Arrays.asList("A", "B", "C");
        for (String s : list) System.out.print(s + " ");
    }
}