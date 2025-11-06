package dio.springboot;

import com.google.gson.Gson;
import dio.springboot.ConversorJson;
import dio.springboot.ViaCepResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PrimeirosPassosApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrimeirosPassosApplication.class, args);
	}

	@Bean
	public CommandLineRunner run(ConversorJson conversor) throws Exception {
		return args -> {
			String json = "{\"cep\": \"01001-000\",\"logradouro\": \"Praça da Sé\",\"localidade\": \"São Paulo\"}";
			ViaCepResponse response = conversor.converter(json);
			System.out.println("Dados do CEP: " + response);

			/*
			 * Calculadora calculadora = new Calculadora();
			 * System.out.println("O resultado é " + calculadora.somar(2, 7));
			 * 
			 * Agora com a componet quem gerencia é o Bean do Spring, sem precisar
			 * instanciar/criar um objeto e chamar no sysout
			 * 
			 */

		};
	}

	/*
	 * @Bean
	 * public Gson gson() {
	 * return new Gson();
	 * }
	 * 
	 * essa parte ja foi migrada para a classe Bens criada
	 * 
	 */

}
