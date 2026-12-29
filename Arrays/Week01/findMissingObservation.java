
class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {

        int m = rolls.length;
        int sum = 0;

        // Calculate known sum
        for (int i = 0; i < m; i++) {
            sum += rolls[i];
        }

        // Calculate missing sum
        int missingSum = mean * (m + n) - sum;

        // Check whether the answer is possible
        if (missingSum < n || missingSum > 6 * n) {
            return new int[0];
        }

        int[] ans = new int[n];

        // Distribute missing sum equally
        int avg = missingSum / n;
        int remainder = missingSum % n;

        for (int i = 0; i < n; i++) {
            ans[i] = avg;

            if (remainder > 0) {
                ans[i]++;
                remainder--;
            }
        }

        return ans;
    }
}
