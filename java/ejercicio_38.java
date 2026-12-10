class Solution {
    public void moveZeroes(int[] nums) {
        int posicion = 0;

        for (int i = 0; i < nums.length; i = i + 1) {
            if (nums[i] != 0) {
                nums[posicion] = nums[i];
                posicion = posicion + 1;
            }
        }

        for (int i = posicion; i < nums.length; i = i + 1) {
            nums[i] = 0;
        }
    }
}
