import java.util.logging.Logger;

public class Main {

  //Creo constante de tipo Logger que se llama MILOGGER,
  // y se le asigno el valor de Logger.getLogger(Main.class.getName())
  public static final Logger MILOGGER =
      Logger.getLogger(Main.class.getName());


  public static void main(String[] args) {

    //Comentario simple de java

        /*
        Comentario de multiple lineas

         */

    //Completar lo de la clase pasada

    //Clase 2

    String  texto = "Aprendiendo java \n Programacion 1 ";
    MILOGGER.info(texto);//Uso el logger para imprimir el texto
    MILOGGER.warning("Cuidado amego");
    MILOGGER.severe("Mensaje de error (Supuestamente)");


  }
}