package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import src.model.Aluno;
import src.model.Treino;
import src.model.Exercicio;
import src.service.AnaliseAcademia;



public class Main {


    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        List<Aluno> alunos = new ArrayList<>();


        int opcao;



        do {


            System.out.println("\n===== SISTEMA ACADEMIA =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Criar treino");
            System.out.println("4 - Análise de desempenho");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");


            opcao = scanner.nextInt();


            scanner.nextLine();



            switch(opcao){



                case 1:


                    System.out.println("\n--- Cadastro de aluno ---");


                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();


                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();


                    System.out.print("Peso: ");
                    double peso = scanner.nextDouble();


                    System.out.print("Altura: ");
                    double altura = scanner.nextDouble();


                    scanner.nextLine();


                    System.out.print("Objetivo: ");
                    String objetivo = scanner.nextLine();



                    Aluno aluno = new Aluno(
                            nome,
                            idade,
                            peso,
                            altura,
                            objetivo
                    );


                    alunos.add(aluno);



                    System.out.println(
                            "Aluno cadastrado com sucesso!"
                    );


                    break;




                case 2:


                    System.out.println("\n--- Alunos cadastrados ---");


                    if(alunos.isEmpty()){

                        System.out.println(
                                "Nenhum aluno cadastrado."
                        );

                    }else{


                        alunos.forEach(System.out::println);


                    }


                    break;




                case 3:


                    if(alunos.isEmpty()){


                        System.out.println(
                                "Cadastre um aluno primeiro."
                        );


                        break;

                    }



                    System.out.println(
                            "\nEscolha o aluno:"
                    );


                    for(int i = 0; i < alunos.size(); i++){


                        System.out.println(
                                i + " - " +
                                alunos.get(i).getNome()
                        );

                    }



                    int escolhaAluno =
                            scanner.nextInt();


                    scanner.nextLine();




                    System.out.print(
                            "Nome do treino: "
                    );


                    String nomeTreino =
                            scanner.nextLine();



                    Treino treino =
                            new Treino(nomeTreino);




                    System.out.print(
                            "Nome do exercício: "
                    );


                    String exercicio =
                            scanner.nextLine();



                    System.out.print(
                            "Quantidade de séries: "
                    );


                    int series =
                            scanner.nextInt();



                    System.out.print(
                            "Repetições: "
                    );


                    int repeticoes =
                            scanner.nextInt();



                    treino.adicionarExercicio(
                            new Exercicio(
                                    exercicio,
                                    series,
                                    repeticoes
                            )
                    );



                    alunos.get(escolhaAluno)
                            .adicionarTreino(treino);



                    System.out.println(
                            "Treino criado!"
                    );


                    break;





                case 4:


                    System.out.println(
                            "\n--- Análise ---"
                    );



                    AnaliseAcademia
                            .listarHipertrofia(alunos);



                    System.out.println(
                            "\nMédia de peso: "
                            +
                            AnaliseAcademia
                            .calcularMediaPeso(alunos)
                    );



                    System.out.println(
                            "\nAluno mais pesado:"
                    );


                    System.out.println(
                            AnaliseAcademia
                            .alunoMaisPesado(alunos)
                    );


                    break;





                case 0:


                    System.out.println(
                            "Encerrando sistema..."
                    );


                    break;




                default:


                    System.out.println(
                            "Opção inválida!"
                    );


            }



        }while(opcao != 0);



        scanner.close();


    }

}