class Solution {
    public long appealSum(String s) {
        int lastPos[] = new int[26];
        Arrays.fill(lastPos, -1);

        long tot_Appeal = 0;
        long curr_Appeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int charInd = s.charAt(i) - 'a';
            curr_Appeal += (i - lastPos[charInd]);
            tot_Appeal += curr_Appeal;
            lastPos[charInd] = i;
        }
        return tot_Appeal;
    }
}