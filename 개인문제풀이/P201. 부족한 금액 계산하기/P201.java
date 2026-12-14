public class P201 {

    public long solution(int price, int money, int count) {
        long sum = 0;
        for (int i = 1; i <= count; i++) {
            sum += price * i;
        }

        return sum > money ? sum - money : 0;
    }

    /*
    1.17:45 시작 ~ 17:47분 종료

    2. 시간 & 공간 복잡도
        시간 복잡도 : O(n) : count 개수만큼 반복
        공간 복잡도 : O(1) :
    3. 자료구조
    */
    public static void main(String[] args) {
        P201 s = new P201();

        int price = 3;
        int money = 20;
        int count = 4;
        System.out.print(s.solution(price, money, count));
    }
}
