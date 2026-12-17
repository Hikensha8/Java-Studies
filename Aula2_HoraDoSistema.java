import java.util.Date;

//guia de funções: https://docs.oracle.com/javase/8/docs/api/java/util/Date.html

public class Aula2_HoraDoSistema {
    public static void main(String[] args) {
         Date relogio = new Date();
         System.out.print("A hora do sistema é ");
         System.out.println(relogio.toString());
    }
}

//Java.util.date é desaconselhado