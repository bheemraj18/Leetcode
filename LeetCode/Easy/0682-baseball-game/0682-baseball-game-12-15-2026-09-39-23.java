class Solution {
    public int calPoints(String[] operations) {
        int[] res = new int[operations.length];
        int count = 0;

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals("C")) {
                count--;
            }
            else if (operations[i].equals("D")) {
                res[count] = 2 * res[count - 1];
                count++;
            }
            else if (operations[i].equals("+")) {
                res[count] = res[count - 1] + res[count - 2];
                count++;
            }
            else {
                res[count] = Integer.parseInt(operations[i]);
                count++;
            }
        }

        int result = 0;

        for (int i = 0; i < count; i++) {
            result += res[i];
        }

        return result;
    }
}