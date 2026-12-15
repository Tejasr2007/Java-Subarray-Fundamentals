import java.util.*;

class subarray7 {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 4, 3, 5};
        int max = 0, start = 0, end = 0;

        for (int i = 0; i < a.length; i++) {
            Set<Integer> set = new HashSet<>();

            for (int j = i; j < a.length; j++) {
                set.add(a[j]);

                if (set.size() > max) {
                    max = set.size();
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Distinct Count: " + max);
        for (int i = start; i <= end; i++)
            System.out.print(a[i] + " ");
    }
}