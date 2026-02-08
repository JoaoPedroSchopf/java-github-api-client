package services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import exception.ErroConsultaGitHubException;
import model.UsuarioGitHub;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GitHubService {
    public UsuarioGitHub buscarUsuario(String usuario)
            throws IOException, InterruptedException, ErroConsultaGitHubException {

        String endereco = "https://api.github.com/users/" + usuario;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(java.net.URI.create(endereco))
                .header("Accept", "application/vnd.github.v3+json")
                .GET()
                .build();

        HttpResponse response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        String jsonResponse = response.body().toString();

        if (response.statusCode() == 404) {
            throw new ErroConsultaGitHubException("usuario não encontrado: " + usuario);
        }

        Gson gson = new GsonBuilder().create();
        return gson.fromJson(jsonResponse, UsuarioGitHub.class);



    }
}
