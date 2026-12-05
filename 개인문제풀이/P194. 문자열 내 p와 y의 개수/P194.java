public class P194 {
    boolean solution(String s) {
        int pCount=0;
        int yCount=0;

        for(int i=0; i<s.length(); i++){
            char current = s.charAt(i);
            if(current=='p' || current=='P'){
                pCount++;
            }
            else if(current=='y' || current=='Y'){
                yCount++;
            }
        }

        return pCount==yCount;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.14:45 시작 ~ 14:50분 종료
    문자 돌면서 p,P, y,Y count각각 세고 비교

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        P194 s = new P194();
        String str = "pPoooyY";

        System.out.println(s.solution(str));
  }
}
