class Solution {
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
}