import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P178 {
    public int[] solution(int[] numbers) {
        Set<Integer> set = new HashSet<>();

        for(int i=0; i<numbers.length; i++){
            for(int j=i+1; j<numbers.length; j++){
                set.add(numbers[i]+numbers[j]);
            }
        }
        return set.stream().mapToInt(Integer::intValue).sorted().toArray();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.13:35 시작 ~ 13:40분 종료
    이중 for문으로 두 개 골라서 합을 hashSet에다가 저장(중복 방지) 후 정렬 후 반환

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N*2) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] numbers
    Set<Integer> set
    */


        Solution s = new Solution();
        int[] numbers = {2,1,3,4,1};
        System.out.println(Arrays.toString(s.solution(numbers)));
  }
}
