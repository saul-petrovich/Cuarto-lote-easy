class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] conteo = new int[26];

        for (int i = 0; i < s.length(); i = i + 1) {
            int posicion = s.charAt(i) - 'a';
            conteo[posicion] = conteo[posicion] + 1;
        }

        for (int i = 0; i < t.length(); i = i + 1) {
            int posicion = t.charAt(i) - 'a';
            conteo[posicion] = conteo[posicion] - 1;
        }

        for (int i = 0; i < 26; i = i + 1) {
            if (conteo[i] != 0) {
                return false;
            }
        }

        return true;
    }
}
