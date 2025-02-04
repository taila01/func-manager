package sistema_gerenciamentofun;
import java.util.Scanner;

public class Departamentos {
	Scanner scan = new Scanner(System.in);
	private int cdDepartamento;
	private String nome;
	public int getCdDepartamento() {
		return cdDepartamento;
	}
	public void setCdDepartamento(int cdDepartamento) {
		this.cdDepartamento = cdDepartamento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void cadastrarDepartamentos() {
		System.out.println("Insira departamento:");
		cdDepartamento = scan.nextInt();
		
		System.out.println("Insira nome funcionario:");
		nome = scan.next();
	}
	public void exibirDepartamento() {
		System.out.println("Depertamento:");
		System.out.println(cdDepartamento + " - " + nome);
	}

}
