import java.util.ArrayList;
import java.util.List;

public class Programa {
	public static void main(String[] args) {
		double precoGasolina = 6.20;
		double precoEtanol = 4.30;
		double precoDiesel = 4.93;
// Cliente 1 - Mineradora Vale
		Calculavel gasolina = new Gasolina(95, precoGasolina, true);
		Calculavel etanol = new Etanol(42, precoEtanol, true);
		Calculavel diesel = new Diesel(250, precoDiesel, true);
		Calculavel trocaOleo = new Servico(3, 230, true, "Troca de Óleo");
		Calculavel alinhamento = new Servico(2, 180, true, "Alinhamento e Balanceamento");
		List<Calculavel> produtosServicos = new ArrayList<Calculavel>();
		produtosServicos.add(gasolina);
		produtosServicos.add(etanol);
		produtosServicos.add(diesel);
		produtosServicos.add(trocaOleo);
		produtosServicos.add(alinhamento);
		geraNotaFiscal(produtosServicos, "Vale");
// Cliente 2 - John Kennedy
		Calculavel gasolina2 = new Gasolina(38, precoGasolina, false);
		Calculavel trocaOleo2 = new Servico(1, 230, false, "Troca de Óleo");
		List<Calculavel> produtosServicos2 = new ArrayList<Calculavel>();
		produtosServicos2.add(gasolina2);
		produtosServicos2.add(trocaOleo2);
		geraNotaFiscal(produtosServicos2, "John Kennedy");
// Cliente 3 - Yeonmi Park
		Calculavel gasolina3 = new Gasolina(38, precoGasolina, true);
		Calculavel trocaOleo3 = new Servico(1, 230, true, "Troca de Óleo");
		List<Calculavel> produtosServicos3 = new ArrayList<Calculavel>();
		produtosServicos3.add(gasolina3);
		produtosServicos3.add(trocaOleo3);
		geraNotaFiscal(produtosServicos3, "Yeonmi Park");
	}

	public static void geraNotaFiscal(List<Calculavel> produtosServicos, String nomeCliente) {
		System.out.println("Cliente: " + nomeCliente + "\n");
		System.out.println(String.format("\t%-12s%-12s%-12s%-12s%-12s%-12s", "Quantidade", "V. Unitário", "V. Total",
				"Desconto", "Impostos", "Total + Impostos"));
		produtosServicos.forEach(item -> {
			System.out.println(item.getDescricao());
			System.out.println(String.format("\t%-12s%-12s%-12s%-12s%-12s%-12s",
					String.format("%.2f", item.getQuantidade()), String.format("%.2f", item.getPrecoBase()),
					String.format("%.2f", item.calculaValor()), String.format("%.2f", item.calculaDesconto()),
					String.format("%.2f", item.calculaImpostos()), String.format("%.2f", item.calculaValorTotal())));
		});
		double valorTotalNota = produtosServicos.stream().mapToDouble(item -> item.calculaValorTotal()).sum();
		System.out.println(String.format("\nValor Total da Nota: %.2f", valorTotalNota));
		System.out
				.println("########################################################################################\n");
	}
}
