abstract class Comercializa implements Vendavel{
	private double preco=1;

	@Override
	public double calcularPrecoFinal(){
		return this.preco;
	}

	@Override
	public double calcularPrecoFinal(int quantidade){
		return quantidade*(quantidade>=3?this.preco*0.9:this.preco);
	}
}