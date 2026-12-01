package src.persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoTexto {
    public static List<String> ler(String caminho) throws IOException {
        Path path = Paths.get(caminho);
        if (!Files.exists(path)) {
            if (path.getParent() != null) Files.createDirectories(path.getParent());
            Files.createFile(path);
        }
        return Files.readAllLines(path, StandardCharsets.UTF_8);
    }

    public static void salvar(String caminho, List<String> linhas) throws IOException {
        Path path = Paths.get(caminho);
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        Files.write(path, linhas, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    // Codifica cada campo para evitar que caracteres especiais quebrem as colunas.
    public static String codificar(String valor) {
        return java.util.Base64.getEncoder().encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }

    public static String decodificar(String valor) {
        return new String(java.util.Base64.getDecoder().decode(valor), StandardCharsets.UTF_8);
    }

    public static String[] separar(String linha, int quantidade) {
        String[] partes = linha.split("\\|", -1);
        if (partes.length != quantidade) throw new IllegalArgumentException("Registro inválido");
        return partes;
    }
}
