import java.util.*;

class Solution {

    public boolean solution(int x) {
        int value=x;
        int divisor=0;

        while(x>0){
            divisor+=x%10;
            x/=10;
        }
        return value%divisor==0;
    }
}