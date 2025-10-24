public class Desconto{
	public static void main(String[] args){
		double precoOriginal=10;
		double percentualDesconto=10;
		System.out.println("Valor com desconto: R$"+(precoOriginal-(precoOriginal*percentualDesconto/100)));
	}
}