public class P192 {
    public String solution(String s, int n) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char current = s.charAt(i);
            if(current==' '){
                sb.append(current);
                continue;
            }

            if(Character.isLowerCase(current)){
                sb.append((char)('a'+(current-'a'+n)%26));
            }else{
                sb.append((char)('A'+(current-'A'+n)%26));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.12:40 시작 ~ 12:50분 종료
    빈 문자열이면 값 넣고 continue
    소문자면 'a'+((current-'a')+n)%26
    대문자면 'A'+((current-'A')+n)%26

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        P192 s = new P192();
        String str = "AB";
        System.out.println(s.solution(str,1));
  }
}

