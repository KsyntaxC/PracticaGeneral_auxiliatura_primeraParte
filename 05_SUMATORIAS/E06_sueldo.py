'''
Un albañil fue contratado para una obra. 
Realizar la obra le toma D días, y además se le paga cada día el doble de lo que le pagaron el día anterior. 
Si se sabe el total de días D que trabajó y también el sueldo total que cobró al final S, mostrar cuanto le pagaron el primer día.
'''
D=int(input("Dias: "))
S=int(input("Sueldo total: "))
for i in range(1,D+1):
    S=S-(S//2)
print("Sueldo primer dia: ",S,"bs.")