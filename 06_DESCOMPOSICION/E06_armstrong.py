'''
Dado (n) números enteros determinar si los números introducidos son números de Armstrong. 
Un número de Armstrong es un número que es la sumatoria de sus dígitos elevado a la cantidad de dígitos del número.
Ejemplo: 153 tiene 3 dígitos y es un número de Armstrong dado que: (153 = 1^3 + 5^3 + 3^3)
Entrada: La entrada consiste en un entero (n) la cantidad de casos de prueba, las siguientes (n) líneas contienen un entero (x), al cual se probará la condición dada.
Salida: Un mensaje indicando si el número es o no un número de Armstrong.
'''
import math
n=int(input("n: "))
for i in range(1,n+1):
    x=int(input("x: "))
    s=0; aux=x
    cd=int(math.log10(x)+1)
    while(aux>0):
        d=aux%10
        aux=aux//10
        s=s+(d**cd)
    if(x==s):
        print("Es un número de Armstrong")
    else:
        print("No es un número de Armstrong")
        