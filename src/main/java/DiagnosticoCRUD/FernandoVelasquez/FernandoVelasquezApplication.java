package DiagnosticoCRUD.FernandoVelasquez;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FernandoVelasquezApplication {

	public static void main(String[] args) {

		//Creo el objeto para que el .env sea reconocido
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry ->
				System.setProperty(entry.getKey(), entry.getValue()));

		SpringApplication.run(FernandoVelasquezApplication.class, args);
	}

}
