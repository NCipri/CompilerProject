fun main ()
{
  var raio : Float;
  var area_total : Float;
  var valor_x2 : Float;
  var ok : Boolean;

  raio = readFloat();
  area_total = areaCirculo(raio, 3.14159);
  print area_total;

  valor_x2 = (1.5E+3 / (2.0E-1 + 0.3));
  ok = ((valor_x2 < 10000) || false);
  if ok {
    mostra(valor_x2, ok);
  };
}

fun areaCirculo (r : Float, pi : Float) : Float
{
  return ((r * r) * pi);
}

fun mostra (v : Float, flag : Boolean) : Void
{
  print v;
  print flag;
}
