import java.util.*;

public class P182 {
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

    public static void main(String[] args) throws Exception {
    /*
    1.12:35 시작 ~ 12:50분 종료
    각 문자열의 길이만큼 시작점으로 놓고
    해당 시작점의 문자열부터 stack에 넣고 올바른 괄호인지 체크
    올바르다면 answer++

    stack에 넣고 닫는 괄호가 나오면 stack 제일 위에 있는거랑 비교해서 pop
    닫는 괄호 아니라면 스택에 넣기

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L*L) : L은 문자열 길이
    공간 복잡도 : O(L) :

    3. 자료구조
    int[] strings
    */


        Solution s = new Solution();
        String str = "[)(]";
        System.out.println(s.solution(str));
  }
}
