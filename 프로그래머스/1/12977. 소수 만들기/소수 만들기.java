import java.util.*;

class Solution {
    public boolean isPrime(int n){
        if(n<=1){
            return false;
        }

        for(int i=2; i*i<=n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public int findCase(int[] nums, int start, int depth, int sum){
        if(depth==3){
            if(isPrime(sum)){
                return 1;
            }
            return 0;
        }

        int count=0;

        for(int i=start; i<nums.length; i++){
            count+=findCase(nums, i+1, depth+1, sum+nums[i]);
        }

        return count;
    }
    public int solution(int[] nums) {
        return findCase(nums,0, 0, 0);
    }
}