class subarray1 {
    public static void main(String[] args) {
        int[] a = {1, 12, -5, -6, 50, 3};
        int k = 4, sum = 0, max = Integer.MIN_VALUE;

        for (int i = 0; i < k; i++)
            sum += a[i];

        max = sum;
        int start = 0;

        for (int i = k; i < a.length; i++) {
            sum += a[i] - a[i-k];
            if (sum > max) {
                max = sum;
                start = i-k+1;
            }
        }

        System.out.println("Maximum Average: " + (double)max/k);
        for (int i = start; i < start+k; i++)
            System.out.print(a[i] + " ");
    }
}