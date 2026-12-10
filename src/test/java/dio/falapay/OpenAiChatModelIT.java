package dio.falapay;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.ai.openai.api.ResponseFormat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiChatModelIT {

    // Aqui já está tudo que foi passado abaixo, pois já esta tudo no application.properties
//    @Autowired
//    OpenAiChatModel chatModel;

    /*
      Aqui ele tenta trazer algumas propriedades de bibliotecas do próprio OpenAi
     e do applications.properties para instanciar essa classe abaixo:
     */
    @Autowired
    OpenAiApi openAiApi;

    // Quero verificar se vou receber uma resposta quando receber o chatModel
    @Test
    void should_receiveResponse_when_chatModelIsCalled() {
        var options = OpenAiChatOptions.builder()
                .model("gpt-4o-mini")
                .temperature(0.8) // O quanto ele pode variar ou criar coisas novas através do prompt passado
                .responseFormat(ResponseFormat.builder().type(ResponseFormat.Type.TEXT).build())
                .build();

        var chatModel = OpenAiChatModel.builder()
                .openAiApi(openAiApi)
                .defaultOptions(options)
                .build();

        // Aqui é onde o prompt será passado
        var response = chatModel.call("Gere um registro de budgeting, com descrição de gasto, valor em reias e local");

        assertThat(response).isNotEmpty();
        System.out.println(response);
    }
}
