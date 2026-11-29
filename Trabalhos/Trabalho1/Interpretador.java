// Exercício 3: back-end interpretador.
// Em vez de gerar código para a máquina de pilha, percorre a árvore
// sintática e devolve diretamente o valor da expressão.
class Interpretador{

	int interpreta (ArvoreSintatica arv) throws Exception
	{

	if (arv instanceof Num)
		return ((Num) arv).num;

	if (arv instanceof Soma)
		return interpreta(((Soma) arv).arg1) + interpreta(((Soma) arv).arg2);

	if (arv instanceof Sub)
		return interpreta(((Sub) arv).arg1) - interpreta(((Sub) arv).arg2);

	if (arv instanceof Mult)
		return interpreta(((Mult) arv).arg1) * interpreta(((Mult) arv).arg2);

	if (arv instanceof Div)
	{
		int divisor = interpreta(((Div) arv).arg2);
		if (divisor == 0)
			throw (new Exception("Divisão por zero"));
		return interpreta(((Div) arv).arg1) / divisor;
	}

	throw (new Exception("Nó desconhecido na árvore sintática"));
	}
}
