class Solution {
    public boolean isPrefixString(String s, String[] words) {
        return IntStream.rangeClosed(1, words.length).anyMatch(i -> s.equals(String.join("", Arrays.copyOf(words, i))));
    }
}