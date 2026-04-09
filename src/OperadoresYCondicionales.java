public class OperadoresYCondicionales {

    public static void main(String[] args) {


        //Operadores de comparacion
        //Devuelven verdadero o falso

        Boolean resultado;

        System.out.println("Comparacion por igualdad");

        int nro1 = 5;
        int nro2 = 5;

        resultado = (nro1 == nro2); //True
        System.out.println("resultado de la coparacion" + resultado);

        resultado = (nro1 != nro2); //Anañiza si son distintas, devuelve true
        System.out.println("son distintos: " + resultado);

        resultado = (nro1 < nro2);
        System.out.println("nro1: " + nro1 + "es menor que nro2" + nro2 + "?" + resultado);

        resultado = (nro1 > nro2);
        System.out.println("nro1: " + nro1 + "es mayor que nro2" + nro2 + "?" + resultado);

        String texto1 = "Hola";
        resultado = texto1.equals("Bienvenido"); //compara la igualdad para el texto
        //lo que contiene la variable con lo que esta dentro del parantesis
        System.out.println("El texto es igual al bienvenido?" + resultado);

        System.out.println("Operadores logicos: Unarios: incremento y decremento ++ --");
        //Primero incrementa, despues usa
        System.out.println(++nro1);

        //Primero usa y despues incrementa
        System.out.println(nro2++);

        System.out.println("el nro1 vale " + nro1);
        System.out.println("El nro2 vale " + nro2);

        System.out.println("Operadores logicos: && || !");
        //Siempre devuelven un valor booleano true o false
        int nro3 = 7;
        resultado = (nro2 == nro3);
        System.out.println(resultado);

        System.out.println("Son distintos los textos :" + !texto1.equals("Bienvenido"));

        //Son iguales los nros y los textos
        System.out.println("And logico: && solo si todo es verdadero da verdadero");
        resultado = (nro1 == nro2) && texto1.equals("Hola");
        System.out.println("Son iguales los nros y los textos? " + resultado);

        System.out.println("or logico || solo si todo es falso da falso");
        resultado = (nro1 == nro2) || texto1.equals("Hola");
        System.out.println("Son iguales los nros y los textos? " + resultado);

        //final es una constante, no una variable

    }
}
