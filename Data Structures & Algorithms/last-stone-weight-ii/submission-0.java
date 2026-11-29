class Solution {
    public int lastStoneWeightII(int[] stones) {
        int stoneSum = 0;
        for (int stone : stones) {
            stoneSum += stone;
        }
        int target = stoneSum / 2;
        java.math.BigInteger dp = java.math.BigInteger.ONE;

        for (int stone : stones) {
            dp = dp.or(dp.shiftLeft(stone));
        }

        for (int t = target; t >= 0; t--) {
            if (dp.testBit(t)) {
                return stoneSum - 2 * t;
            }
        }
        return 0;
    }
}