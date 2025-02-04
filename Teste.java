package sistema_gerenciamentofun;

import java.util.Scanner;

public class Teste {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Departamentos departamento = new Departamentos();
		Funcionarios funcionario = new Funcionarios();
		Cargos cargo = new Cargos();
		
		int num;
		num = scan.nextInt();
		switch (num) {
		case 1:
			funcionario.cadastrarFuncionario();
			funcionario.exibirFuncionarios();	
		break;
		
		case 2:
			departamento.cadastrarDepartamentos();
			departamento.exibirDepartamento();
		break;
		
		case 3:
			cargo.cadastrarCargos();
			cargo.exibirCargos();
		break;
			
		}
	

	}

}
