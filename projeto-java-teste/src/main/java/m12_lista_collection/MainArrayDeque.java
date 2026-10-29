package m12_lista_collection;

import java.util.ArrayDeque;

public class MainArrayDeque {
	
	public static void main(String[] args) {
		
		
		ArrayDeque<Aluno> alunos = new ArrayDeque<Aluno>();
		
		/*addFirst Adicona como primeito elemeneto*/
		alunos.addFirst(new Aluno("Maria", 20));
		alunos.addFirst(new Aluno("Alex", 10));
		alunos.addFirst(new Aluno("Xico", 5));
		alunos.addFirst(new Aluno("Zilda", 39));
		
		/*addFirst O ultimo sempre será o primeiro*/
		alunos.addFirst(new Aluno("Paula", 90));
		alunos.addFirst(new Aluno("Egidio", 5));
		
		/*addLast Coloca o Final */
		alunos.addLast(new Aluno("José", 50));
		
		for (Aluno aluno : alunos) {
			System.out.println("Nome: " + aluno.getNome());
		}
		
		
		System.out.println("----------------------------------------------------");
		
		alunos.removeFirst();/*remove o primeiro elemento*/
		alunos.removeLast();/*remove o ultimo elemento*/
		
		for (Aluno aluno : alunos) {
			System.out.println("Nome: " + aluno.getNome());
		}
		
		
		System.out.println("Primeiro elemento: " + alunos.getFirst().getNome());
		System.out.println("Ultimo elemento: " + alunos.getLast().getNome());
		
	}

}
