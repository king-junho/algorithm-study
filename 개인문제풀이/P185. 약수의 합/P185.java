import java.util.*;

public class P185 {
    public int solution(int n) {
        int answer = 0;
        for(int i=1; i*i<=n; i++){
            if(i*i==n){
                answer+=i;
            }
            else{
                if(n%i==0){
                    answer+=i;
                    answer+=(n/i);
                }
            }
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.12:20 시작 ~ 12:25분 종료
    약수의 합 구하기 1부터 i*i <=n일 때까지
    만약 제곱수면 그 수만 더하고
    제곱수 아니고 n%i==0이면 나눈수랑, 몫을 더한다.

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(logN) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */


        Solution s = new Solution();
        System.out.println(s.solution(5));
  }
}
