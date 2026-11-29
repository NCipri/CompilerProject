fun main ()
{
  var nota1 : Float;
  var nota2 : Float;
  var media_final : Float;
  var aprovado : Boolean;
  var tentativas : Float;

  tentativas = 0;
  aprovado = false;
  while ((aprovado == false) && (tentativas < 3)) {
    nota1 = readFloat();
    nota2 = readFloat();
    media_final = media(nota1, nota2, 5.0E-1);
    print media_final;
    aprovado = verifica(media_final);
    if aprovado {
      print true;
    };
    tentativas = (tentativas + 1);
  };
  relatorio(tentativas, aprovado);
}

fun media (n1 : Float, n2 : Float, peso : Float) : Float
{
  var soma : Float;
  soma = ((n1 * peso) + (n2 * (1.0 - peso)));
  return soma;
}

fun verifica (m : Float) : Boolean
{
  return ((m > 6.9) || (m == 7));
}

fun relatorio (t : Float, ok : Boolean) : Void
{
  print t;
  print ok;
  print (t * 1.5E+2);
}
