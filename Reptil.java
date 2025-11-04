package br.edu.atitus.naubert_migliavacca.zoo_digital.animais;
public abstract class Reptil extends Animal {
    public Reptil(String nome,int idade,String especie){super(nome,idade,especie);}
    public void trocarPele(){System.out.println(getNome()+" está trocando de pele.");}
}