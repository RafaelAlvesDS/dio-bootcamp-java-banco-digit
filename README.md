# Banco Digital (Java)

Exercício do bootcamp de Java da DIO: um banco digital de terminal, para praticar orientação a objetos com interface, herança e classe abstrata.

## Como funciona

O programa abre um menu e fica em loop até você sair:

```
1 - Depositar
2 - Sacar
3 - Transferir
4 - Ver Extrato
5 - Criar nova conta
6 - Listar contas do cliente
0 - Sair
```

Ao criar uma conta você escolhe entre conta corrente e poupança. Os depósitos, saques e transferências aparecem no extrato da conta. Nada é gravado em disco: tudo some quando o programa fecha.

## Classes

- `IConta`: interface com `sacar`, `depositar`, `transferir` e `imprimirExtrato`.
- `Conta`: classe abstrata com a lógica comum a todas as contas, inclusive o histórico que vira o extrato.
- `ContaCorrente` e `ContaPoupanca`: estendem `Conta`.
- `Cliente` e `Banco`: o dono da conta e o banco que reúne as contas.
- `Main`: o menu.

## Rodar

Precisa do JDK.

```
javac -d bin src/*.java
java -cp bin Main
```
