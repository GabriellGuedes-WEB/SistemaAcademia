package src.service;
import java.util.List;

import src.model.Aluno;



public class AnaliseAcademia {



    public static void listarHipertrofia(
            List<Aluno> alunos
    ){


        System.out.println("\nAlunos de Hipertrofia:");



        alunos.stream()

        .filter(
            aluno ->
            aluno.getObjetivo()
            .equalsIgnoreCase("Hipertrofia")
        )

        .forEach(System.out::println);


    }





    public static double calcularMediaPeso(
            List<Aluno> alunos
    ){


        return alunos.stream()

        .mapToDouble(
            Aluno::getPeso
        )

        .average()

        .orElse(0);


    }







    public static Aluno alunoMaisPesado(
            List<Aluno> alunos
    ){


        return alunos.stream()

        .max(
            (a,b) ->
            Double.compare(
                a.getPeso(),
                b.getPeso()
            )
        )

        .orElse(null);


    }



}