
class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int total = 0;

        int m = 0, p = 0, g = 0;

        for (int i = 0; i < garbage.length; i++) {
            String s = garbage[i];

            total += s.length();

            for (char ch : s.toCharArray()) {
                if (ch == 'M') m = i;
                else if (ch == 'P') p = i;
                else if (ch == 'G') g = i;
            }
        }

        for (int i = 0; i < travel.length; i++) {
            if (i < m) total += travel[i];
            if (i < p) total += travel[i];
            if (i < g) total += travel[i];
        }

        return total;
    }
}
