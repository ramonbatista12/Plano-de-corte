package corte;

public class Chapa {
    private double largura,altura;
    private int quantidade;

    public Sobra getSobra() {
        return sobra;
    }

    public void setSobra(Sobra sobra) {
        this.sobra = sobra;
    }

    private Sobra sobra;
    public Chapa(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }


    @Override
    public  String toString(){
        return "altura "+altura+"  Largura "+ largura+"  quantidade "+quantidade;
    }

}
