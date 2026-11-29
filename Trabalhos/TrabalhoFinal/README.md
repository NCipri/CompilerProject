# Compilador MiniKotlin → Java (JavaCC)

Compilador da linguagem MiniKotlin feito com JavaCC, dividido em duas fases:

```bash
programa.kt ──► MiniKotlin.jj ──► árvore (ast) ──► Backend.java ──► Programa.java
```

## Arquivos

- `MiniKotlin.jj`: tokens, gramática e montagem da árvore sintática
- `Backend.java`: percorre a árvore e gera o código Java
- `ast/`: classes da árvore sintática
- `exemplo1.kt`: fatorial, Fibonacci e números primos
- `exemplo2.kt`: média de notas com até 3 tentativas

## Como compilar

```bash
javacc MiniKotlin.jj
javac *.java ast/*.java
```

## Como usar

```bash
java MiniKotlin exemplo1.kt
javac Exemplo1.java
echo 7 | java Exemplo1
```

O compilador gera `Exemplo1.java` a partir de `exemplo1.kt`.

```bash
java MiniKotlin exemplo2.kt
javac Exemplo2.java
printf "5 6\n8 9\n" | java Exemplo2
```

## extra

O compilador não tem análise semântica. Por isso, programas
corretos pela gramática, mas sem sentido, geram um Java que o `javac` recusa:

- erros de tipo, como `(true + 1)`, `if 1` ou atribuir `true` a uma variável `Float`;
- variável ou função não declarada, ou chamada com número errado de argumentos;
- variável ou parâmetro do tipo `Void`;
- `return` com valor numa função `Void` ou no `main`, ou função não-`Void` sem `return`;
- `while` com condição sempre falsa, como `while false { };`.
