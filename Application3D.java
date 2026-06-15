import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
public class Application3D {
    public static void main(String[] args) {
        SpringApplication.run(Application3D.class, args);
    }
}

// Classe DTO para receber os dados JSON do HTML
class CaixaDTO {
    private double saldo;
    private double saques;

    // Getters e Setters
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public double getSaques() { return saques; }
    public void setSaques(double saques) { this.saques = saques; }
}

// Nova classe de resposta estruturada para enviar um JSON legítimo ao HTML
class RespostaServidor {
    private String status;
    private String mensagem;

    public RespostaServidor(String status, String mensagem) {
        this.status = status;
        this.mensagem = mensagem;
    }

    // Getters são obrigatórios para o Jackson converter em JSON automaticamente
    public String getStatus() { return status; }
    public String getMensagem() { return mensagem; }
}

// Controller REST para conectar com o HTML
@RestController
@RequestMapping("/api/caixa")
@CrossOrigin(origins = "*") // Permite requisições de portas diferentes
class Caixa3DController {

    @PostMapping("/atualizar")
    public ResponseEntity<RespostaServidor> atualizarDadosDoCubo(@RequestBody CaixaDTO dados) {
        // Log do Back-end processando a transação
        System.out.println("\n--- LOG BACK-END JAVA ---");
        System.out.println("Status: Processamento de Carregamento 100%");
        System.out.println("Saldo recebido do Cubo HTML: R$ " + dados.getSaldo());
        System.out.println("Total de Saques processados: R$ " + dados.getSaques());
        System.out.println("-------------------------\n");
        
        // Cria o objeto de resposta estruturado
        RespostaServidor resposta = new RespostaServidor("Sucesso", "Dados gravados no Java de forma estável.");
        
        // Retorna com o status HTTP 200 (OK) e o cabeçalho correto de JSON (application/json)
        return ResponseEntity.ok(resposta);
    }
}
