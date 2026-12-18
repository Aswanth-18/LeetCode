class Solution {

    private int sumOfSquares(int n){
        int tot = 0;
        while(n>0){
            int digit = n%10;
            tot += digit*digit;
            n/=10;
        }
        return tot;
    }

    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;

        do{
            slow = sumOfSquares(slow);
            fast=sumOfSquares(sumOfSquares(fast));
            System.out.println(fast);
        }while(slow!=fast);
        
        return slow == 1;
    }
}