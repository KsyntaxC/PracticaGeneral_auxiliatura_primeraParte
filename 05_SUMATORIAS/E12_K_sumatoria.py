'''
Descripcion: Se te pide que calcules la sumatoria de los primeros X múltiplos de K, módulo M.
Por ejemplo para X=3, K=6, M=1000, los primeros 3 múltiplos de K son: 6, 12 y 18 que suman 36 módulo 1000 es 36.
**Entrada:** Se te darán 3 números X (1 ≤ X ≤ 10000), K (1 ≤ K ≤ 100) y M (1 ≤ M ≤ 1000).
'''
X=int(input("X: "))
K=int(input("K: "))
M=int(input("M: "))
s=0
c=0
sw=0
for i in range(1,X+1):
    s=s+(i*K)
    mod=s%M
print(mod)