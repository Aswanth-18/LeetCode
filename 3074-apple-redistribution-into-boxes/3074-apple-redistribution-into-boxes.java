class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int sum = 0;

        for(var i : apple){
            sum += i;
        }

        int cnt = 0;
        int cap = capacity.length;
        Arrays.sort(capacity);

        while(cap!=0){
            sum = sum - capacity[cap - 1];
            cnt++;

            if(sum<=0){
                return cnt;
            }
            cap--;
        }
        return cnt;
    }
}