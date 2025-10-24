public class Conversao{
	public static void main(String[] args){
		double valorEmDolares=18;
		double valorEmReais=valorEmDolares*4.94;
		System.out.println(String.format("O valor da conversão de dólares para reais é: R$%.2f",valorEmReais));
	}
}