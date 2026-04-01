import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionar(Produto p, int qtd) {
        itens.add(new ItemPedido(p, qtd));
        System.out.println("✅ Item adicionado!");
    }

    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("⚠️ Carrinho vazio.");
            return;
        }
        for (int i = 0; i < itens.size(); i++) {
            System.out.println((i + 1) + ". " + itens.get(i));
        }
    }

    public void editar(int index, int novaQtd) {
        if (index >= 0 && index < itens.size()) {
            itens.get(index).setQuantidade(novaQtd);
            System.out.println("✏️ Quantidade atualizada!");
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }

    public void remover(int index) {
        if (index >= 0 && index < itens.size()) {
            itens.remove(index);
            System.out.println("🗑️ Item removido!");
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }
}