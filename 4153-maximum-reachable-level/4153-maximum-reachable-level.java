class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 100) {
            int requiredTime = (x < 70) ? fastRate : slowRate;

            if (t >= requiredTime) {
                t -= requiredTime;
                x++;
            } else
                break;
        }
        return x;
    }
}