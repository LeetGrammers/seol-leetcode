class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start =1;
        int max = Arrays.stream(piles).max().getAsInt();

        while (start < max) {
            int k = (start + max) / 2;
            long count = 0;

            for (int pile : piles) {
                count += (pile + k - 1) / k;
            }

            if (count <= h) {
                max = k; // k를 더 줄일 수 있는지 탐색
            } else {
                start = k + 1; // k를 키움
            }
        }

        return start;
    }
}