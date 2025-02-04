package sistema_gerenciamentofun;
import java.util.Scanner;

public class Funcionarios {
	Scanner scan = new Scanner(System.in);
	private String nome;
	private int cpf;
	private String dtNascimento;
	private double salario;
	private int ano;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getCpf() {
		return cpf;
	}
	public void setCpf(int cpf) {
		this.cpf = cpf;
	}
	public String getDtNascimento() {
		return dtNascimento;
	}
	public void setDtNascimento(String dtNascimento) {
		this.dtNascimento = dtNascimento;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}

	public void cadastrarFuncionario(){
		System.out.println("Insira o nome do funcionario: ");
		nome = scan.nextLine();
		
		System.out.println("Insira o cpf do funcionario: ");
		cpf = scan.nextInt();
		
		System.out.println("Insira a data nascimento do funcionario: ");
		dtNascimento = scan.next();
		
		System.out.println("Insira o salario do funcionario: ");
		salario = scan.nextDouble();
		
		System.out.println("Insira o ano do funcionario: ");
		ano = scan.nextInt();
		
		return;
	
	}
	 public void exibirFuncionarios() {
		 System.out.println("Nome:"+ nome);
		 System.out.println("CPF:"+ cpf);
		 System.out.println("Data Nascimento:"+ dtNascimento);
		 System.out.println("Salario:"+ salario);
		 System.out.println("Ano:"+ ano);
	 }
	
	

}
