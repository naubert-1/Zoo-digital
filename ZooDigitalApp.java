package br.edu.atitus.naubert_migliavacca.zoo_digital.app;

import br.edu.atitus.naubert_migliavacca.zoo_digital.animais.*;
import br.edu.atitus.naubert_migliavacca.zoo_digital.comportamentos.*;
import java.util.*;

public class ZooDigitalApp {
    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    cadastrarAnimal();
                    break;
                case 2:
                    listarTodosAnimais();
                    break;
                case 3:
                    listarCorredores();
                    break;
                case 4:
                    listarNadadores();
                    break;
                case 5:
                    listarVoadores();
                    break;
                case 6:
                    listarPredadores();
                    break;
                case 7:
                    exibirTotalAnimais();
                    break;
                case 0:
                    System.out.println("\nEncerrando o Zoo Digital...");
                    break;
                default:
                    System.out.println("\nOpção inválida! Por favor, tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n=== MENU DO ZOO DIGITAL ===");
        System.out.println("1. Cadastrar Animal");
        System.out.println("2. Listar Todos os Animais");
        System.out.println("3. Listar Animais Corredores");
        System.out.println("4. Listar Animais Nadadores");
        System.out.println("5. Listar Animais Voadores");
        System.out.println("6. Listar Animais Predadores");
        System.out.println("7. Exibir Total de Animais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarAnimal() {
        System.out.println("\n=== CADASTRO DE ANIMAL ===");
        System.out.println("Tipos disponíveis:");
        System.out.println("1. Cachorro   2. Pinguim    3. Leão      4. Lontra");
        System.out.println("5. Águia      6. Avestruz   7. Tubarão   8. Peixe-voador");
        System.out.println("9. Cobra     10. Jacaré    11. Tartaruga 12. Lagarto");
        
        System.out.print("\nEscolha o tipo (1-12): ");
        int tipo = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer

        System.out.print("Nome do animal: ");
        String nome = scanner.nextLine();
        
        System.out.print("Idade do animal: ");
        int idade = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer

        Animal animal = null;
        switch (tipo) {
            case 1:
                animal = new Cachorro(nome, idade);
                break;
            case 2:
                animal = new Pinguim(nome, idade);
                break;
            case 3:
                animal = new Leao(nome, idade);
                break;
            case 4:
                animal = new Lontra(nome, idade);
                break;
            case 5:
                animal = new Aguia(nome, idade);
                break;
            case 6:
                animal = new Avestruz(nome, idade);
                break;
            case 7:
                animal = new Tubarao(nome, idade);
                break;
            case 8:
                animal = new PeixeVoador(nome, idade);
                break;
            case 9:
                animal = new Cobra(nome, idade);
                break;
            case 10:
                animal = new Jacare(nome, idade);
                break;
            case 11:
                animal = new Tartaruga(nome, idade);
                break;
            case 12:
                animal = new Lagarto(nome, idade);
                break;
        }

        if (animal != null) {
            animais.add(animal);
            System.out.println("\nAnimal cadastrado com sucesso!");
            System.out.println("Nome: " + animal.getNome());
            System.out.println("Espécie: " + animal.getEspecie());
            System.out.println("Idade: " + animal.getIdade() + " anos");
        } else {
            System.out.println("\nTipo de animal inválido! Por favor, escolha um número entre 1 e 12.");
        }
    }

    private static void listarTodosAnimais() {
        System.out.println("\n=== TODOS OS ANIMAIS ===");
        if (animais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }

        for (Animal animal : animais) {
            exibirInformacoesAnimal(animal);
            animal.emitirSom();
            animal.comer();
            System.out.println();
        }
    }

    private static void listarCorredores() {
        System.out.println("\n=== ANIMAIS CORREDORES ===");
        boolean encontrou = false;
        
        for (Animal animal : animais) {
            if (animal instanceof Corredor) {
                exibirInformacoesAnimal(animal);
                ((Corredor) animal).correr();
                System.out.println();
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum animal corredor cadastrado.");
        }
    }

    private static void listarNadadores() {
        System.out.println("\n=== ANIMAIS NADADORES ===");
        boolean encontrou = false;
        
        for (Animal animal : animais) {
            if (animal instanceof Nadador) {
                exibirInformacoesAnimal(animal);
                ((Nadador) animal).nadar();
                System.out.println();
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum animal nadador cadastrado.");
        }
    }

    private static void listarVoadores() {
        System.out.println("\n=== ANIMAIS VOADORES ===");
        boolean encontrou = false;
        
        for (Animal animal : animais) {
            if (animal instanceof Voador) {
                exibirInformacoesAnimal(animal);
                ((Voador) animal).voar();
                System.out.println();
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum animal voador cadastrado.");
        }
    }

    private static void listarPredadores() {
        System.out.println("\n=== ANIMAIS PREDADORES ===");
        boolean encontrou = false;
        
        for (Animal animal : animais) {
            if (animal instanceof Predador) {
                exibirInformacoesAnimal(animal);
                ((Predador) animal).cacar();
                System.out.println();
                encontrou = true;
            }
        }
        
        if (!encontrou) {
            System.out.println("Nenhum animal predador cadastrado.");
        }
    }

    private static void exibirTotalAnimais() {
        System.out.println("\n=== TOTAL DE ANIMAIS ===");
        System.out.println("Total de animais no zoológico: " + Animal.getContador());
    }

    private static void exibirInformacoesAnimal(Animal animal) {
        System.out.println("Nome: " + animal.getNome());
        System.out.println("Espécie: " + animal.getEspecie());
        System.out.println("Idade: " + animal.getIdade() + " anos");
    }
}