class Compilador{

	// Uso:
	//   java Compilador arquivo          -> back-end interpretador (exercício 3)
	//   java Compilador -codigo arquivo  -> back-end original, gera código da máquina de pilha
	public static void main(String[]args)
	{
		ArvoreSintatica arv=null;

		try{
			boolean geraCodigo = args.length > 1 && args[0].equals("-codigo");
			String arquivo = geraCodigo ? args[1] : args[0];

			AnaliseLexica al = new AnaliseLexica(arquivo);
			Parser as = new Parser(al);

			arv = as.parseProg();

			if (geraCodigo)
			{
				CodeGen backend = new CodeGen();
				String codigo = backend.geraCodigo(arv);
				System.out.println(codigo);
			}
			else
			{
				Interpretador backend = new Interpretador();
				int resultado = backend.interpreta(arv);
				System.out.println(resultado);
			}

		}catch(Exception e)
		{
			System.out.println("Erro de compilação:\n" + e);
		}



	}
}
