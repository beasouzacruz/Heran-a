package heranca;

public class PessoinhaJuridica extends Pessoinha {

	private String cnpj;

	public PessoinhaJuridica(String nome, String telefone, String cnpj) {
		super(nome, telefone);
		this.cnpj = cnpj;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;

	}
}
