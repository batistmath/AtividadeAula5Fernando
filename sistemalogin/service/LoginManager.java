package sistemalogin.service;

import sistemalogin.model.Usuario;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class LoginManager {
    private static LoginManager instancia;
    
    private Usuario usuarioLogado;
    private Map<String, String> bancoDeDadosSimulado;

    private LoginManager() {
        bancoDeDadosSimulado = new HashMap<>();
        bancoDeDadosSimulado.put("admin", "12345");
    }

    public static LoginManager getInstancia() {
        if (instancia == null) {
            instancia = new LoginManager();
        }
        return instancia;
    }

    public String gerarCaptcha() {
        String caracteres = "0123456789!@#$%&*+?";
        StringBuilder captcha = new StringBuilder();
        Random rnd = new Random();
        
        for (int i = 0; i < 6; i++) {
            int index = rnd.nextInt(caracteres.length());
            captcha.append(caracteres.charAt(index));
        }
        return captcha.toString();
    }

    public boolean autenticar(String nome, String senha, String captchaEsperado, String captchaDigitado) {
        if (!captchaEsperado.equals(captchaDigitado)) {
            System.out.println("Erro: Verificação de bot falhou. Código incorreto.");
            return false;
        }

        if (bancoDeDadosSimulado.containsKey(nome) && bancoDeDadosSimulado.get(nome).equals(senha)) {
            this.usuarioLogado = new Usuario(nome, senha);
            System.out.println("Login realizado com sucesso! Bem-vindo, " + nome + ".");
            return true;
        }

        System.out.println("Erro: Usuário ou senha incorretos.");
        return false;
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public void fazerLogout() {
        this.usuarioLogado = null;
        System.out.println("Logout realizado com sucesso.");
    }
}