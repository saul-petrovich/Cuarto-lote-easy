public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int inicio = 1;
        int fin = n;

        while (inicio < fin) {
            int medio = inicio + (fin - inicio) / 2;

            if (isBadVersion(medio)) {
                fin = medio;
            } else {
                inicio = medio + 1;
            }
        }

        return inicio;
    }
}
