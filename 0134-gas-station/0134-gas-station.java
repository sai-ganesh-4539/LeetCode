class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalTank = 0;
        int currentTank = 0;
        int start = 0;
        int n = gas.length;
        for (int i = 0; i < n; i++) {
            int x = gas[i] - cost[i];
            totalTank += x;
            currentTank += x;
            if (currentTank < 0) {
                start = i + 1;
                currentTank = 0;
            }
        }
        if (totalTank < 0) return -1;
        else return start;
    }
}