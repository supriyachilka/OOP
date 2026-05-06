public class ArrayOps {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};
        int max = arr[0], min = arr[0], sum = 0;
        System.out.print("Elements: ");
        for (int x : arr) {
            System.out.print(x + " ");
            if (x > max) max = x;
            if (x < min) min = x;
            sum += x;
        }
        System.out.println("\nMax: " + max);
        System.out.println("Min: " + min);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / arr.length);
    }
}