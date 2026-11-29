# Trabalho 3: Parser do MiniKotlin em JavaCC

Compilar (é preciso ter o JavaCC: `sudo apt install javacc`):
```bash
javacc MiniKotlin.jj
javac *.java
```

### Implementar o parser em cima do analisador léxico anterior
`MiniKotlin.jj` usa os mesmos tokens do Trabalho 2 e acrescenta uma regra de produção
para cada símbolo da gramática.

### Eliminar recursão à esquerda e alternativas com o mesmo início
- **Recursão à esquerda:** `VARDECL`, `SEQCOMANDOS`, `FUNC`, `LISTAEXP` e `LISTAARG` viraram repetições `( ... )*`.
- **Mesmo início:** as alternativas de `COMANDO` e `FATOR` que começavam com `TOKEN_id` foram fatoradas. Em `COMANDO`, o que vem depois do `TOKEN_id` foi para a nova regra `RestoId`.
- **Resultado:** o JavaCC gera o parser sem nenhum aviso de conflito.

```bash
java MiniKotlin exemplo.kt
```
Saída esperada:
```
Programa sintaticamente correto!
```
Com um programa errado, por exemplo `fun main() { x = 1 + 2; }`:
```
Erro sintático: Encountered " "+" "+ "" at line 1, column 20.
Was expecting:
    ";" ...
```

### 2 exemplos de programas usando boa parte da sintaxe
- `exemplo1.kt`: MDC, com várias funções, `while`/`if`, chamadas de função como comando e dentro de expressões, uma função sem argumentos e `readFloat`.
- `exemplo2.kt`: média de notas, com função de 3 parâmetros, retorno `Boolean`, `true`/`false`, `&&`/`||`/`==` e números com expoente.

```bash
java MiniKotlin exemplo1.kt
java MiniKotlin exemplo2.kt
```
Saída esperada: `Programa sintaticamente correto!` nos dois.
