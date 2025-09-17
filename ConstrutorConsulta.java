package metodoConstrutor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		Consulta agendamento1 = new Consulta("Márcio");
		Consulta agendamento2 = new Consulta("Pedro", "20/09/2025");
		Consulta agendamento3 = new Consulta("25/09/2025", "Luís", "Augusto");
		
		System.out.println("O dentista do dia é " + agendamento1.getNomeDentista());
		System.out.println("------------------------------------------------");
		
		System.out.println(agendamento2.getData() + " será a consulta de " + agendamento2.getNomePaciente());
		System.out.println("------------------------------------------------");
		
		System.out.println(agendamento3.getData() + " será a consulta de " + agendamento3.getNomePaciente() + " com o dentista " + agendamento3.getNomeDentista());
		System.out.println("------------------------------------------------");
	}

}
