
public class Servico implements Calculavel {
	
	private String descricao;
	private double preco;
	private double litros;
	private boolean descFidelidade;
	
	public Servico(double litros, double preco, boolean descFidelidade, String descricao) {
		
		this.litros = litros;
		this.preco = preco;
		this.descFidelidade = descFidelidade;
		this.descricao = descricao;
		
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public double getLitros() {
		return litros;
	}

	public void setLitros(double litros) {
		this.litros = litros;
	}

	public boolean isDescFidelidade() {
		return descFidelidade;
	}

	public void setDescFidelidade(boolean descFidelidade) {
		this.descFidelidade = descFidelidade;
	}

	@Override
	public double getQuantidade() {
		// TODO Auto-generated method stub
		return getLitros();
	}

	@Override
	public double getPrecoBase() {
		// TODO Auto-generated method stub
		return getPreco();
	}

	@Override
	public double calculaDesconto() {
		// TODO Auto-generated method stub
		return getPreco() * 0.05;
	}

	@Override
	public double calculaValor() {
		// TODO Auto-generated method stub
		return getPreco()*getQuantidade();
	}

	@Override
	public double calculaImpostos() {
		// TODO Auto-generated method stub
		return getPreco() * 0.05;
	}

	@Override
	public double calculaValorTotal() {
		// TODO Auto-generated method stub
		return getPreco()*getQuantidade()-calculaDesconto()+calculaImpostos();
	}

	
	
	
}
