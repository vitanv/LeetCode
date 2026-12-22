class Solution {

    public int minDeletion(String s, int k) {
        int n = s.length(), answer = 0;
        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            count[s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);
        for (int i = 0; i < 26 - k; i++) {
            answer += count[i];
        }
        return answer;
    }
}