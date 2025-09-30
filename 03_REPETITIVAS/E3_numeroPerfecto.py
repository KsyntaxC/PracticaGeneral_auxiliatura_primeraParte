'''
Verificar si un número es perfecto. Un número es perfecto cuando la suma de los divisores desde 1 hasta n-1 es igual al mismo número.
Por último pero no menos importante mostrar sus divisores de la siguiente forma: x = d₁ + d₂ + ... + dₙ siendo dᵢ los divisores de n y x la suma de los divisores.
'''
x=int(input("Intro x: "))
s=0
for i in range(1,x):
    if x%i==0:
        s=s+i
if s==x:
    print("Es perfecto")
else:
    print("No es perfecto")
print(x,end=" = ")
for d in range(x-1,0,-1):
    if x%d==0:
        print(d,end=" + ")