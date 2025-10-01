package heranca;

public class ObjetoEmp {

	public static void main(String[] args) {

		Funcionario funcionario = new Funcionario("João da Silva", "455 237987 01", 1500.0, "confeiteiro", "cozinha");
		System.out.println("FUNCIONÁRIO");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("CPF: " + funcionario.getCpf());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departamento: " + funcionario.getDepartamento());
		System.out.println();

		Atendente atendente = new Atendente("Zezinho", "455 237987 01", 1200.0, "recepcionista", "recepção", 500.0);
		System.out.println("ATENDENTE");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salário: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departamento: " + atendente.getDepartamento());
		System.out.println("Ajuda de Custo: " + atendente.getAjudaDeCusto());
		System.out.println();

		Gerente gerente = new Gerente("Batatinho", "455 237987 01", 2500.0, "enfermeiro", "enfermagem","vale transporte", 300.0);
		System.out.println("GERENTE");
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salário: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departamento: " + gerente.getDepartamento());
		System.out.println("Benefícios: " + gerente.getBeneficios());
		System.out.println("Premiação: " + gerente.getPremiacao());
	}
}
