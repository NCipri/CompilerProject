# Trabalho 2: Analisador Léxico do MiniKotlin em JavaCC

Compilar (é preciso ter o JavaCC: `sudo apt install javacc`):
```bash
javacc MiniKotlin.jj
javac *.java
```

### Implementar o analisador léxico usando o javacc
`MiniKotlin.jj` define todos os tokens da gramática:
- palavras reservadas: `fun`, `main`, `var`, `Float`, `Boolean`, `Void`, `if`, `while`, `readFloat`, `return`, `print`, `true`, `false`
- símbolos: `( ) { } : ; , =`
- operadores: `+ - * / && || < > ==`
- identificadores no formato `letra (letra|dígito)* (_ (letra|dígito)+)*`, como `area_total`
- números com parte decimal e expoente opcionais, como `9`, `9.0` e `1.5E+3`

Cada token encontrado é impresso. Um caractere inválido gera `Erro léxico: ...`.
```bash
java MiniKotlin exemplo.kt
```
Saída esperada:
```
Palavra reservada: fun
Palavra reservada: main
Abre parênteses: (
Fecha parênteses: )
Abre chaves: {
Palavra reservada: var
Identificador: teste
Dois pontos: :
Palavra reservada: Float
Ponto e vírgula: ;
Identificador: teste
Atribuição: =
Número: 9.0
Ponto e vírgula: ;
Palavra reservada: print
Identificador: teste
Ponto e vírgula: ;
Fecha chaves: }
```

### 2 exemplos novos de programas em MiniKotlin
- `exemplo1.kt`: fatorial com `while`, `if`, `readFloat`, `return` e uma função com parâmetro.
- `exemplo2.kt`: área do círculo, com números com expoente, `&&`/`||`, uma função `Void` e identificadores com `_`.

```bash
java MiniKotlin exemplo1.kt
java MiniKotlin exemplo2.kt
```
Saída esperada: a lista de todos os tokens do programa, sem nenhum `Erro léxico`.
