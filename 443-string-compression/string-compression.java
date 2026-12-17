class Solution {
    public int compress(char[] chars) {
        int i = 0;
        int index = 0;
        while (i < chars.length) {
            char ch = chars[i];
            int count = 0;
            while (i < chars.length && chars[i] == ch) {
                count++;
                i++;
            }
            chars[index++] = ch;
            if (count > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(count);
                for (int j = 0; j < sb.length(); j++) {
                    chars[index++] = sb.charAt(j);
                }
            }
        }
        return index;
}
}