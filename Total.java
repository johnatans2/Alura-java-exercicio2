public class Total{
	public static void main(String[] args){
		double precoProduto=10;
		int quantidade=2;
		double total=precoProduto*quantidade;
		System.out.println(String.format("Valor do produto: %.2f\nQuantidade de produtos: %d\nTotal: R$ %.2f",precoProduto,quantidade,total));
	}
}