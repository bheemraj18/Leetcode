class Solution {
    public String largestGoodInteger(String num) {
        String max = "";

        for (int i = 0; i <= num.length() - 3; i++) {
            char a = num.charAt(i);

            if (a == num.charAt(i + 1) && a == num.charAt(i + 2)) {
                if (max.isEmpty() || a > max.charAt(0)) {
                    max = num.substring(i, i + 3);
                }
            }
        }

        return max;
    }
}