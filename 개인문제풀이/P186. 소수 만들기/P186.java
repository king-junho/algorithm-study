import java.util.*;

public class P186 {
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

    public static void main(String[] args) throws Exception {
    /*
    1.12:30 시작 ~ 12:40분 종료
    백트레킹으로 가능한 모든 경우의 수 구하고
    그 경우에서 소수인지 확인 후 맞으면 answer++

    findCase(nums,idx, depth,sum){
        if(depth==3){
            if(isPrime(sum)){
                return 1;
            }
            return 0;
        }

        int count=0;
        for(int i=idx; i<nums;length; i++){
            count+=findCase(nums,i+1,depth+1, sum+nums[i]);
        }
        return count;
    }

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(?) : 최악 50개중 3개 고르는 경우
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] nums
    */


        Solution s = new Solution();
        int[] nums = {1,2,7,6,4};
        System.out.println(s.solution(nums));
  }
}
