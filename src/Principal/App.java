package Principal;

import java.util.*;
import Entities.Pessoa;
import Entities.Pfisica;
import Entities.Pjuridica;




public class App {

	public static void main(String[] args) {
		
		int n, funcionarios;
		String name;
		Double rendaAnual, gastosComSaude, total;
		char tipo;
		List <Pessoa> lista = new ArrayList<>();
		

		Scanner sc = new Scanner (System.in);
		
		System.out.print ("Entre o número de contribuintes: ");
		n = sc.nextInt();
		
		for (int i = 1; i<=n; i++) {
			System.out.println ("Entre os dados do "+ i +"º contribuinte");
			System.out.print("Pessoa Fisica ou Juridica (f/j) ");
			tipo = sc.next().charAt(0);
			System.out.print("Nome: ");
			sc.nextLine();
			name = sc.nextLine();
			System.out.print("Renda Anual: ");
			rendaAnual = sc.nextDouble();
			
			if (tipo == 'f') {
				System.out.print("Gastos com saúde ");
				gastosComSaude = sc.nextDouble();
				Pessoa pessoa = new Pfisica(name, rendaAnual, gastosComSaude);
				lista.add(pessoa);			
			}
			else {
				System.out.print("Número de funcionários: ");
				funcionarios = sc.nextInt();
				Pessoa pessoa = new Pjuridica(name, rendaAnual, funcionarios);
				lista.add(pessoa);
			}			
			
		}
		
		System.out.println();
		System.out.println("PAGADORES DE IMPOSTOS:");
		total = 0.0;
		for (Pessoa p : lista) {
			total = total + p.Imposto();
			System.out.println (p);
		}
		System.out.println();
		System.out.printf("TOTAL DE IMPOSTOS: $ %.2f", total);
		
		sc.close();

	}

}
