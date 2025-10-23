"""
Programa que cuenta las letras de una frase ingresada por el usuario.
Valida que la entrada contenga solo letras.
"""

def contar_letras():
    """
    Función principal que solicita una frase al usuario y cuenta las letras.
    Valida que la entrada no esté vacía y contenga solo letras.
    """
    # Solicitar entrada al usuario
    palabra = input("Ingrese una frase: ")
    
    # Validar que la entrada no esté vacía y contenga solo letras
    if palabra.strip() and palabra.isalpha():
        cantidad = len(palabra)
        print(f"Número de letras: {cantidad}")
    else:
        print("La entrada no es válida. Debe contener solo letras.")

# Ejecutar el programa principal
if __name__ == "__main__":
    contar_letras()


# si la entrada es zapato el resultado esperado es: numero de caracteres = 6 caracteres