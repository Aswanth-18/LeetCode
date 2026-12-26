class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] toggle = new boolean[101];

        for(var i:bulbs){
            toggle[i] = !toggle[i];
        }

        List<Integer> res = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(toggle[i])
                res.add(i);
        }
        return res;
    }
}