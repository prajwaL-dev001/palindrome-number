public class main {
    public static void main(String[] args) {

        int[] arr = {10, 45, 32, 67, 89, 89};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }

        System.out.println("Second Largest = " + second);
    }
}