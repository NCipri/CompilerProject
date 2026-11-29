fun main ()
{
  var n : Float;
  var resultado : Float;
  var continua : Boolean;

  n = readFloat();
  continua = true;
  while ((n > 0) && continua) {
    resultado = fatorial(n);
    print resultado;
    n = readFloat();
    if (n == 0) {
      continua = false;
    };
  };
}

fun fatorial (x : Float) : Float
{
  var acc : Float;
  acc = 1.0;
  while (x > 1) {
    acc = (acc * x);
    x = (x - 1);
  };
  return acc;
}
