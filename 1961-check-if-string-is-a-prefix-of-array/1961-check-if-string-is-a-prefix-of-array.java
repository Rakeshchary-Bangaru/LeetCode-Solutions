class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int index = 0;

        for (String sub : words) {

            if (!s.startsWith(sub, index)) {
                return false;
            }

            index += sub.length();

            if (index == s.length()) {
                return true;
            }
        }

        return false;
    }
}