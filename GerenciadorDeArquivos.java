import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import geradorBasePratica1.Commit;

public class GerenciadorDeArquivos {
    // 1 - Le um json e retorna um array de objeto do tipo Commits. (testandando biblioteca externa Gson)
    public static Commit[] carregar(String caminhoArquivo){
        Gson gson= new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").create();

        try (FileReader reader = new FileReader(caminhoArquivo)) {
            return gson.fromJson(reader, Commit[].class);
        } catch (IOException e) {
            e.printStackTrace();
            return new Commit[0]; // retorna array vazio em caso de erro
        }
    }

    // 2 - Recebe um array de Commits (ordenado) e salva em json
    public static void salvar(Commit [] commits, String caminhoArquivo){
        Gson gson= new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(caminhoArquivo)) {
            gson.toJson(commits, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
