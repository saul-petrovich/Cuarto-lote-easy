class Solution {
    public int addDigits(int num) {
        while (num >= 10) {
            int suma = 0;

            while (num > 0) {
                suma = suma + num % 10;
                num = num / 10;
            }

            num = suma;
        }

        return num;
    }
}
