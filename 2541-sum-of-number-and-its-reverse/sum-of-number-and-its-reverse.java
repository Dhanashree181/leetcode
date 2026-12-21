class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        for(int i=0;i<=num;i++){
            if(i+reverse(i)==num){
                return true;
            }
        }
        return false;
    }
    public int reverse(int n){
        int reversed=0;
        while(n!=0){
            int d=n%10;
            reversed=reversed*10+d;
            n/=10;
        }
        return reversed;
    }
}