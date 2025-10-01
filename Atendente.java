package heranca;

public class Atendente extends Funcionario {

	private Double ajudaDeCusto;

	public Atendente(String nome, String cpf, Double salario, String cargo, String departamento, Double ajudaDeCusto) {
		super(nome, cpf, salario, cargo, departamento);
		this.ajudaDeCusto = ajudaDeCusto;
	}

	public Double getAjudaDeCusto() {
		return ajudaDeCusto;
	}

	public void setAjudaDeCusto(Double ajudaDeCusto) {
		this.ajudaDeCusto = ajudaDeCusto;
	}
}