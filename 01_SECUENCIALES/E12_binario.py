'''
Conversión de Binario a Decimal
Descripción: Un número binario está compuesto únicamente por los dígitos 0 y 1. Romer
necesita tu ayuda para convertir un número binario de 8 bits a decimal, ya que ha olvidado
cómo hacerlo.
Entrada: La entrada consiste en 8 numeros que tendras valores de 0 o 1 .
Salida: Imprima el equivalente decimal del número binario
'''
print("Introduce un número binario de 8 bits, únicamente 0 y 1: (digito por digito)")
a=int(input())
b=int(input())
c=int(input())
d=int(input())
e=int(input())
f=int(input())
g=int(input())
h=int(input())
D=a*128+b*64+c*32+d*16+e*8+f*4+g*2+h
print("Binario:",a,b,c,d,e,f,g,h)
print("Decimal:",D)