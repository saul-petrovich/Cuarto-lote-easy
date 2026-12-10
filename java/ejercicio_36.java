class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;

        for (int candidato = 0; candidato <= n; candidato = candidato + 1) {
            boolean encontrado = false;

            for (int i = 0; i < n; i = i + 1) {
                if (nums[i] == candidato) {
                    encontrado = true;
                }
            }

            if (encontrado == false) {
                return candidato;
            }
        }

        return -1;
    }
}
