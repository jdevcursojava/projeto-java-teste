package m12_lista_collection;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainOrdernacaoList {

	public static void main(String[] args) {

		
		/*List<String> alunos = new ArrayList<String>();
		alunos.add("Maria");
		alunos.add("José");
		alunos.add("Alex");
		alunos.add("Paulo");
		
		Collections.sort(alunos);
		
		System.out.println(alunos);*/
		
		
		List<Aluno> alunos = new ArrayList<Aluno>();
		
		alunos.add(new Aluno("Maria", 20));/*3*/
		alunos.add(new Aluno("Alex", 10));
		alunos.add(new Aluno("Xico", 5));
		alunos.add(new Aluno("Zilda", 39));
		alunos.add(new Aluno("Maria", 90));/*2*/
		alunos.add(new Aluno("José", 50));
		
		alunos.sort(Comparator.comparing(Aluno::getNome)
				              .thenComparing(Aluno::getIdade)
				   ); 
		
		for (Aluno aluno : alunos) {
			System.out.println("Nome: " + aluno.getNome());
			System.out.println("Idade: " + aluno.getIdade());
			System.out.println("--------------------------------------");
		}
		
	}

}
