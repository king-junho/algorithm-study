public class P197 {
    public String solution(String phone_number) {
        StringBuilder sb = new StringBuilder();
        sb.append("*".repeat(phone_number.length()-4));
        sb.append(phone_number.substring(phone_number.length()-4));
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
    /*
    1.16:45 시작 ~ 16:45분 종료
    각 번호의 길이 -4 만큼 *로 채우고
    마지막 4개 숫자는 붙이기

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(1) :
    공간 복잡도 : O(1) :

    3. 자료구조
    */

        P197 s = new P197();
        String phone_number = "01033334444";

        System.out.println(s.solution(phone_number));
  }
}
