class Solution {
    public int firstUniqChar(String s) {
        int[] conteo = new int[26];

        for (int i = 0; i < s.length(); i = i + 1) {
            int posicion = s.charAt(i) - 'a';
            conteo[posicion] = conteo[posicion] + 1;
        }

        for (int i = 0; i < s.length(); i = i + 1) {
            int posicion = s.charAt(i) - 'a';

            if (conteo[posicion] == 1) {
                return i;
            }
        }

        return -1;
    }
}
