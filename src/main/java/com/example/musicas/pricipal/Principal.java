package com.example.musicas.pricipal;

import com.example.musicas.artista.Artista;
import com.example.musicas.repository.ArtistaRepository;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);

    private ArtistaRepository repository;

    public Principal(ArtistaRepository repository){
        this.repository = repository;
    }

    public void menu(){
        int opcao = -1;
        while(opcao != 0){
            var menu = """
                    
                    Bem vindo ao banco dos artistas
                    
                    1 - Cadastrar artista   
                    
                    0 - Sair
                    
                    """;

            System.out.println(menu);

            opcao = leitura.nextInt();

            switch (opcao){
                case 0:
                    break;
                case 1:
                    cadastraArtista();
                    break;
            }
        }
    }

    private void cadastraArtista() {


        System.out.println("Digite o nome da série para busca");
        var nomeSerie = leitura.nextLine();

        Artista artista = new Artista(nomeSerie);

        try{
            repository.save(artista);
            System.out.println("Artista salvo");
        } catch (Exception e){
            System.out.println("Erro: " + e);
        }

    }

}
