import java.util.*;

public class P188 {

    public boolean solution(int x) {
        int value=x;
        int divisor=0;

        while(x>0){
            divisor+=x%10;
            x/=10;
        }
        return value%divisor==0;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.10:30 시작 ~ 10:35분 종료
    나누는 수는
    x가 0이될 때까지 x의 나머지의 합 -> x를 10으로 나누기 반복
    이후 원래 x % divisor ==0 이먄 true 아니면 false


    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L) : 숫자의 길이
    공간 복잡도 : O(1) :

    3. 자료구조
    */


        Solution s = new Solution();
        System.out.println(s.solution(13));
  }
}
