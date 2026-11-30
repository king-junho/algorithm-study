import java.util.*;

class Solution {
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
}