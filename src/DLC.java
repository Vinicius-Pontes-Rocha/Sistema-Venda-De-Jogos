public class DLC extends Produto{
    public String getNomeDlc() {
        return nomeDlc;
    }

    public void setNomeDlc(String nomeDlc) {
        this.nomeDlc = nomeDlc;
    }

    private String nomeDlc;


    public Jogo getJogoPertence() {
        return jogoPertence;
    }

    public void setJogoPertence(Jogo jogoPertence) {
        this.jogoPertence = jogoPertence;
    }

    private Jogo jogoPertence;

    @Override
    public String toString() {
        return "DLC: " + nomeDlc +
                "\nJogo: " + jogoPertence.getNome() +
                "\n";
    }

}
