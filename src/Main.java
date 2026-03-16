import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Produto> carrinho = new ArrayList<>();
        Caixa caixa = new Caixa();
        Cliente cliente = null;
        Jogo jogo = null;

       int op = 0;

        do {




            System.out.println("""
                    1-)Cadastrar Jogos no Catalogo
                    2-)Cadastro de DLCs
                    3-)Cadastro de Clientes
                    4-)Catalogo de Jogos
                    5-)Catalogo de DLCs
                    6-)Colocar no Carrinho
                    7-)Vender
                    8-)Saldo Restante
                    9-)Sair
                    """);

            op = sc.nextInt();
            sc.nextLine();
            switch (op){

                case 1 :
                    jogo = new Jogo();

                    System.out.println("qual o nome do jogo?");
                    jogo.setNome(sc.nextLine());

                    System.out.println("qual o genero do jogo?");
                    jogo.setGenero(sc.nextLine());

                    System.out.println("quantas horas totais tem o jogo?");
                    jogo.setHorasTotais(sc.nextInt());
                    sc.nextLine();

                    System.out.println("qual a desenvolvedora do jogo?");
                    jogo.setDesenvolvedora(sc.nextLine());

                    System.out.println("o jogo é indie?");
                    jogo.setIndie(sc.nextBoolean());

                    System.out.println("qual o preço do jogo?");
                    jogo.setPreço(sc.nextDouble());
                    sc.nextLine();

                    System.out.println("em qual console é jogado?");
                    jogo.setConsole(sc.nextLine());

                    System.out.println("quantidade no estoque");
                    jogo.setQuantidadeEstoque(sc.nextInt());
                    sc.nextLine();

                    produtos.add(jogo);

                    System.out.println("jogo cadastrado");



                    break;

                case 2 :


                    DLC dlc = new DLC ();

                    System.out.println("Qual o Nome da DLC");
                    dlc.setNomeDlc(sc.nextLine());

                    sc.nextLine();


                    System.out.println("A qual jogo a dlc pertence ?");
                    String jogoPertence = sc.nextLine();

                    for (int i=0;i< produtos.size();i++){
                        if (produtos.get(i) instanceof Jogo){
                            Jogo game = (Jogo) produtos.get(i);
                            if (game.getNome().equalsIgnoreCase(jogoPertence)){
                                dlc.setJogoPertence(game);
                            }

                        }
                    }

                    if (dlc.getJogoPertence() != null) {

                        produtos.add(dlc);
                        System.out.println("DLC cadastrada");

                    } else {

                        System.out.println("Jogo não encontrado");

                    }

                    break;
                case 3 :

                    cliente = new Cliente();

                    cliente.setSaldo(2000);

                    System.out.println("digite seu nome ");

                    cliente.setNomeCliente(sc.nextLine());

                    clientes.add(cliente);

                    break;

                case 4 :
                    for(int i=0; i < produtos.size();i++ ) {
                        if(produtos.get(i) instanceof Jogo) {
                            System.out.println(produtos.get(i));
                        }

                    }

                    break;
                case 5 :
                    for(int i=0; i < produtos.size();i++ ) {
                        if(produtos.get(i) instanceof DLC) {
                            System.out.println(produtos.get(i));
                        }

                    }
                    break;
                case 6:

                    System.out.println("Selecione os Produtos Desejados");

                    for(int i = 0; i < produtos.size(); i++) {
                        System.out.println(i + " - " + produtos.get(i));
                    }

                    System.out.println("Digite o número do produto:");
                    int escolha = sc.nextInt();

                    if(escolha >= 0 && escolha < produtos.size()){
                        carrinho.add(produtos.get(escolha));
                        System.out.println("Produto adicionado ao carrinho!");
                    } else {
                        System.out.println("Produto inválido!");
                    }



                    break;

                case 7:

                    caixa.calcularTotal(carrinho);

                    caixa.Vender(cliente);

                    carrinho.clear();

                    jogo.setQuantidadeEstoque(jogo.getQuantidadeEstoque() - 1);

                    break;

                case 8:

                    System.out.println(cliente.getSaldo());


                    break;


                   }



        }
        while( op!= 9);
    }
}