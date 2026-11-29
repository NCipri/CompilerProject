fun main ()
{
  var a : Float;
  var b : Float;
  var m : Float;
  var maior : Boolean;

  a = readFloat();
  b = readFloat();
  m = mdc(a, b);
  print m;

  maior = (a > b);
  if maior {
    imprimeIntervalo(b, a);
  };
  if (maior == false) {
    imprimeIntervalo(a, b);
  };
  saudacao();
}

fun mdc (x : Float, y : Float) : Float
{
  var resto : Float;
  while ((y > 0) || (y < 0)) {
    resto = (x - (y * piso((x / y))));
    x = y;
    y = resto;
  };
  return x;
}

fun piso (v : Float) : Float
{
  var i : Float;
  i = 0;
  while (((i + 1) < v) || ((i + 1) == v)) {
    i = (i + 1);
  };
  return i;
}

fun imprimeIntervalo (ini : Float, fim : Float) : Void
{
  while ((ini < fim) || (ini == fim)) {
    print ini;
    ini = (ini + 1);
  };
}

fun saudacao () : Void
{
  print 0;
}
