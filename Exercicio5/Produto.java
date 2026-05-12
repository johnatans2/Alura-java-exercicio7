public class Produto implements Calculavel{
	private double preco;
	private double desconto;
	private double acrescimo;

	@Override
	public double calcularPrecoFinal(){
		return this.preco*(this.desconto>0&&this.desconto<1?this.desconto:this.acrescimo>1?this.acrescimo:1);
	}
}