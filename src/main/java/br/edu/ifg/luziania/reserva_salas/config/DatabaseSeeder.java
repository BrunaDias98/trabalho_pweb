package br.edu.ifg.luziania.reserva_salas.config;

import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        // Mapeamento seguro das senhas institucionais originais por matrícula
        Map<String, String> senhasOriginais = new HashMap<>();
        senhasOriginais.put("10001", "v7Wz2pL9m");
        senhasOriginais.put("10002", "k3Xn8rB1j");
        senhasOriginais.put("10003", "p9Mv4tQ2z");
        senhasOriginais.put("10004", "r5Bw7hK0x");
        senhasOriginais.put("20001", "z2Tq9vN4p");
        senhasOriginais.put("20002", "m8Lx3jR7f");
        senhasOriginais.put("20003", "b4Kw1mS9d");
        senhasOriginais.put("20004", "n1Vh6cG3y");
        senhasOriginais.put("20005", "FnL_77bGh");
        senhasOriginais.put("2023101001", "g7Fp2dT5k");
        senhasOriginais.put("2023101002", "q9Jr4zW1s");
        senhasOriginais.put("2023101003", "CFe_456pQ");
        senhasOriginais.put("2023101004", "DMa_852rT");
        senhasOriginais.put("2023101005", "ESa_357uI");
        senhasOriginais.put("2024101006", "FCo_951vO");

        for (Map.Entry<String, String> entry : senhasOriginais.entrySet()) {
            usuarioRepository.findByMatricula(entry.getKey()).ifPresent(usuario -> {
                // Se a senha ainda for o marcador do SQL, gera o hash real e salva
                if ("RESTRITO".equals(usuario.getSenha())) {
                    String hashSeguro = BCrypt.hashpw(entry.getValue(), BCrypt.gensalt());
                    usuario.setSenha(hashSeguro);
                    usuarioRepository.save(usuario);
                }
            });
        }
        System.out.println(">>> [SEGURANÇA] Banco H2 populado com hashes BCrypt gerados nativamente!");
    }
}
