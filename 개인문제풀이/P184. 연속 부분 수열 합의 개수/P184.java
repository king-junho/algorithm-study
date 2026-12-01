import java.util.*;

public class P184 {
    public int solution(int[] elements) {
        Set<Integer> set = new HashSet<>();

        for(int length=1; length<=elements.length; length++){
            for(int start=0; start<elements.length; start++){
                int sum=0;
                for(int i=start; i<start+length; i++){
                    sum+=elements[i% elements.length];
                }
                set.add(sum);
            }
        }
        return set.size();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.13:40 시작 ~ 13:50분 종료
    이중 for문으로 해결
    각 startIdx에서 길이만큼 합게 구하고 합계를 set에 저장

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N*N) :
    공간 복잡도 : O(N*N) :

    3. 자료구조
    Set<Integer> set
    */


        Solution s = new Solution();
        int[] elements = {7,9,1,1,4};
        System.out.println(s.solution(elements));
  }
}
