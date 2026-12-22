
class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int total = 0;

        int m = 0, p = 0, g = 0;

        for (int i = 0; i < garbage.length; i++) {

            // Har house mein jitne garbage items hain,
            // utna collection time lagega
            total += garbage[i].length();

            // Har garbage type ka last house index store karo
            for (char ch : garbage[i].toCharArray()) {
                if (ch == 'M') m = i;
                else if (ch == 'P') p = i;
                else if (ch == 'G') g = i;
            }
        }

        // Har truck ka travel time calculate karo
        for (int i = 0; i < travel.length; i++) {

            // Metal truck sirf last M wale house tak jayega
            if (i < m) total += travel[i];

            // Paper truck sirf last P wale house tak jayega
            if (i < p) total += travel[i];

            // Glass truck sirf last G wale house tak jayega
            if (i < g) total += travel[i];
        }

        // Collection time + teeno trucks ka travel time
        return total;
    }
}
