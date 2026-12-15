class Solution {
    public String countAndSay(int n) {
        String result = "1";

        for (int i = 1; i < n; i++) {
            StringBuilder nextTerm = new StringBuilder();
            int cnt = 1;

            for (int j = 1; j < result.length(); j++) {
                if (result.charAt(j) == result.charAt(j - 1))
                    cnt++;
                else {
                    nextTerm.append(cnt).append(result.charAt(j - 1));
                    cnt = 1;
                }
            }

            nextTerm.append(cnt).append(result.charAt(result.length() - 1));
            result = nextTerm.toString();
        }
        return result;
    }
}