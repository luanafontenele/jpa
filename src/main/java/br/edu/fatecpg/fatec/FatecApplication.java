package br.edu.fatecpg.fatec;

import br.edu.fatecpg.fatec.model.Aluno;
import br.edu.fatecpg.fatec.model.ReceitasEmPromocao;
import br.edu.fatecpg.fatec.repository.AlunoRepository;
import br.edu.fatecpg.fatec.repository.ReceitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class FatecApplication implements CommandLineRunner {

	@Autowired
	private AlunoRepository alunoRepo;

	@Autowired
	private ReceitaRepository receitaRepo;

	public static void main(String[] args) {
		SpringApplication.run(FatecApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Aluno aluno1 = new Aluno("Luana", "111.222.333-01", "lua@email.com", "MAT-001");
		Aluno aluno2 = new Aluno("Ellen", "444.555.666-02", "ellen@email.com", "MAT-002");
		Aluno aluno3 = new Aluno("Eduarda", "777.888.999-03", "duda@email.com", "MAT-003");

		/*alunoRepo.save(aluno1);
		alunoRepo.save(aluno2);
		alunoRepo.save(aluno3);
		*/
		System.out.println("\n>>> LISTAGEM DE ALUNOS:");
		alunoRepo.findAll().forEach(a -> {
			System.out.println("Nome: " + a.getNome() + " | E-mail: " + a.getEmail());
		});

		System.out.println("\n>>> BUSCANDO ALUNO ID 1:");
		Optional<Aluno> buscaAluno = alunoRepo.findById(1L);
		buscaAluno.ifPresentOrElse(
				System.out::println,
				() -> System.out.println("Aluno ID 1 não localizado.")
		);

		System.out.println("\n>>> BUSCANDO POR NOME 'Luana':");
		alunoRepo.buscarPorNome("Luana").forEach(System.out::println);

		System.out.println("\n>>> REMOVENDO ALUNO ID 2...");
		if (alunoRepo.existsById(2L)) {
			alunoRepo.deleteById(2L);
		}

		System.out.println("\n>>> LISTA APÓS REMOÇÃO:");
		alunoRepo.findAll().forEach(System.out::println);

		receitaRepo.save(new ReceitasEmPromocao("Hambúrguer Artesanal", "Salgado", 38.50, true));
		receitaRepo.save(new ReceitasEmPromocao("Batata Frita", "Acompanhamento", 15.00, false));
		receitaRepo.save(new ReceitasEmPromocao("Milkshake de Morango", "Bebida", 22.00, true));
		receitaRepo.save(new ReceitasEmPromocao("Pizza Individual", "Salgado", 45.00, true));
		receitaRepo.save(new ReceitasEmPromocao("Petit Gateau", "Sobremesa", 28.00, false));

		System.out.println("\n>>> TODAS AS RECEITAS:");
		receitaRepo.findAll().forEach(System.out::println);

		System.out.println("\n>>> OFERTAS EM PROMOÇÃO:");
		List<ReceitasEmPromocao> emPromo = receitaRepo.findByEmPromocaoTrue();
		for (ReceitasEmPromocao r : emPromo) {
			System.out.println("OFERTA: " + r.getNome() + " - Preço: R$ " + r.getPreco());
		}
	}
}