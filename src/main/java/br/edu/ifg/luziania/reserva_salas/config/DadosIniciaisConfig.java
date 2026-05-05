package br.edu.ifg.luziania.reserva_salas.config;

import br.edu.ifg.luziania.reserva_salas.model.entity.Sala;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.SalaRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciaisConfig {

    @Bean
    CommandLineRunner inicializarBanco(UsuarioRepository usuarioRepo, SalaRepository salaRepo) {
        return args -> {
            // 1. Cadastrar Usuários de Teste
            if (usuarioRepo.count() == 0) {
                Usuario admin = new Usuario();
                admin.setNome("Coordenador Geral");
                admin.setEmail("admin@ifg.edu.br");
                admin.setSenha("123");
                admin.setPerfil("ADMIN");
                usuarioRepo.save(admin);

                Usuario aluno = new Usuario();
                aluno.setNome("João Aluno");
                aluno.setEmail("aluno@ifg.edu.br");
                aluno.setSenha("123");
                aluno.setPerfil("ALUNO");
                usuarioRepo.save(aluno);

                // ADICIONANDO O PROFESSOR
                Usuario professor = new Usuario();
                professor.setNome("Dr. Newton Professor");
                professor.setEmail("professor@ifg.edu.br");
                professor.setSenha("123");
                professor.setPerfil("PROFESSOR");
                usuarioRepo.save(professor);
            }

            // 2. Cadastrar Salas de Teste (Definindo a destinação)
            if (salaRepo.count() == 0) {
                Sala lab1 = new Sala();
                lab1.setNome("420 - Laboratório de Informática");
                lab1.setCapacidade(40);
                lab1.setLocalizacao("Bloco A - Superior");
                lab1.setDestinadoA("PROFESSOR"); // Aparece para Aluno e Professor
                salaRepo.save(lab1);

                Sala lab2 = new Sala();
                lab2.setNome("510 - Laboratório de Redes");
                lab2.setCapacidade(25);
                lab2.setLocalizacao("Bloco B - Térreo");
                lab2.setDestinadoA("PROFESSOR"); // Só o Professor verá
                salaRepo.save(lab2);

                Sala audit = new Sala();
                audit.setNome("1 - Auditório Central");
                audit.setCapacidade(100);
                audit.setLocalizacao("Bloco Administrativo");
                audit.setDestinadoA("AMBOS"); // Só o Aluno verá
                salaRepo.save(audit);
            }
            Sala estudo = new Sala();
            estudo.setNome("10 - Sala de Estudo");
            estudo.setCapacidade(10);
            estudo.setLocalizacao("Bloco Administrativo");
            estudo.setDestinadoA("ALUNO"); // Só o Aluno verá
            salaRepo.save(estudo);

            System.out.println(">>> Banco de dados inicializado com ADMIN, ALUNO e PROFESSOR!");
        };
    }
}