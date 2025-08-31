# language: es

Característica: Operaciones básicas de una calculadora
  Para verificar el funcionamiento de la calculadora
  Como usuario
  Quiero realizar operaciones aritméticas simples

  Escenario: Sumar dos valores
    Dado que ingreso 10 y 5 en la calculadora
    Cuando presiono sumar
    Entonces el resultado debe ser 15

  Escenario: Restar dos valores
    Dado que ingreso 10 y 5 en la calculadora
    Cuando presiono restar
    Entonces el resultado debe ser 5

  Escenario: Multiplicar dos valores
    Dado que ingreso 6 y 7 en la calculadora
    Cuando presiono multiplicar
    Entonces el resultado debe ser 42

  Escenario: Dividir dos valores
    Dado que ingreso 20 y 4 en la calculadora
    Cuando presiono dividir
    Entonces el resultado debe ser 5
