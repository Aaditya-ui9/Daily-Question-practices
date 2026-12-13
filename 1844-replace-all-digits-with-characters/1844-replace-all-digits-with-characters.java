class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 0; i < chars.length - 1; i += 2) {
            int shiftBy = chars[i + 1] - '0';
            chars[i + 1] = (char) (chars[i] + shiftBy);
        }

        return new String(chars);
    }
}