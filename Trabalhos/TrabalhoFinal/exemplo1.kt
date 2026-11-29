fun main ()
{
  var n : Float;
  var i : Float;
  var ehPrimo : Boolean;

  n = readFloat();
  print fatorial(n);

  i = 1;
  while ((i < n) || (i == n)) {
    print fibonacci(i);
    i = (i + 1);
  };

  ehPrimo = primo(n);
  print ehPrimo;
  if ehPrimo {
    mostraDivisores(n);
  };
  fim();
}

fun fatorial (x : Float) : Float
{
  var resultado : Float;
  resultado = 1;
  while (x > 1) {
    resultado = (resultado * x);
    x = (x - 1);
  };
  return resultado;
}

fun fibonacci (k : Float) : Float
{
  var a : Float;
  var b : Float;
  var tmp : Float;
  a = 0;
  b = 1;
  while (k > 0) {
    tmp = (a + b);
    a = b;
    b = tmp;
    k = (k - 1);
  };
  return a;
}

fun resto (a : Float, b : Float) : Float
{
  while ((a > b) || (a == b)) {
    a = (a - b);
  };
  return a;
}

fun primo (x : Float) : Boolean
{
  var d : Float;
  var achou : Boolean;
  d = 2;
  achou = (x < 2);
  while (((d * d) < x) || ((d * d) == x)) {
    if (resto(x, d) == 0) {
      achou = true;
    };
    d = (d + 1);
  };
  return (achou == false);
}

fun mostraDivisores (x : Float) : Void
{
  var d : Float;
  d = 1;
  while ((d < x) || (d == x)) {
    if (resto(x, d) == 0) {
      print d;
    };
    d = (d + 1);
  };
}

fun fim () : Void
{
  print 0;
}
