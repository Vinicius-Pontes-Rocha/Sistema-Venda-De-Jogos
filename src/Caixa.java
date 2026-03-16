import java.util.ArrayList;

public class Caixa  implements Compravel {



    private double total = 0;
    private double saldoCaixa = 0;

    public double calcularTotal(ArrayList<Produto> carrinho){


        for (int i = 0; i < carrinho.size(); i++){
            total += carrinho.get(i).getPreço();
        }
return total;

    }

    public void adicionarCarrinho(ArrayList<Produto> carrinho, ArrayList<Produto> produtos, Produto produto){

        for (int i = 0; i < produtos.size(); i++) {

            carrinho.add(produto);


        }

    }

;

    @Override

    public void Vender(Cliente cliente) {
        System.out.println("Valor Total: " + total);

            if(cliente.getSaldo() >= total){
                cliente.setSaldo(cliente.getSaldo() - total);
                System.out.println("Pagamento realizado!");
                saldoCaixa += total;
                System.out.println("Saldo restante: " + cliente.getSaldo());
            }else{
                System.out.println("Saldo insuficiente.");
            }


    }

    }

