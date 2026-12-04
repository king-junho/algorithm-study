class Solution {
    public String solution(String s, int n) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            char current = s.charAt(i);
            if(current==' '){
                sb.append(current);
                continue;
            }

            if(Character.isLowerCase(current)){
                sb.append((char)('a'+(current-'a'+n)%26));
            }else{
                sb.append((char)('A'+(current-'A'+n)%26));
            }
        }
        return sb.toString();
    }
}