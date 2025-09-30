''' 
Juez Patito ID: 2169 Serie: 1 3 6 11 18 19 22 29 38 41 50 51 ... 
'''
N=int(input("N: "))
n=1
p=2
for i in range(1, N+1):
    print(n, end=" ")
    primo=0
    while primo==0:
        sw=1
        for j in range(2, p):
            if p%j==0:
                sw=0
        if sw==1:
            primo=p
        p=p+1
    n=n+(primo%10)    