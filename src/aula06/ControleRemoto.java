package aula06;

public class ControleRemoto implements Controlador{
    private int volume;
    private boolean ligado;
    private boolean tocando;

    ControleRemoto(){}
    private int getVolume() {
        return volume;
    }
    private void setVolume(int volume) {
        this.volume = volume;
    }

    private boolean isLigado() {
        return ligado;
    }

    private void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    private boolean isTocando() {
        return tocando;
    }

    private void setTocando(boolean tocando) {
        this.tocando = tocando;
    }

    @Override
    public void ligar() {
        this.setLigado(true);
    }

    @Override
    public void desligar() {
        this.setLigado(false);
    }

    @Override
    public void abrirMenu() {
       if (this.ligado) {
           System.out.println("------Menu------");
           System.out.println("Está ligado? " + this.isLigado());
           System.out.println("Está  tocando? " + this.isTocando());
           System.out.println("Volume: " + this.getVolume());
           for (int i = 0; i <= this.getVolume(); i+=10) {
               System.out.println("| ");
           }
       }else {
           System.out.println("TV - Desligada");
       }
    }

    @Override
    public void fecharMenu() {

        if (this.ligado) {
            System.out.println("Fechando Menu------");
        }
        else {
            System.out.println("TV - Desligada");
        }
    }

    @Override
    public void maisVolume() {
        if (this.ligado) {
            this.setVolume(this.getVolume() + 1);
        }else {
            System.out.println("Impossivel aumentar volume");
        }
    }

    @Override
    public void menosVolume() {
        if (this.ligado) {
            this.setVolume(this.getVolume() - 1);
        }else {
            System.out.println("Impossivel diminuir volume");
        }
    }

    @Override
    public void ligarMudo() {
        if (this.ligado) {
            this.setVolume(0);
        }else {
            System.out.println("TV - Desligada");
        }
    }

    @Override
    public void desligarMudo() {
        if (this.ligado && this.getVolume() == 0) {
            this.setVolume(50);
        }else {
            System.out.println("Impossivel Desligar Mudo");
        }
    }

    @Override
    public void play() {
        if (this.ligado && !this.tocando) {
            this.setTocando(true);
        }else{
            System.out.println("Impossivel dar Play");
        }
    }

    @Override
    public void pause() {
        if (this.ligado && this.tocando) {
            this.setTocando(false);
        }else  {
            System.out.println("Impossivel Pausar");
        }
    }
}
