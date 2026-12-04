public class P193 {
    public int solution(String t, String p) {
        int answer = 0;
        int length = p.length();
        long pValue = Long.parseLong(p);


        for(int i=0; i<=t.length()-length; i++){
            if(Long.parseLong(t.substring(i,i+length))<=pValue){
                answer++;
            }
        }
        return answer;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.12:55 시작 ~ 13:00분 종료
    p의 문자열 길이를 length로 잡고
    for(int i=0; i<=t.length-length; i++){
        if(t.substring(i,i+length)<=p){
            answer++;
        }
    }
    return answer;

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        P193 s = new P193();
        String t = "3141592";
        String p = "271";

        System.out.println(s.solution(t,p));
  }
}
