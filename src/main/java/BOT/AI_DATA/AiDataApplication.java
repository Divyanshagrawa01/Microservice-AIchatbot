package BOT.AI_DATA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AiDataApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiDataApplication.class, args);
	}

}
