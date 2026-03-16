public class Jogo extends Produto {
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDesenvolvedora() {
        return Desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        Desenvolvedora = desenvolvedora;
    }

    public int getHorasTotais() {
        return horasTotais;
    }

    public void setHorasTotais(int horasTotais) {
        this.horasTotais = horasTotais;
    }

    public boolean isIndie() {
        return isIndie;
    }

    public void setIndie(boolean indie) {
        isIndie = indie;
    }

    private String nome;
    private String genero;
    private int horasTotais;
    private String Desenvolvedora;
    private boolean isIndie;

    @Override
    public String toString() {
        return "   Nome: " + getNome() + "  Preço: " + getPreço() + "  Console Jogado: " + getConsole();

    }


}
