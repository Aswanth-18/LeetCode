class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int[] a = new int[nums.length];
        int[] b = new int[nums.length];

        Arrays.fill(a, -1);
        Arrays.fill(b, -1);

        Stack<Integer> first = new Stack<>();
        Stack<Integer> second = new Stack<>();

        for (int i = 0; i < nums.length; i++) {
            while (!second.isEmpty() && nums[second.peek()] < nums[i])
                a[second.pop()] = nums[i];

            Stack<Integer> temp = new Stack<>();

            while (!first.empty() && nums[first.peek()] < nums[i]) {
                b[first.peek()] = nums[i];
                temp.push(first.pop());
            }

            while (!temp.empty())
                second.push(temp.pop());

            first.push(i);
        }
        System.out.print(Arrays.toString(b));
        return a;
    }
}