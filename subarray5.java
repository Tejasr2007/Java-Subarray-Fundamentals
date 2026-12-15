class subarray5 {
    public static void main(String[] args) {
        int[] a = {1, 2, 4, 5, 6, 7, 8};
        int len = 1, max = 1;

        for (int i = 1; i < a.length; i++) {
            if (a[i] % 2 != a[i-1] % 2)
                len++;
            else
                len = 1;

            max = Math.max(max, len);
        }

        System.out.println(max);
    }
}