package dio.falapay;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPENAI_API_KEY", matches = ".+")
public class OpenAiTranscriptionModelIT {
//    @Autowired
//    OpenAiAudioTranscriptionModel openAiAudioTranscriptionModel;
//
//    // Metodo para percorrer uma lista procurando todos as palavras chaves valores que foram acrescentadas na autowired (.promperties)
//    @ParameterizedTest
//    @CsvSource({ // Aqui seria passado os nomes dos arquivos em audio para teste do projeto
//            ""
//    })
//    public void should_containExpectedKeywords_when_audioFilesAreProcessed(String fileName, String expectedKeyword) {
//        var recording = new ClassPathResource("audio/" + fileName); // Aqui é pra procurar os audio dentro da pasta especificada, no caso "audio"
//
//        var response = openAiAudioTranscriptionModel.call(recording); // Aqui seria passado o audio
//
//        assertThat(response).contains(expectedKeyword);
//        System.out.println(response);
//    }
}
