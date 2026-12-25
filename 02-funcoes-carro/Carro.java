public class Carro {

    private boolean ligado;
    private int marcha;
    private int velocidade;

    public Carro() {

        ligado = false;
        marcha = 0;
        velocidade = 0;
    }

    public void ligar(){
        ligado = true;
    }

    public void desligar(){
        if (marcha == 0 && velocidade == 0) {
            ligado = false;
        }
    }

    public void acelerar(){
        if (ligado && marcha != 0 && velocidade < marcha * 20) {
            velocidade += 1;
        }
    }

    public void desacelerar(){
        int piso;
        if (marcha == 0 || marcha == 1)  {
            piso = 0;
        }else {
            piso = (marcha - 1) * 20 +1;
        }
        if (ligado && velocidade > piso) {
            velocidade -= 1;
        }
    }

    public void virar(String direcao) {
        if (ligado && velocidade > 0 && velocidade < 41) {
            if (direcao.equalsIgnoreCase("esquerda")) {
                System.out.println("O carro virou à esquerda.");
            } else if (direcao.equalsIgnoreCase("direita")) {
                System.out.println("O carro virou à direita.");
            } else {
                System.out.println("Direção inválida.");
            }
        }
    }

    public int verificarVelocidade(){
        return velocidade;
    }

    public void trocarMarcha(int novaMarcha) {
        if (ligado && novaMarcha >= 0 && novaMarcha <= 6 && ((novaMarcha - 1 == marcha && velocidade == marcha * 20) || (novaMarcha + 1 == marcha && velocidade <= novaMarcha * 20))) {
            marcha = novaMarcha;
        }
    }
}
