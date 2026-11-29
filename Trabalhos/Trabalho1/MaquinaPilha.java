import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;

// Exercício 4: máquina de pilha que executa as instruções geradas pelo
// compilador didático (PUSH n, SUM, SUB, MULT, DIV, PRINT).
// Uso: java MaquinaPilha arquivoDeEntrada
class MaquinaPilha{

	Deque<Integer> pilha = new ArrayDeque<Integer>();

	public static void main(String[]args)
	{
		if (args.length < 1)
		{
			System.out.println("Uso: java MaquinaPilha arquivoDeEntrada");
			return;
		}

		try{
			new MaquinaPilha().executa(args[0]);
		}catch(Exception e)
		{
			System.out.println("Erro de execução:\n" + e.getMessage());
		}
	}

	void executa (String arquivo) throws Exception
	{
		BufferedReader entrada = new BufferedReader(new FileReader(arquivo));
		String linha;
		int numLinha = 0;

		while ((linha = entrada.readLine()) != null)
		{
			numLinha++;
			linha = linha.trim();
			if (linha.isEmpty())
				continue;

			String[] partes = linha.split("\\s+");
			String instrucao = partes[0].toUpperCase();

			switch (instrucao){
				case "PUSH":
					if (partes.length != 2)
						throw (new Exception("Linha " + numLinha + ": PUSH precisa de um argumento"));
					pilha.push(Integer.parseInt(partes[1]));
					break;
				case "SUM":
					{ int b = desempilha(numLinha), a = desempilha(numLinha); pilha.push(a + b); }
					break;
				case "SUB":
					{ int b = desempilha(numLinha), a = desempilha(numLinha); pilha.push(a - b); }
					break;
				case "MULT":
					{ int b = desempilha(numLinha), a = desempilha(numLinha); pilha.push(a * b); }
					break;
				case "DIV":
					{
						int b = desempilha(numLinha), a = desempilha(numLinha);
						if (b == 0)
							throw (new Exception("Linha " + numLinha + ": divisão por zero"));
						pilha.push(a / b);
					}
					break;
				case "PRINT":
					System.out.println(desempilha(numLinha));
					break;
				default:
					throw (new Exception("Linha " + numLinha + ": instrução desconhecida: " + partes[0]));
			}
		}
		entrada.close();
	}

	int desempilha (int numLinha) throws Exception
	{
		if (pilha.isEmpty())
			throw (new Exception("Linha " + numLinha + ": pilha vazia"));
		return pilha.pop();
	}
}
