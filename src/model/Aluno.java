package src.model;
import java.util.ArrayList;
import java.util.List;


public class Aluno extends Pessoa {


    private double peso;
    private double altura;
    private String objetivo;


    private List<Treino> treinos;


    public Aluno(
            String nome,
            int idade,
            double peso,
            double altura,
            String objetivo
    ){

        super(nome, idade);

        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;

        this.treinos = new ArrayList<>();

    }



    public double getPeso(){

        return peso;

    }


    public String getObjetivo(){

        return objetivo;

    }



    public List<Treino> getTreinos(){

        return treinos;

    }



    public void adicionarTreino(Treino treino){

        treinos.add(treino);

    }



    @Override
    public String toString(){

        return 
        "Aluno: " + getNome() +
        " | Peso: " + peso +
        "kg | Objetivo: " + objetivo;

    }


}