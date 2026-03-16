public class Produto extends Caixa{



    private double preço;
    private int quantidadeEstoque;
    private String console;
    private boolean promoção;


    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getConsole() {
        return console;
    }

    public void setConsole(String console) {
        this.console = console;
    }

    public boolean isPromoção() {
        return promoção;
    }

    public void setPromoção(boolean promoção) {
        this.promoção = promoção;
    }

    public double getPreço() {
        return preço;
    }

    public void setPreço(double preço) {
        this.preço = preço;
    }


}
