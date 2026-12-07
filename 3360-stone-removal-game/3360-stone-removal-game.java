class Solution {
    public boolean canAliceWin(int n) {
        return ((int) ((21 - Math.sqrt(441 - 8 * n)) / 2)) % 2 == 1;
    }
}