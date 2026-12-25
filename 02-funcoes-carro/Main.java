public class Main {
    public static void main(String[] args) {

        Carro carro1 = new Carro();

        carro1.ligar();
        System.out.println("Carro em funcionamento.");

        carro1.trocarMarcha(1);
        System.out.println("1ª Marcha engatada.");

        carro1.acelerar();
        carro1.acelerar();
        carro1.acelerar();

        System.out.println("O carro está a " + carro1.verificarVelocidade() + " Km/H");
    }
}
