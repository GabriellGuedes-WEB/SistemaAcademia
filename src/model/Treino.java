package src.model;
import java.util.ArrayList;
import java.util.List;


public class Treino {


    private String nome;

    private List<Exercicio> exercicios;



    public Treino(String nome){

        this.nome = nome;

        exercicios = new ArrayList<>();

    }



    public void adicionarExercicio(Exercicio exercicio){

        exercicios.add(exercicio);

    }



    public String getNome(){

        return nome;

    }



    public List<Exercicio> getExercicios(){

        return exercicios;

    }



    public void mostrarTreino(){


        System.out.println("\nTreino: " + nome);


        exercicios.forEach(System.out::println);


    }

}