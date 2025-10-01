package heranca;

public class Principal {

	public static void main(String[] args) {
		Pessoinha pessoinha = new Pessoinha("joao da silva", "(11)7777-7777");
		System.out.println("pessoinha:");
		System.out.println("nome: " + pessoinha.getNome());
		System.out.println("Telefone: " + pessoinha.getTelefone());

		PessoinhaFisica pessoinhaFisica = new PessoinhaFisica("joao da silva", "(11)7777-7777", "455 237987 01",
				"12345678");
		System.out.println("\n pessoinha fisica: ");
		System.out.println("nome: " + pessoinhaFisica.getNome());
		System.out.println("Telefone: " + pessoinhaFisica.getTelefone());
		System.out.println("CPF: " + pessoinhaFisica.getCpf());
		System.out.println("RG: " + pessoinhaFisica.getRg());

		PessoinhaJuridica pessoinhaJuridica = new PessoinhaJuridica("Empresa XYZ", "(11)7777-7777", "455 237987 01");
		System.out.println("\n pessoinha juridica: ");
		System.out.println("nome: " + pessoinhaJuridica.getNome());
		System.out.println("Telefone: " + pessoinhaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoinhaJuridica.getCnpj());
	}
}
