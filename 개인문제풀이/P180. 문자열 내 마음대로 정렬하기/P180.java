import java.util.*;

public class P180 {
    public String[] solution(String[] strings, int n) {
        Arrays.sort(strings, Comparator.comparing((String s)->s.charAt(n)).thenComparing(Comparator.naturalOrder()));

        return strings;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.14:05 시작 ~ 14:20분 종료
    조건에 맞는 정렬 구현

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] strings
    */


        Solution s = new Solution();
        String[] strings = new String[]{"abce", "abcd", "cdx"};

        System.out.println(Arrays.toString(s.solution(strings, 2)));
  }
}
