public class P196 {
    public int solution(int[][] sizes) {
        int longLength = Math.max(sizes[0][0],sizes[0][1]);
        int shortLength = Math.min(sizes[0][0],sizes[0][1]);

        for(int i=1; i<sizes.length; i++){
            longLength = Math.max(longLength,Math.max(sizes[i][0],sizes[i][1]));
            shortLength = Math.max(shortLength, Math.min(sizes[i][0],sizes[i][1]));
        }

        return longLength*shortLength;
    }

    public static void main(String[] args) throws Exception {
    /*
    1.15:00 시작 ~ 15:10분 종료
    매 사각형마다 반복
    (긴 길이, 짧은 길이로 놓고)
    더 큰 값으로 변경

    2. 시간 & 공간 복잡도
    시간 복잡도 : O(N) :
    공간 복잡도 : O(N) :

    3. 자료구조
    int[][] sizes
    */

        P196 s = new P196();
        int[][] sizes = {{60,50},{30,70},{60,30},{80,40}};

        System.out.println(s.solution(sizes));
  }
}
