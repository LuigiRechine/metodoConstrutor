package metodoConstrutor;

public class ConstrutorPessoa {
	public static void main(String[] args) {
		Pessoa jogador1 = new Pessoa();
		Pessoa jogador2 = new Pessoa("CR7");
		Pessoa jogador3 = new Pessoa(40);
		Pessoa jogador4 = new Pessoa("Messi", 36);
		
		jogador1.setNome("Alisson Becker");
		jogador1.setIdade(32);
		System.out.println(jogador1.getNome() + " sua idade é " + jogador1.getIdade());
		System.out.println("------------------------------------------------");
		
		System.out.println(jogador2.getNome());
		System.out.println(jogador2.getNome() + " é o seu nome");
		System.out.println("------------------------------------------------");
		
		System.out.println(jogador3.getIdade());
		System.out.println(jogador3.getIdade() + " é a idade");
		System.out.println("------------------------------------------------");
		
		System.out.println(jogador4.getNome());
		System.out.println(jogador4.getIdade());
		System.out.println(jogador4.getNome() + " sua idade é " + jogador4.getIdade());
		System.out.println("------------------------------------------------");
		
	}
}
