class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();

        int max = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {

            int curr_ht = (i == n) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] >= curr_ht) {

                int ht = heights[st.pop()];
                int wd;

                if (st.isEmpty())
                    wd = i;
                else
                    wd = i - st.peek() - 1;

                max = Math.max(max, ht * wd);
            }

            st.push(i);
        }

        return max;
    }
}