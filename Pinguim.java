package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
import br.edu.atitus.naubert_migliavacca.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.naubert_migliavacca.zoo_digital.comportamentos.Predador;
public class Pinguim extends Ave implements Nadador, Predador {
    public Pinguim(String nome,int idade){super(nome,idade,"Pinguim");}
    public void emitirSom(){System.out.println(getNome()+" está grasnando.");}
    public void nadar(){System.out.println(getNome()+" está nadando.");}
    public void cacar(){System.out.println(getNome()+" está caçando Krill no gelo.");}
}