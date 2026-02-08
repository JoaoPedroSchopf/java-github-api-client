import exception.ErroConsultaGitHubException;
import model.UsuarioGitHub;
import services.GitHubService;

import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        GitHubService gitHubService = new GitHubService();

        System.out.println("Digite o nome do usuário do GitHub:");
        String usuario = scanner.nextLine();

        try{
            UsuarioGitHub usuarioGitHub = gitHubService.buscarUsuario(usuario);
            System.out.println(usuarioGitHub.getLogin());
        }catch (ErroConsultaGitHubException e){
            System.out.println("Ocorreu um erro ao consultar o usuário: ");
            System.out.println(e.getMessage());
        }catch(IOException e){
            System.out.println("Ocorreu um erro");
            System.out.println(e.getMessage());
        }catch (InterruptedException e){
            System.out.println("A consulta foi interrompida");
            System.out.println(e.getMessage());
        }catch (IllegalArgumentException e){
            System.out.println("O endereço da consulta é inválido");
            System.out.println(e.getMessage());
        }
    }
}
