
public class Etanol extends Produto{
	
	String descricao;
	double quantidade;
	double preco;
	
	Etanol(double litros, double preco, boolean descFidelidade) {
		
		super(litros, preco, descFidelidade);
		
	}

	@Override
	public String getDescricao() {
		// TODO Auto-generated method stub
		return "Etanol";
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
	public double calculaImpostos() {
		// TODO Auto-generated method stub
		return getPreco()*0.20;
	}

	@Override
	public double calculaValorTotal() {
		// TODO Auto-generated method stub
		return getPreco()*getQuantidade()-calculaDesconto()+calculaImpostos();
	}

	
}
