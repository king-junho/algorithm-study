import java.util.*;

public class P181 {
    private static final String[] numberWord = {"zero","one","two","three","four","five","six","seven","eight","nine"};

    public int solution(String s) {
        int answer=0;
        while(!s.isEmpty()){
            boolean isWord = false;

            for(int i=0; i< numberWord.length; i++){
                if(s.startsWith(numberWord[i])){
                    answer = answer*10+i;
                    s=s.substring(numberWord[i].length());
                    isWord=true;
                    break;
                }
            }
            if(!isWord){
                answer = answer*10+(s.charAt(0)-'0');
                s=s.substring(1);
            }

        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.14:30 시작 ~ 14:40분 종료
    조건에 맞는 정렬 구현

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(NlogN) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] strings
    */


        Solution s = new Solution();
        String str = "one4seveneight";
        System.out.println(s.solution(str));
  }
}
