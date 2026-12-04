class Solution {
    public int firstMatchingIndex(String s) {
        int answer = 0, n = s.length();
        while(answer < n/2){
            if(s.charAt(answer) == s.charAt(n - answer -1)) break;
            answer++;
        }
         if(s.charAt(answer) == s.charAt(n - answer -1)) return answer;
        return -1;
    }
}