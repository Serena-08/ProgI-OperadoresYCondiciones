public class Condicionales {
  public static void main(String[] args) {

    int nro1 = 10;
    int nro2 = 20;

    String texto1 = "Hola";

    //Sintaxis del condicional if(condicion)
    if (nro1 != nro2) {

      System.out.println("Los numeros son distintos y el texto es igual a Hola");
    } else {
      System.out.println("Los numeros son iguales o el texto no es igual a Hola");
    }

    if (nro1 != nro2 && texto1.equals("Hola")) {
      System.out.println("Los numeros son distintos o el texto no es igual a Hola");
    } else {
      System.out.println("Los numeros son iguales y el texto no es igual a Hola");
    }

    boolean esMayorDeEdad = true;
    if (esMayorDeEdad) {
      System.out.println("Es mayor de edad");
    } else {
      System.out.println("No es mayor de edad");
    }
    //Siempre la condicion del if debe de ser una exprecion
    //Que devuelva un valor booleano, true o false

    boolean resultado = (nro1 > nro2);
    if (resultado)
      System.out.println("nro1 es mayor que nro2");
    else
      System.out.println("nro1 no e smayor que nro2");

    //Shif + control + alt + m (Acomodar codigo por linea)


    //Operador ternario
    String mensaje;
    int edad = 18;
    System.out.println("Operador ternario; ? ");
    //Sintaxis: Variable = (Condicion) ? valorSiVerdadero : valorSiFalso;
    mensaje = (edad > 18) ? "Es mayor a 18" : "Es menor";

    //Como si fuera un if normal
    if (edad>18){
      mensaje = "es mayor de 18";
    }else {
      mensaje = "Es menor de 18";
    }

    System.out.println(mensaje);

    //Condicional multilple: Switch
    System.out.println("Condicional multiple Switch");

    int dia = 3;
    switch (dia){
      case 1:
        System.out.println("Domingo");
        break;
      case 2:
        System.out.println("Lunes");
        break;
      case 3:
        System.out.println("Martes");
        break;
      case 4:
        System.out.println("Miercoles");
        break;
      case 5:
        System.out.println("Jueves");
        break;
      case 6:
        System.out.println("Viernes");
        break;
      case 7:
        System.out.println("Sabado");
        break;
      default:
    }


  }
}
