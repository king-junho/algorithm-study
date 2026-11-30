import java.util.Arrays;

class Solution {
    public int[] solution(int[] arr) {
        int n = arr.length;

        if(n==1){
            return new int[]{-1};
        }

        int[] answer = new int[n-1];

        int minIdx=0;
        int minValue=arr[minIdx];

        for(int i=1; i<n; i++){
            if(minValue>arr[i]){
                minValue=arr[i];
                minIdx=i;
            }
        }

        int idx=0;
        for(int i=0; i<n; i++){
            if(i==minIdx){
                continue;
            }
            answer[idx++]=arr[i];
        }
        
        return answer;
    }
}