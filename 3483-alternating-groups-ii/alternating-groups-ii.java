public class Solution {
    public int numberOfAlternatingGroups(int[] colors, int k) {
        int n = colors.length;
        int[] prefix = new int[n + k - 1];

        for (int j = 0; j < n + k - 2; j++) {
            int bad = colors[j % n] == colors[(j + 1) % n] ? 1 : 0;
            prefix[j + 1] = prefix[j] + bad;
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            if (prefix[i + k - 1] - prefix[i] == 0) {
                res++;
            }
        }

        return res;
    }
}