package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		List<Usuario> lista = new ArrayList<Usuario>();
		
		byte op = 0;
		while (op != 5) {
			
			System.out.println("Escolha uma das opções oferecidas. \n");
			
			System.out.println("1. Cadastrar usuário;");
			System.out.println("2. Editar usuário;");
			System.out.println("3. Listar usuário;");
			System.out.println("4. Remover usuário;");
			System.out.println("5. Sair.");
			
			op = sc.nextByte();
		
			switch (op) {
			
			case 1:
			//cadastrar usuario
				System.out.println("Digite 1 para cadastrar aluno e 2 para cadastrar professor.");
				int cadastro = sc.nextInt();
				
				if (cadastro == 1) {
					Aluno a = new Aluno();
						
					System.out.println("Digite o nome: ");
					String nome = sc.next();
					
    					while (nome.trim().isEmpty()) {

    					System.out.println("Nome inválido! Digite novamente: ");
    					nome = sc.nextLine();
    					
    					}
					
					a.setNome(nome);
						
					System.out.println("Digite o CPF: ");
					long cpf = sc.nextLong();
					a.setCpf(cpf);
					
    					boolean existeCpf = false;
    
                    	for (Usuario u : lista) {
                    	    if (u.getCpf() == cpf) {
                    	        existeCpf = true;
                    	        break;
                    	    }
                    	}
                    	
                    	if (existeCpf) {
                    	    System.out.println("CPF já cadastrado! Cadastro cancelado.");
                    	    break;
                    	}
						
					System.out.println("Digite a data de nascimento (No formato dd/MM/yyyy): ");
					String dataNascimento = sc.next();
					
    				    while (dataNascimento.trim().isEmpty() || !dataNascimento.matches("\\d{2}/\\d{2}/\\d{4}")) {
    
                   	    System.out.println("Data inválida! Use o formato dd/MM/yyyy:");
                   	    dataNascimento = sc.next();
               	        }
           	
					a.setDataNascimento(dataNascimento);
						
					System.out.println("Digite o CRE: ");
					double cre = sc.nextDouble();
					
						while (cre > 100 || cre < 0) {
							System.out.println("CRE não pode ser maior que 100 ou menor que 0! Tente novamente: ");
							cre = sc.nextDouble();
						}
						
					a.setCre(cre);
						
					System.out.println("Digite a matrícula: ");
					long matricula = sc.nextLong();
					a.setMatricula(matricula);
					
						boolean existeMatricula = false;
					    
						for (Usuario u : lista) {

						    if (u instanceof Aluno) {
						        Aluno aluno = (Aluno) u;

						        if (aluno.getMatricula() == matricula) {
						            existeMatricula = true;
						            break;
						        }
						    }
						}
	                	
	                	if (existeMatricula) {
	                	    System.out.println("Matricula já existe! Cadastro cancelado.");
	                	    break;
	                	}
						
					lista.add(a);
					
					System.out.println("Aluno cadastrado!");
						
				} else if (cadastro == 2) {
					Professor p = new Professor();
						
					System.out.println("Digite o nome: ");
					String nome = sc.next();
					
						while (nome.trim().isEmpty()) {

    					System.out.println("Nome inválido! Digite novamente: ");
    					nome = sc.nextLine();
    					
    					}
    					
					p.setNome(nome);
						
					System.out.println("Digite o CPF: ");
					long cpf = sc.nextLong();
					p.setCpf(cpf);
					
					boolean existe = false;
    
                    	for (Usuario u : lista) {
                    	    if (u.getCpf() == cpf) {
                    	        existe = true;
                    	        break;
                    	    }
                    	}
                    	
                    	if (existe) {
                    	    System.out.println("CPF já cadastrado! Cadastro cancelado.");
                    	    break;
                    	}
						
					System.out.println("Digite a data de nascimento (No formato dd/MM/yyyy): ");
					String dataNascimento = sc.next();
					
					    while (dataNascimento.trim().isEmpty() || !dataNascimento.matches("\\d{2}/\\d{2}/\\d{4}")) {
    
                   	    System.out.println("Data inválida! Use o formato dd/MM/yyyy:");
                   	    dataNascimento = sc.next();
                   	    
               	        }
               	        
					p.setDataNascimento(dataNascimento);
						
					System.out.println("Digite o SIAP: ");
					long siap = sc.nextLong();
					p.setSiap(siap);
					
						boolean existeSiap = false;
					    
						for (Usuario u : lista) {

						    if (u instanceof Professor) {
						        Professor professor = (Professor) u;

						        if (professor.getSiap() == siap) {
						            existeSiap = true;
						            break;
						        }
						    }
						}
	                	
	                	if (existeSiap) {
	                	    System.out.println("SIAP já existe! Cadastro cancelado.");
	                	    break;
	                	}
						
					System.out.println("Digite a carga horária: ");
					int cargaHoraria = sc.nextInt();
					p.setCargaHoraria(cargaHoraria);
						
					lista.add(p);
					
					System.out.println("Professor cadastrado!");
						
				} else {
				    System.out.println("Opção inválida!");
				}
					
				break;
					
			case 2:
			//editar usuario
				
				if (lista.size() == 0) {
					System.out.println("Nenhum usuário encontrado.");
					break;
				}
				
				for (int i = 0; i < lista.size(); i++) {
					System.out.println(i + " - " + lista.get(i));
				}
				
				System.out.println("Escolha um usuário: ");
				int usuarioEditar = sc.nextInt();
				
				if (usuarioEditar >= 0 && usuarioEditar < lista.size()) {
					
					Usuario u = lista.get(usuarioEditar);
					
					System.out.println("Novo nome: ");
					String nome = sc.next();
					u.setNome(nome);
					
					System.out.println("Novo CPF: ");
					long cpf = sc.nextLong();
					u.setCpf(cpf);
					
					System.out.println("Nova data: ");
					String dataNascimento = sc.next();
					u.setDataNascimento(dataNascimento);
					
					if (u instanceof Aluno) {
						Aluno a = (Aluno) u;
						
						System.out.println("Nova matrícula: ");
						long matricula = sc.nextLong();
						a.setMatricula(matricula);
						
						System.out.println("Nova CRE: ");
						double cre = sc.nextDouble();
						a.setCre(cre);
	
						System.out.println("Aluno editado!");
						
					} else if (u instanceof Professor) {
						Professor p = (Professor) u;
						
						System.out.println("Novo SIAP: ");
						long siap = sc.nextLong();
						p.setSiap(siap);
						
						System.out.println("Nova carga horária: ");
						int cargaHoraria = sc.nextInt();
						p.setCargaHoraria(cargaHoraria);
						
						System.out.println("Professor editado!");
						
						break;
					}
					
				} else {
					System.out.println("Opção inválida!");
				}
				
				break;
			
			case 3:
			//listar usuarios
				
				if (lista.size() == 0) {
					System.out.println("Nenhum usuário encontrado.");
				} else {
					for (int i = 0; i < lista.size(); i++) {
						System.out.println(i + " - " + lista.get(i));
					}
				}
				
				break;
				
			case 4:
			//remover usuario
				
				if (lista.size() == 0) {
					System.out.println("Nenhum usuário encontrado.");
					break;
				}
				
				for (int i = 0; i < lista.size(); i++) {
					System.out.println(i + " - " + lista.get(i));
				}
				
				System.out.println("Escolha um usuário: ");
				int usuarioRemover = sc.nextInt();
				
				if (usuarioRemover >= 0 && usuarioRemover < lista.size()) {
					lista.remove(usuarioRemover);
					System.out.println("Usuário removido!");
				} else {
					System.out.println("Opção inválida!");
				}
				
				break;
				
			case 5:
			//sair
				
				System.out.println("Programa encerrado!");
				
				break;
				
			default:
				
				System.out.println("Opção Inválida");
				
			}//fechamento do switch
		
		} //fechamento do while
		
		sc.close();
		
	}//fechamento do main
	
}//fechamento da classe