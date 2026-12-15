class subarray8{
    public static void main(String[] args) {
        int[] a = {1, 2, 1, 3, 2};

        for (int i = 0; i < a.length; i++) {
            for (int j = i; j < a.length; j++) {
                if (a[i] == a[j]) {
                    for (int k = i; k <= j; k++)
                        System.out.print(a[k] + " ");

                    System.out.println();
                }
            }
        }
    }
}