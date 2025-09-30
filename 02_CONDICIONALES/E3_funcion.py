'''
Para un entero positivo N se define una función f(N) = - 1 + 2 - 3 + 4 - 5 + 6 - 7 + ... + N * (-1)^N
Entrada: La entrada consiste en un único número a, que es la función a evaluar.
'''
N=int(input("N: "))
while N<0:
    print("N debe ser positivo")
    N=int(input("N:"))
s=0
for i in range(1,N+1):
    if(i%2==0):
        s=s+i
    else:
        s=s-i
print (s)