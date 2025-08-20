
public abstract class Produto implements Calculavel{
	
	private double litros;
	private double preco;
	private boolean descFidelidade;
	
	public Produto(double litros, double preco, boolean descFidelidade){
		
		this.litros = litros;
		this.preco = preco;
		this.descFidelidade = descFidelidade;
		
	}

	public double getLitros() {
		return litros;
	}

	public void setLitros(double litros) {
		this.litros = litros;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public boolean isDescFidelidade() {
		return descFidelidade;
	}

	public void setDescFidelidade(boolean descFidelidade) {
		this.descFidelidade = descFidelidade;
	}
	
	public double calculaValor() {
		
		return getPreco()*getQuantidade();
		
	}
	
	public double calculaDesconto() {
		if(descFidelidade == true) {
			
			return getPreco()*0.05;
		}else
		return 0;
	}
	
	
}
