class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;       // simple increment, no carry needed
                return digits;
            }
            digits[i] = 0;         // was 9, becomes 0 and carry continues left
        }
        // If we’re here, it was like 9, 99, 999, ...
        int[] ans = new int[digits.length + 1];
        ans[0] = 1;                // 999 + 1 = 1000
        return ans;
    }
}
