class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        
        Map<Integer, Boolean>[][] dp = new Map[s1.length() + 1][s2.length() + 1];

        for (int x = 0; x <= s1.length(); x++)
            for (int y = 0; y <= s2.length(); y++)
                dp[x][y] = new HashMap<>();

        return solve(s1, s2, 0, 0, 0, dp);
    }

    private boolean solve(String s1, String s2, int x, int y, int diff,
                          Map<Integer, Boolean>[][] dp) {
        if (dp[x][y].containsKey(diff))
            return dp[x][y].get(diff);

        if (x == s1.length() && y == s2.length())
            return diff == 0;

        if (x < s1.length() && Character.isDigit(s1.charAt(x))) {
            int next = findNext(s1, x);

            for (int val : extractNumbers(s1.substring(x, next)))
                if (solve(s1, s2, next, y, diff + val, dp))
                    return true;

        } else if (y < s2.length() && Character.isDigit(s2.charAt(y))) {
            int next = findNext(s2, y);

            for (int val : extractNumbers(s2.substring(y, next)))
                if (solve(s1, s2, x, next, diff - val, dp))
                    return true;

        } else if (diff > 0) {
            if (y < s2.length())
                return solve(s1, s2, x, y + 1, diff - 1, dp);

        } else if (diff < 0) {
            if (x < s1.length())
                return solve(s1, s2, x + 1, y, diff + 1, dp);

        } else {
            if (x < s1.length() && y < s2.length() && s1.charAt(x) == s2.charAt(y))
                return solve(s1, s2, x + 1, y + 1, 0, dp);
        }

        dp[x][y].put(diff, false);
        return false;
    }

    private int findNext(String str, int pos) {
        int idx = pos;

        while (idx < str.length() && Character.isDigit(str.charAt(idx)))
            idx++;

        return idx;
    }

    private List<Integer> extractNumbers(String str) {
        List<Integer> values = new ArrayList<>();
        values.add(Integer.parseInt(str));

        if (str.length() == 2) {
            values.add(Integer.parseInt(str.substring(0, 1)) +
                       Integer.parseInt(str.substring(1, 2)));

        } else if (str.length() == 3) {
            values.add(Integer.parseInt(str.substring(0, 1)) +
                       Integer.parseInt(str.substring(1, 3)));

            values.add(Integer.parseInt(str.substring(0, 2)) +
                       Integer.parseInt(str.substring(2, 3)));

            values.add(Integer.parseInt(str.substring(0, 1)) +
                       Integer.parseInt(str.substring(1, 2)) +
                       Integer.parseInt(str.substring(2, 3)));
        }

        return values;
    }
}