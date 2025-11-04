package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
public abstract class Mamifero extends Animal {
    public Mamifero(String nome,int idade,String especie){super(nome,idade,especie);}
    public void amamentar(){System.out.println(getNome()+" está amamentando.");}
}