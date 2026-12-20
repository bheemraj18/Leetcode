class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] check = new boolean[26];
        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            int index = sentence.charAt(i) - 'a';

            if (!check[index]) {
                check[index] = true;
                count++;
            }

            if (count == 26) {
                return true;
            }
        }

        return false;
    }
}