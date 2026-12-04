class Solution {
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
}