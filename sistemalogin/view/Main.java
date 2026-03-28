package sistemalogin.view;

import sistemalogin.service.LoginManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        LoginManager loginSistema = LoginManager.getInstancia();

        System.out.println("=== SISTEMA DE LOGIN ===");
        System.out.print("Usuário: ");
        String usuario = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        String captchaGerado = loginSistema.gerarCaptcha();
        System.out.println("\n[VERIFICAÇÃO DE SEGURANÇA]");
        System.out.println("Para provar que não é um bot, digite o seguinte código: " + captchaGerado);
        System.out.print("Código: ");
        String captchaDigitado = scanner.nextLine();

        System.out.println("\nProcessando...");
        
        boolean logado = loginSistema.autenticar(usuario, senha, captchaGerado, captchaDigitado);

        if (logado) {
            LoginManager mesmaInstancia = LoginManager.getInstancia();
            System.out.println("Usuário logado no Singleton: " + mesmaInstancia.getUsuarioLogado().getNome());
        }

        scanner.close();
    }
}