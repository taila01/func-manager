package sistema_gerenciamentofun;

import java.util.Scanner;

public class Cargos {
	Scanner scan = new Scanner(System.in);

	private int codCargos;
	private String nome;
	public int getCodCargos() {
		return codCargos;
	}
	public void setCodCargos(int codCargos) {
		this.codCargos = codCargos;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void cadastrarCargos(){
	System.out.println("Inserir codigo cargo:");
	codCargos = scan.nextInt();
	
	System.out.println("Inserir nome cargo:");
	nome = scan.next();
		
	}
	public void exibirCargos() {
		System.out.println("Cargos:");
		System.out.println(codCargos +" - "+ nome);
	}
	

}
