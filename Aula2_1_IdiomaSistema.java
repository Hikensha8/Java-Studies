//desafio: construir um programa que diga a linguagem do sistema.

/*minha solução: procurei na documentação java sobre pacotes que buscam informações do sistema. "Esbarrei" num pacote chamado Locale
que utiliza informações da política, geografia e cultura de uma região. A princípio ignorei e continuei buscando em outras, até que desisti.
Depois de um tempo procurando, apelei pra IA e ela me recomendou o mesmo pacote 😭.
*/
import java.util.Locale;

public class Aula2_1_IdiomaSistema {

    static Locale idioma = Locale.getDefault();
    public static void main(String[] args) {
        System.out.println(idioma);
        System.out.println(idioma.getLanguage());
        System.out.println(idioma.getCountry());
        System.out.print("O sistema está em " + idioma.getDisplayLanguage());
    }
}
