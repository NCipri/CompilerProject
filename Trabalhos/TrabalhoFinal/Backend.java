import java.io.*;
import java.util.*;
import ast.*;

public class Backend {

  public static void geraCodigo(Prog prog, String arquivo) throws IOException {
    String nome = new File(arquivo).getName().replace(".kt", "");
    String classe = Character.toUpperCase(nome.charAt(0)) + nome.substring(1);

    String codigo = "import java.util.Scanner;\n\n"
      + "public class " + classe + " {\n\n"
      + "  static Scanner entrada = new Scanner(System.in);\n\n"
      + "  public static void main(String[] args) {\n"
      + geraVars(prog.main.vars)
      + geraBloco(prog.main.coms, "    ")
      + "  }\n";

    for (Fun f : prog.fun) {
      codigo += "\n" + geraFuncao(f);
    }
    codigo += "}\n";

    File saida = new File(new File(arquivo).getAbsoluteFile().getParent(), classe + ".java");
    PrintWriter pw = new PrintWriter(saida);
    pw.print(codigo);
    pw.close();
    System.out.println("Código gerado em " + saida.getName());
  }

  static String geraFuncao(Fun f) {
    String params = "";
    for (ParamFormalFun p : f.params) {
      if (!params.equals("")) params += ", ";
      params += tipoJava(p.type) + " " + nome(p.var);
    }
    return "  public static " + tipoJava(f.retorno) + " " + nome(f.nome) + "(" + params + ") {\n"
      + geraVars(f.vars)
      + geraBloco(f.body, "    ")
      + "  }\n";
  }

  static String geraVars(ArrayList<VarDecl> vars) {
    String s = "";
    for (VarDecl v : vars) {
      String inicial = v.type.equals("Boolean") ? "false" : "0";
      s += "    " + tipoJava(v.type) + " " + nome(v.var) + " = " + inicial + ";\n";
    }
    return s;
  }

  static String geraBloco(ArrayList<Comando> coms, String ind) {
    String s = "";
    for (Comando c : coms) {
      s += geraComando(c, ind);
      if (c instanceof CReturn) break;
    }
    return s;
  }

  static String geraComando(Comando c, String ind) {
    if (c instanceof CAtribuicao) {
      CAtribuicao a = (CAtribuicao) c;
      return ind + nome(a.var) + " = " + geraExp(a.exp) + ";\n";
    }
    if (c instanceof CReadInput) {
      CReadInput r = (CReadInput) c;
      return ind + nome(r.var) + " = Float.parseFloat(entrada.next());\n";
    }
    if (c instanceof CChamadaFun) {
      CChamadaFun ch = (CChamadaFun) c;
      return ind + nome(ch.fun) + "(" + geraArgs(ch.args) + ");\n";
    }
    if (c instanceof CIf) {
      CIf i = (CIf) c;
      return ind + "if (" + geraExp(i.exp) + ") {\n"
        + geraBloco(i.bloco, ind + "  ")
        + ind + "}\n";
    }
    if (c instanceof CWhile) {
      CWhile w = (CWhile) c;
      return ind + "while (" + geraExp(w.exp) + ") {\n"
        + geraBloco(w.bloco, ind + "  ")
        + ind + "}\n";
    }
    if (c instanceof CReturn) {
      CReturn r = (CReturn) c;
      return ind + "return " + geraExp(r.exp) + ";\n";
    }
    CPrint p = (CPrint) c;
    return ind + "System.out.println(" + geraExp(p.exp) + ");\n";
  }

  static String geraExp(Exp e) {
    if (e instanceof EOpExp) {
      EOpExp o = (EOpExp) e;
      return "(" + geraExp(o.arg1) + " " + o.op + " " + geraExp(o.arg2) + ")";
    }
    if (e instanceof EVar) {
      return nome(((EVar) e).var);
    }
    if (e instanceof EFloat) {
      return ((EFloat) e).value + "f";
    }
    if (e instanceof ETrue) {
      return "true";
    }
    if (e instanceof EFalse) {
      return "false";
    }
    EChamadaFun ch = (EChamadaFun) e;
    return nome(ch.fun) + "(" + geraArgs(ch.args) + ")";
  }

  static String geraArgs(ArrayList<Exp> args) {
    String s = "";
    for (Exp a : args) {
      if (!s.equals("")) s += ", ";
      s += geraExp(a);
    }
    return s;
  }

  static final List<String> RESERVADAS = Arrays.asList(
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class",
    "const", "continue", "default", "do", "double", "else", "enum", "extends", "final",
    "finally", "float", "for", "goto", "implements", "import", "instanceof", "int",
    "interface", "long", "native", "new", "null", "package", "private", "protected",
    "public", "short", "static", "strictfp", "super", "switch", "synchronized", "this",
    "throw", "throws", "transient", "try", "void", "volatile", "args", "entrada");

  static String nome(String id) {
    if (RESERVADAS.contains(id)) return id + "_";
    return id;
  }

  static String tipoJava(String tipo) {
    if (tipo.equals("Float")) return "float";
    if (tipo.equals("Boolean")) return "boolean";
    return "void";
  }

}
