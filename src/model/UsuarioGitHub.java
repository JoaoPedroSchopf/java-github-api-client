package model;

import com.google.gson.annotations.SerializedName;

public class UsuarioGitHub {
    private String login;
    private String name;
    private String bio;
    @SerializedName("public_repos")
    private int publicRepos;

    public String getLogin() {
        return """
                Login: %s
                Name: %s
                Bio: %s
                Public Repositories: %d
                """.formatted(login, name, bio, publicRepos);
    }

}
