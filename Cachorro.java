package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
import br.edu.atitus.naubert_migliavacca.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.naubert_migliavacca.zoo_digital.comportamentos.Predador;
public class Cachorro extends Mamifero implements Corredor, Predador {
    public Cachorro(String nome,int idade){super(nome,idade,"Cachorro");}
    public void emitirSom(){System.out.println(getNome()+" está latindo.");}
    public void correr(){System.out.println(getNome()+" está correndo.");}
    public void cacar(){System.out.println(getNome()+" está caçando a meia que roubou.");}
}