class subarray3 {
    public static void main(String[] args) {
        int[] a = {2, 4, 3, 6, 8};
        int count = 0, len = 0;

        for (int x : a) {
            if (x % 2 == 0)
                len++;
            else
                len = 0;

            count += len;
        }

        System.out.println(count);
    }
}