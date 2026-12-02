import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        int horizontal=brown/2;
        int vertical= brown%2==0 ? 2 : 3;

        while(horizontal>=vertical){
            if((horizontal-2)*(vertical-2)==yellow){
                answer[0]=horizontal;
                answer[1]=vertical;
                break;
            }
            horizontal--;
            vertical++;
        }

        return answer;
    }
}