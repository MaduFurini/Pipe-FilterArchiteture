import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

// Interface comum para os filtros
interface Filter {
    String process(String data) throws IOException;
}

// Filtros

/**
 * 1º filtro
 * Ler dados do arquivo de entrada
 */
class ReaderFilter implements Filter {
    private String file;

    public ReaderFilter(String file) {
        this.file = file;
    }

    @Override
    public String process(String data) throws IOException {
        StringBuilder text = new StringBuilder();
        BufferedReader reader = new BufferedReader(new FileReader(file));
        
        String line;
        while ((line = reader.readLine()) != null) {
            text.append(line).append("\n");
        }

        reader.close();

        return text.toString();
    }
}

/**
 * 2º filtro
 * Converter todo o texto para letras maísculas
 */
class UpperTextFilter implements Filter {
    @Override
    public String process(String data) {
        return data.toUpperCase();
    }
}

/**
 * 3º filtro
 * Remover espaços em branco do texto
 */
class RemoveSpaceFilter implements Filter {
    @Override
    public String process(String data) {
        return data.replace(" ", "");
    }
}

/**
 * 4º filtro
 * Escrever os dados formatados no arquivo de saída
 */
class WriterFilter implements Filter {
    private String file;

    public WriterFilter(String file) {
        this.file = file;
    } 

    @Override
    public String process(String data) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        writer.write(data);
        writer.close();

        return data;
    }
}


// Pipes - dutos 
class PipeFlow {
    private List<Filter> filters;

    public PipeFlow(List<Filter> filters) {
        this.filters = filters;
    }

    public String run() throws IOException {
        String data = null;

        for (Filter filter : filters) {
            data = filter.process(data);
        }

        return data;
    }
}

// Classe principal  
public class PipeFilterArchitectureFileSystem {
    public static void main(String[] args) {
        try {
            PipeFlow pipeFlow = new PipeFlow(Arrays.asList(
                new ReaderFilter("inputFile.txt"),
                new UpperTextFilter(),
                new RemoveSpaceFilter(),
                new WriterFilter("outputFile.txt")
            ));

            pipeFlow.run();

            System.out.println("Sucesso!");
        } catch (IOException e) {
            System.out.println("message: Erro, error: " + e.getMessage());
        }
    }
}