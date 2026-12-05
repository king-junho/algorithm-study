class Solution {
    public int solution(int[][] sizes) {
        int longLength = Math.max(sizes[0][0],sizes[0][1]);
        int shortLength = Math.min(sizes[0][0],sizes[0][1]);

        for(int i=1; i<sizes.length; i++){
            longLength = Math.max(longLength,Math.max(sizes[i][0],sizes[i][1]));
            shortLength = Math.max(shortLength, Math.min(sizes[i][0],sizes[i][1]));
        }
        
        return longLength*shortLength;
    }
}