import java.util.*;

class Solution {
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
}