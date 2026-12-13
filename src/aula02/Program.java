package aula02;

public class Program {
    public static void main(String[] args) {
        Caneta c1 = new Caneta();
        c1.modelo = "BIC";
        c1.cor = "Azul";// Atributo
        c1.ponta = 0.5f;
        c1.tampar();
        c1.status();// Metodo
        c1.rabiscar();
        System.out.println("-------------");
        Caneta c2 = new Caneta();
        c2.cor = "Preto";
        c2.modelo = "QWA";
        c2.ponta = 0.5f;
        c2.destampar();
        c2.status();
    }

}
