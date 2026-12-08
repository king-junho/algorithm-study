import java.util.Arrays;

public class P198 {
    public int[] solution(String s) {
        int[] charIdx = new int[26];
        Arrays.fill(charIdx, -1);
        int[] answer = new int[s.length()];
        int index=0;

        for(int i=0; i<s.length(); i++){
            char current = s.charAt(i);
            int currentIdx = current-'a';

            if(charIdx[currentIdx]==-1){
                answer[index++]=-1;
                charIdx[currentIdx]=i;
            }else{
                answer[index++]=i-charIdx[currentIdx];
                charIdx[currentIdx]=i;
            }
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.16:50 시작 ~ 16:55분 종료
    각 문자열별로 마지막 idx 기록 갱신 하면서 현재 위치 - 마지막 위치를 뺀 값을 배열에 넣기

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] charIdx
    */

        P198 s = new P198();
        String str = "banana";

        System.out.println(Arrays.toString(s.solution(str)));
  }
}
