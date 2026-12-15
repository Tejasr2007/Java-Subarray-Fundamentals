import java.util.*;

class subarray6{
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 1, 4, 2};
        Set<Integer> set = new HashSet<>();

        for (int x : a)
            set.add(x);

        int need = set.size(), start = 0, min = a.length;
        Map<Integer, Integer> map = new HashMap<>();

        for (int end = 0; end < a.length; end++) {
            map.put(a[end], map.getOrDefault(a[end], 0) + 1);

            while (map.size() == need) {
                min = Math.min(min, end-start+1);
                map.put(a[start], map.get(a[start])-1);

                if (map.get(a[start]) == 0)
                    map.remove(a[start]);

                start++;
            }
        }

        System.out.println(min);
    }
}