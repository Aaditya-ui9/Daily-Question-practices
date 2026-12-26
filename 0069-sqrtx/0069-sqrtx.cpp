class Solution {
public:
    int mySqrt(int x) {
        if(x<2){
            return x ;
        }
        int low = 1;
        int high = x;
        int ans  =1;
        while (low <= high){
            int mid = low + (high - low)/2;
            long value = (long)mid * mid;
            if (value <= x) {
                ans = mid ;
                low = mid + 1;
            }else {
                high = mid - 1;
            }
        }
        return ans ;
      
        
    }
};