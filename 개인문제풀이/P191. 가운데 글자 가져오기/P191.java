import java.util.*;

public class P191 {
    public String solution(String s) {
        String answer;
        int length = s.length();
        if(length%2==0){
            int idx = length/2-1;
            answer=s.substring(idx,idx+2);
        }else{
            int idx = length/2;
            answer=s.substring(idx,idx+1);
        }

        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.12:35 시작 ~ 12:37분 종료
    길이가 홀수면 길이/2한 곳 반환
    길이가 짝수면 길이/2-1한 곳부터 그 다음것 반환

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(1) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        Solution s = new Solution();
        String str = "qwer";
        System.out.println(s.solution(str));
  }
}
