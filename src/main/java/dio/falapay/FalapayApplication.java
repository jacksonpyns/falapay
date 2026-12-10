package dio.falapay;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FalapayApplication {

    /*
     O SpringBoot não injeta um chatClient automaticamente, ele tem que ser
     instruido manualmente
     */
    @Bean // Para fazer a injeção de dependência
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }

    public static void main(String[] args) {
        SpringApplication.run(FalapayApplication.class, args);
    }

}
