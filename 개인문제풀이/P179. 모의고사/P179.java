import java.util.*;

public class P179 {
    private static final int[] oneAnswer = new int[]{1,2,3,4,5};
    private static final int[] twoAnswer = new int[]{2,1,2,3,2,4,2,5};
    private static final int[] threeAnswer = new int[]{3,3,1,1,2,2,4,4,5,5};

    public int[] solution(int[] answers) {
        List<Integer> list = new ArrayList<>();
        int[] count = new int[3];

        for(int i=0; i<answers.length; i++){
            if(answers[i]==oneAnswer[i% oneAnswer.length]){
                count[0]++;
            }
            if(answers[i]==twoAnswer[i% twoAnswer.length]){
                count[1]++;
            }
            if(answers[i]==threeAnswer[i% threeAnswer.length]){
                count[2]++;
            }
        }

        int maxCount = Arrays.stream(count).max().getAsInt();

        for(int i=0; i<3; i++){
            if(count[i]==maxCount){
                list.add(i+1);
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.13:45 시작 ~ 13:55분 종료
    1번,2번,3번 수포자의 규칙 배열 먼저 만들고
    각 찍는 방식의 규칙 배열의 크기만큼 원형 순회하도록 하면서
    정답 비교 최대값 잡은 후 각 최대값과 같으면 넣고 아니면 제외


    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[] answers
    int[] count
    */


        Solution s = new Solution();
        int[] answers = {1,2,3,4,5};
        System.out.println(Arrays.toString(s.solution(answers)));
  }
}
