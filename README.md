# Cuarto-lote-easy


# Ejercicio 31: Power of Two

## Idea del algoritmo

El problema da un numero entero n y pide regresar true si es una potencia de dos, es decir, si se puede escribir como 2 elevado a algun exponente entero (1, 2, 4, 8, 16, ...), y false si no lo es. Por ejemplo, con n = 16 la respuesta es true porque 16 es 2 elevado a la 4, y con n = 3 la respuesta es false.

La idea es que una potencia de dos se puede dividir entre 2 una y otra vez hasta llegar a 1, sin que sobre nada en ningun paso. Un numero que no es potencia de dos se atora antes: en algun momento queda impar y distinto de 1.

Mi solucion funciona asi:

1. Si n es menor o igual que 0, regreso false, porque el cero y los negativos nunca son potencia de dos. Esto tambien evita que el ciclo no termine con n = 0.
2. Mientras n % 2 sea igual a 0 (o sea, mientras n sea par), divido n entre 2 y guardo el resultado en n.
3. Cuando n ya no es par, el ciclo termina.
4. Regreso el resultado de n == 1: si n quedo en 1 es potencia de dos (true), y si quedo en otro numero no lo es (false).

## Evidencia

![Evidencia Power of Two](img/capturas/ejercicio-31.png)


# Ejercicio 32: Palindrome Linked List

## Idea del algoritmo

El problema da el primer nodo (head) de una lista enlazada y pide regresar true si la lista es un palindromo, es decir, si sus valores se leen igual de izquierda a derecha que de derecha a izquierda, y false si no. Por ejemplo, la lista [1,2,2,1] es palindromo y la lista [1,2] no lo es.

La dificultad es que en una lista enlazada solo se puede avanzar con el puntero next, no se puede regresar. Por eso mi solucion copia los valores a un arreglo, donde se puede acceder a cualquier posicion, y despues compara los extremos del arreglo.

Mi solucion funciona asi:

1. Recorro la lista con la variable actual y cuento los nodos en la variable cantidad.
2. Creo un arreglo llamado valores con cantidad casillas.
3. Regreso actual al inicio (actual = head) y recorro la lista otra vez, copiando el val de cada nodo en valores[posicion] y sumando 1 a posicion en cada nodo.
4. Creo la variable izquierda con valor 0 (primera casilla) y la variable derecha con valor cantidad - 1 (ultima casilla).
5. Mientras izquierda sea menor que derecha, comparo valores[izquierda] con valores[derecha]. Si son distintos, regreso false.
6. Si son iguales, sumo 1 a izquierda y le resto 1 a derecha, para acercarme al centro, y repito el paso 5.
7. Si termino el ciclo sin encontrar valores distintos, regreso true.

## Evidencia

![Evidencia Palindrome Linked List](img/capturas/ejercicio-32.png)
![Evidencia Palindrome Linked List](img/capturas/ejercici0-32.png)


# Ejercicio 33: Valid Anagram

## Idea del algoritmo

El problema da dos textos, s y t, y pide regresar true si t es un anagrama de s, es decir, si los dos tienen exactamente las mismas letras con la misma cantidad de veces, aunque en distinto orden. Se regresa false si no lo son. Por ejemplo, con s = "anagram" y t = "nagaram" la respuesta es true, y con s = "rat" y t = "car" la respuesta es false.

Mi solucion lleva la cuenta de las letras con un arreglo llamado conteo de 26 casillas, una por cada letra del abecedario (la casilla 0 es la a, la 1 es la b, y asi hasta la 25 que es la z).

Mi solucion funciona asi:

1. Si s y t tienen distinto largo, regreso false, porque no pueden tener las mismas letras.
2. Creo el arreglo conteo con 26 casillas, todas en 0.
3. Recorro s con un ciclo. Para cada letra calculo posicion restando la letra 'a' (asi la a da 0, la b da 1, etc.) y le sumo 1 a conteo[posicion].
4. Recorro t con otro ciclo. Para cada letra calculo posicion de la misma forma y le resto 1 a conteo[posicion].
5. Reviso las 26 casillas de conteo. Si alguna es distinta de 0, regreso false, porque alguna letra aparece mas veces en un texto que en el otro.
6. Si todas las casillas quedaron en 0, regreso true.

## Evidencia

![Evidencia Valid Anagram](img/capturas/ejercicio-33.png)



# Ejercicio 34: Add Digits

## Idea del algoritmo

El problema da un numero entero num y pide sumar sus digitos una y otra vez hasta que el resultado tenga un solo digito, y regresar ese digito. Por ejemplo, con num = 38 se suma 3 + 8 = 11, luego 1 + 1 = 2, y como 2 tiene un solo digito, la respuesta es 2.

Mi solucion repite el proceso de sumar digitos mientras num tenga dos o mas digitos, es decir, mientras num sea mayor o igual que 10. Para sacar los digitos uso el residuo y la division entera entre 10: num % 10 da el ultimo digito y num / 10 quita ese ultimo digito.

Mi solucion funciona asi:

1. Mientras num sea mayor o igual que 10, repito los pasos 2 a 5.
2. Creo la variable suma con valor 0.
3. Mientras num sea mayor que 0, saco el ultimo digito con num % 10 y se lo sumo a suma.
4. Quito ese ultimo digito de num con num = num / 10, y repito el paso 3 hasta que num llegue a 0.
5. Guardo el resultado en num con num = suma, para ver si todavia tiene dos o mas digitos.
6. Cuando num ya es menor que 10, tiene un solo digito, entonces regreso num. Esto tambien cubre el caso num = 0, donde no se entra al ciclo y se regresa 0.

## Evidencia

![Evidencia Add Digits](img/capturas/ejercicio-34.png)



# Ejercicio 35: Ugly Number

## Idea del algoritmo

El problema da un numero entero n y pide regresar true si es un numero feo, que es un numero positivo cuyos unicos factores primos son 2, 3 y 5, y false si no lo es. Por ejemplo, con n = 6 la respuesta es true porque 6 = 2 x 3, y con n = 14 la respuesta es false porque 14 tiene el factor primo 7.

La idea es quitarle a n todos los factores 2, 3 y 5 dividiendolo entre ellos las veces que se pueda. Si n solo tenia esos factores, al final queda en 1. Si queda en otro numero, es porque tenia algun otro factor primo.

Mi solucion funciona asi:

1. Si n es menor o igual que 0, regreso false, porque un numero feo debe ser positivo. Esto tambien evita que los ciclos no terminen con n = 0.
2. Mientras n % 2 sea igual a 0 (o sea, mientras n se pueda dividir entre 2 sin que sobre nada), divido n entre 2 y guardo el resultado en n.
3. Hago lo mismo con el 3: mientras n % 3 sea igual a 0, divido n entre 3.
4. Hago lo mismo con el 5: mientras n % 5 sea igual a 0, divido n entre 5.
5. Regreso el resultado de n == 1: si n quedo en 1, solo tenia factores 2, 3 y 5 (true), y si quedo en otro numero, tenia otro factor primo (false). Esto tambien cubre n = 1, que es feo porque no tiene factores primos.

## Evidencia

![Evidencia Ugly Number](img/capturas/ejercicio-35.png)



# Ejercicio 36: Missing Number

## Idea del algoritmo

El problema da un arreglo nums con n numeros distintos del rango de 0 a n, y pide regresar el unico numero de ese rango que no aparece en el arreglo. Por ejemplo, con nums = [3,0,1] el rango es de 0 a 3, y el numero que falta es 2.

Mi solucion prueba uno por uno todos los numeros del rango y busca cada uno dentro del arreglo. El primero que no encuentra es el que falta.

Mi solucion funciona asi:

1. Guardo en la variable n el tamano del arreglo nums, que es tambien el numero mas grande del rango.
2. Con la variable candidato recorro todos los numeros desde 0 hasta n.
3. Para cada candidato creo la variable encontrado con valor false.
4. Recorro todo el arreglo con la variable i. Si nums[i] es igual a candidato, cambio encontrado a true.
5. Al terminar de recorrer el arreglo, si encontrado sigue en false, significa que candidato no esta en nums, entonces regreso candidato.
6. Si encontrado es true, paso al siguiente candidato y repito desde el paso 3.
7. Al final del metodo hay un return -1 que nunca se ejecuta, porque el problema asegura que siempre falta un numero. Lo puse solo porque Java exige que el metodo regrese algo en todos los casos.

## Evidencia

![Evidencia Missing Number](img/capturas/ejercicio-36.png)



# Ejercicio 37: First Bad Version

## Idea del algoritmo

El problema da n versiones de un producto, numeradas de 1 a n. A partir de una version mala, todas las siguientes tambien son malas. Hay que encontrar la primera version mala usando la funcion isBadVersion(version), que dice si una version es mala, y llamandola la menor cantidad de veces posible. Por ejemplo, con n = 5 y la primera mala siendo la 4, la respuesta es 4.

Mi solucion usa busqueda binaria. Revisar las versiones una por una desde la 1 tardaria demasiado, porque n puede ser hasta mas de dos mil millones. Como las versiones buenas estan todas antes y las malas todas despues, en cada revision pruebo la version de en medio y descarto la mitad de las versiones que quedan.

Mi solucion funciona asi:

1. Creo la variable inicio con valor 1 y la variable fin con valor n. La primera version mala siempre esta entre inicio y fin.
2. Mientras inicio sea menor que fin, repito los pasos 3 a 5.
3. Calculo la variable medio como inicio + (fin - inicio) / 2, que es la version de en medio. Lo escribo asi y no como (inicio + fin) / 2 para que la suma no se pase del limite de un int.
4. Si isBadVersion(medio) es true, la primera mala es medio o alguna anterior, entonces descarto las versiones de la derecha moviendo fin a medio.
5. Si isBadVersion(medio) es false, la primera mala es posterior a medio, entonces descarto las versiones de la izquierda moviendo inicio a medio + 1.
6. Cuando inicio y fin son iguales, solo queda una version posible, que es la primera mala, entonces regreso inicio.

## Evidencia

![Evidencia First Bad Version](img/capturas/ejercicio-37.png)





# Ejercicio 38: Move Zeroes

## Idea del algoritmo

El problema da un arreglo de enteros nums y pide mover todos los ceros al final, sin cambiar el orden de los numeros que no son cero, y haciendolo directamente en el mismo arreglo, sin crear una copia. Por ejemplo, con nums = [0,1,0,3,12] el arreglo debe quedar como [1,3,12,0,0].

Mi solucion primero junta todos los numeros distintos de cero al inicio del arreglo, en el mismo orden en que aparecen, y despues llena con ceros las casillas que sobran al final.

Mi solucion funciona asi:

1. Creo la variable posicion con valor 0. Indica en que casilla se va a guardar el siguiente numero distinto de cero.
2. Recorro el arreglo con la variable i, de la primera a la ultima casilla.
3. Si nums[i] es distinto de 0, lo copio a nums[posicion] y le sumo 1 a posicion. Si es 0, no hago nada y sigo con la siguiente casilla.
4. Al terminar el primer recorrido, las primeras casillas hasta posicion - 1 tienen todos los numeros distintos de cero en su orden original.
5. Recorro el arreglo otra vez con i, desde posicion hasta la ultima casilla, y en cada una escribo un 0.
6. El metodo no regresa nada (es void), porque el resultado queda guardado en el mismo arreglo nums.

## Evidencia

![Evidencia Move Zeroes](img/capturas/ejercicio-38.png)




# Ejercicio 39: Intersection of Two Arrays

## Idea del algoritmo

El problema da dos arreglos de enteros, nums1 y nums2, y pide regresar un arreglo con los numeros que aparecen en los dos, sin repetir ninguno y en cualquier orden. Por ejemplo, con nums1 = [1,2,2,1] y nums2 = [2,2] la respuesta es [2].

Como el problema dice que todos los numeros estan entre 0 y 1000, uso arreglos de 1001 casillas de tipo boolean donde cada numero tiene su propia casilla (el numero 7 usa la casilla 7). Una casilla en true significa que ese numero ya fue visto.

Mi solucion funciona asi:

1. Creo el arreglo estaEnNums1 con 1001 casillas, todas en false, y el arreglo estaEnAmbos, tambien con 1001 casillas en false.
2. Recorro nums1 y, por cada numero, pongo en true su casilla en estaEnNums1.
3. Creo la variable cantidad con valor 0. Recorro nums2 y, por cada numero, reviso si su casilla en estaEnNums1 es true (aparece en nums1) y si su casilla en estaEnAmbos es false (todavia no lo habia contado). Si se cumplen las dos cosas, pongo su casilla en estaEnAmbos en true y le sumo 1 a cantidad. Asi cada numero se cuenta una sola vez aunque se repita.
4. Creo el arreglo resultado con cantidad casillas y la variable posicion con valor 0.
5. Recorro los numeros del 0 al 1000. Si la casilla del numero en estaEnAmbos es true, lo guardo en resultado[posicion] y le sumo 1 a posicion.
6. Regreso resultado.

## Evidencia

![Evidencia Intersection of Two Arrays](img/capturas/ejercicio-39.png)
![Evidencia Intersection of Two Arrays](img/capturas/ejercici0-39.png)



# Ejercicio 40: First Unique Character in a String

## Idea del algoritmo

El problema da un texto s de letras minusculas y pide regresar la posicion de la primera letra que no se repite en todo el texto. Si todas las letras se repiten, se regresa -1. Por ejemplo, con s = "loveleetcode" la respuesta es 2, porque la letra v en la posicion 2 es la primera que aparece una sola vez.

Mi solucion primero cuenta cuantas veces aparece cada letra y despues busca, de izquierda a derecha, la primera letra cuya cuenta sea 1. Para contar uso un arreglo llamado conteo de 26 casillas, una por cada letra del abecedario (la casilla 0 es la a, la 1 es la b, y asi hasta la 25 que es la z).

Mi solucion funciona asi:

1. Creo el arreglo conteo con 26 casillas, todas en 0.
2. Recorro s con la variable i. Para cada letra calculo posicion restando la letra 'a' (asi la a da 0, la b da 1, etc.) y le sumo 1 a conteo[posicion].
3. Recorro s otra vez con i, de izquierda a derecha, y calculo posicion de la misma forma.
4. Si conteo[posicion] es igual a 1, esa letra aparece una sola vez, entonces regreso i. Como voy de izquierda a derecha, la primera que encuentro es la que se pide.
5. Si termino de recorrer s sin encontrar ninguna letra con cuenta 1, regreso -1.

## Evidencia

![Evidencia First Unique Character in a String](img/capturas/ejercicio-40.png)



