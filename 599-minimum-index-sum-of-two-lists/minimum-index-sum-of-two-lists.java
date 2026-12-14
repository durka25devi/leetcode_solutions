
import java.util.*;

class Solution {
    public String[] findRestaurant(String[] l1, String[] l2) {

        HashMap<String, Integer> map = new HashMap<>();
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < l1.length; i++) {
            map.put(l1[i], i);
        }

        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < l2.length; i++) {

            if (map.containsKey(l2[i])) {

                int sum = map.get(l2[i]) + i;

                if (sum < min) {
                    min = sum;
                    result.clear();
                    result.add(l2[i]);
                }
                else if (sum == min) {
                    result.add(l2[i]);
                }
            }
        }

        return result.toArray(new String[0]);
    }
}
