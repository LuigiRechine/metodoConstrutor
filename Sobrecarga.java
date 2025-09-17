package metodoConstrutor;

public class Sobrecarga {
		
		private String nome;
		private int idade;
		
	public Sobrecarga() {
		nome = "Não informado";
		idade = 0;
	}
	
	public Sobrecarga(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}
}
