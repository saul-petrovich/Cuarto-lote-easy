class Solution {
    public boolean isPalindrome(ListNode head) {
        int cantidad = 0;
        ListNode actual = head;

        while (actual != null) {
            cantidad = cantidad + 1;
            actual = actual.next;
        }

        int[] valores = new int[cantidad];
        actual = head;
        int posicion = 0;

        while (actual != null) {
            valores[posicion] = actual.val;
            posicion = posicion + 1;
            actual = actual.next;
        }

        int izquierda = 0;
        int derecha = cantidad - 1;

        while (izquierda < derecha) {
            if (valores[izquierda] != valores[derecha]) {
                return false;
            }
            izquierda = izquierda + 1;
            derecha = derecha - 1;
        }

        return true;
    }
}
