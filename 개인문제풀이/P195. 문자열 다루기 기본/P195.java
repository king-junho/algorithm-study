public class P195 {
    public boolean solution(String s) {
        int length = s.length();
        if(length!=4 && length!=6){
            return false;
        }

        for(int i=0; i<length; i++){
            if(!Character.isDigit(s.charAt(i))){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.14:50 시작 ~ 14:55분 종료
    길이가 4혹은6이 아니면 return false;
    각 문자열 돌면서 숫자가 아니면 return false;
    다 통과하면 return true;

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(L) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        P195 s = new P195();
        String str = "234";

        System.out.println(s.solution(str));
  }
}
