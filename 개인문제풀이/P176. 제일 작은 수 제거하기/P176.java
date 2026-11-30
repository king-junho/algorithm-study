import java.util.Arrays;

public class P176 {
    public int[] solution(int[] arr) {
        int n = arr.length;

        if(n==1){
            return new int[]{-1};
        }

        int[] answer = new int[n-1];

        int minIdx=0;
        int minValue=arr[minIdx];

        for(int i=1; i<n; i++){
            if(minValue>arr[i]){
                minValue=arr[i];
                minIdx=i;
            }
        }

        int idx=0;
        for(int i=0; i<n; i++){
            if(i==minIdx){
                continue;
            }
            answer[idx++]=arr[i];
        }

        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.13:15 시작 ~ 13:23분 종료
    배열 처음부터 끝까지 돌면서 최소값 갖는 idx 찾고
    return 할 배열에 idx 제외한 값 하나씩 순차대로 넣기

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] arr
    int[] result
    */


        Solution s = new Solution();
        int[] arr = {4,3,2,1};
        System.out.println(Arrays.toString(s.solution(arr)));
  }
}
