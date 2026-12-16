class Solution {
    public int mySqrt(int x) {
        int lo = 0;
        int hi = x;
        int mid = 0;
        int ans = 0;
        while(lo<=hi){
            mid = (lo+hi)/2;
            if((long)mid*mid<=x){
                ans = mid;
                lo=mid+1;
            }
            else{
                hi=mid-1;
            }
        }
        return ans;
    }
}