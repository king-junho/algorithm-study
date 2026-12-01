import java.util.*;

class Solution {
    public boolean isRotate(String s, int start){
        Deque<Character> stack = new ArrayDeque<>();

        for(int i=start; i<start+s.length(); i++){
            char c = s.charAt(i%s.length());

            switch(c){
                case '[' -> {
                    stack.push(']');
                }
                case '(' ->{
                    stack.push(')');
                }
                case '{' ->{
                    stack.push('}');
                }
                default -> {
                    if(stack.isEmpty() || stack.pop()!=c){
                        return false;
                    }
                }
            }
        }

        return stack.isEmpty();
    }
    public int solution(String s) {
        int answer = 0;

        for(int i=0; i<s.length(); i++){
            if(isRotate(s,i)){
                answer++;
            }
        }
        return answer;
    }
}