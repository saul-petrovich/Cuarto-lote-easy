class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        boolean[] estaEnNums1 = new boolean[1001];
        boolean[] estaEnAmbos = new boolean[1001];

        for (int i = 0; i < nums1.length; i = i + 1) {
            estaEnNums1[nums1[i]] = true;
        }

        int cantidad = 0;

        for (int i = 0; i < nums2.length; i = i + 1) {
            int numero = nums2[i];

            if (estaEnNums1[numero] == true && estaEnAmbos[numero] == false) {
                estaEnAmbos[numero] = true;
                cantidad = cantidad + 1;
            }
        }

        int[] resultado = new int[cantidad];
        int posicion = 0;

        for (int numero = 0; numero <= 1000; numero = numero + 1) {
            if (estaEnAmbos[numero] == true) {
                resultado[posicion] = numero;
                posicion = posicion + 1;
            }
        }

        return resultado;
    }
}
