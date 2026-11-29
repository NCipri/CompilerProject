# Trabalho 1: Modificação do Compilador Didático

Compilar: `javac *.java`

### (1) Aceitar números naturais com mais de um dígito
O léxico (`AnaliseLexica.java`) continua lendo enquanto vierem dígitos e devolve ao
arquivo o primeiro caractere que não é dígito.
```bash
java Compilador teste4      # (123*45)-(1000/(7+3))  ->  5435
```

### (2) Aceitar subtração e divisão (instruções SUB e DIV)
Novos tokens `-` e `/` no léxico, novos nós `Sub` e `Div` na árvore
(`ArvoreSintatica.java`), novos casos no `Parser.java` e no `CodeGen.java`.
```bash
java Compilador -codigo teste3   # (10-(100/25))
```
Saída esperada:
```
PUSH 10
PUSH 100
PUSH 25
DIV
SUB
PRINT
```

### (3) Substituir o back-end por um interpretador
`Interpretador.java` percorre a árvore e devolve o valor da expressão. O `Compilador`
usa esse back-end por padrão. A opção `-codigo` usa o gerador de código antigo.
```bash
java Compilador teste       # (3+(4*5))   ->  23
java Compilador teste3      #             ->  6
```

### (4) Máquina de pilha (`MaquinaPilha`)
`MaquinaPilha.java` lê um arquivo de instruções (`PUSH n`, `SUM`, `SUB`, `MULT`, `DIV`,
`PRINT`), executa cada uma numa pilha e imprime o resultado.
```bash
java Compilador -codigo teste4 > programa.pilha
java MaquinaPilha programa.pilha   # ->  5435
```

Arquivos de teste: `teste`, `teste2` (originais), `teste3`, `teste4` (novos) e
`programa.pilha` (código de pilha gerado a partir de `teste4`).
