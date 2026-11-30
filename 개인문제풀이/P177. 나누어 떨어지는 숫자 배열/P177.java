import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P177 {
    public int[] solution(int[] arr, int divisor) {
        List<Integer> list = new ArrayList<>();

        for(int i=0; i<arr.length; i++){
            if(arr[i] % divisor ==0){
                list.add(arr[i]);
            }
        }

        if(list.isEmpty()){
            return new int[]{-1};
        }

        return list.stream().sorted().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.13:25 시작 ~ 13:30분 종료
    List에 divisor로 나눠지는 수들 넣고
    크기가 0이면 -1
    0보다 크면 마지막에 정렬 후 배열로 변환

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] arr
    List<Integer> list
    */


        Solution s = new Solution();
        int[] arr = {5,9,7,10};
        int divisor = 5;
        System.out.println(Arrays.toString(s.solution(arr, divisor)));
  }
}
