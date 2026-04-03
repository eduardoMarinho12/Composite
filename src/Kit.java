import java.util.ArrayList;
import java.util.List;

public class Kit implements ItemLoja{
    private String nome;
    private List<ItemLoja> itens;

    public Kit(String nome){
        this.nome = nome;
        this.itens = new ArrayList<ItemLoja>();
    }
    @Override
    public String getNome() {
        return "";
    }

    @Override
    public double getPreco() {
        double soma = 0;
        for(ItemLoja item : itens){
            soma += item.getPreco();
        }
        return soma;
    }

    @Override
    public void exibir(String prefixo) {
        System.out.println(prefixo + "+ Kit: " + nome + " | Total: R$ " + getPreco());
        for (ItemLoja item : itens) {
            item.exibir(prefixo + "  ");
        }
    }

    public void adicionar(ItemLoja item){
        itens.add(item);
    }

    public void remover(ItemLoja item){
        itens.remove(item);
    }
}
