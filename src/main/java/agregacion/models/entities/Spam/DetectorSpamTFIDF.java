package agregacion.models.entities.Spam;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class DetectorSpamTFIDF implements DetectorDeSpam {

    private List<String> corpusSpam;
    private List<String> corpusNoSpam;
    private Set<String> vocabulario;

    public DetectorSpamTFIDF(List<String> corpusSpam, List<String> corpusNoSpam) {
        this.corpusSpam = corpusSpam;
        this.corpusNoSpam = corpusNoSpam;
        this.vocabulario = this.construirVocabulario();
    }

    @Override
    public void agregarSpam(String texto) {
        corpusSpam.add(texto);
        vocabulario = construirVocabulario();
    }

    @Override
    public void agregarNoSpam(String texto) {
        corpusNoSpam.add(texto);
        vocabulario = construirVocabulario();
    }

    @Override
    public Boolean esSpam(String texto) {
        Map<String, Double> vectorTexto = calcularTFIDF(texto);
        Map<String, Double> vectorSpam = promedioTFIDF(corpusSpam);
        Map<String, Double> vectorNoSpam = promedioTFIDF(corpusNoSpam);

        double similitudSpam = cosenoSimilitud(vectorTexto, vectorSpam);
        double similitudNoSpam = cosenoSimilitud(vectorTexto, vectorNoSpam);

        return similitudSpam > similitudNoSpam;
    }

    // -------- FUNCIONES AUXILIARES --------

    private Set<String> construirVocabulario() {
        Set<String> vocab = new HashSet<>();
        for (String texto : corpusSpam) {
            vocab.addAll(tokenizar(texto));
        }
        for (String texto : corpusNoSpam) {
            vocab.addAll(tokenizar(texto));
        }
        return vocab;
    }

    private Map<String, Double> calcularTFIDF(String texto) {
        List<String> tokens = tokenizar(texto);
        Map<String, Double> tf = calcularTF(tokens);
        Map<String, Double> tfidf = new HashMap<>();

        for (String palabra : vocabulario) {
            double idf = calcularIDF(palabra);
            tfidf.put(palabra, tf.getOrDefault(palabra, 0.0) * idf);
        }

        return tfidf;
    }

    private Map<String, Double> promedioTFIDF(List<String> textos) {
        Map<String, Double> acumulado = new HashMap<>();
        for (String texto : textos) {
            Map<String, Double> tfidf = calcularTFIDF(texto);
            for (String palabra : vocabulario) {
                acumulado.put(palabra,
                        acumulado.getOrDefault(palabra, 0.0) + tfidf.getOrDefault(palabra, 0.0));
            }
        }
        int cantidad = textos.size();
        for (String palabra : vocabulario) {
            acumulado.put(palabra, acumulado.getOrDefault(palabra, 0.0) / cantidad);
        }
        return acumulado;
    }

    private double cosenoSimilitud(Map<String, Double> v1, Map<String, Double> v2) {
        double productoPunto = 0.0;
        double normaV1 = 0.0;
        double normaV2 = 0.0;

        for (String palabra : vocabulario) {
            double val1 = v1.getOrDefault(palabra, 0.0);
            double val2 = v2.getOrDefault(palabra, 0.0);

            productoPunto += val1 * val2;
            normaV1 += val1 * val1;
            normaV2 += val2 * val2;
        }

        if (normaV1 == 0 || normaV2 == 0) return 0.0;
        return productoPunto / (Math.sqrt(normaV1) * Math.sqrt(normaV2));
    }

    private Map<String, Double> calcularTF(List<String> tokens) {
        Map<String, Double> tf = new HashMap<>();
        int total = tokens.size();
        for (String palabra : tokens) {
            tf.put(palabra, tf.getOrDefault(palabra, 0.0) + 1.0);
        }
        for (String palabra : tf.keySet()) {
            tf.put(palabra, tf.get(palabra) / total);
        }
        return tf;
    }

    private double calcularIDF(String palabra) {
        int totalDocumentos = corpusSpam.size() + corpusNoSpam.size();
        int documentosConPalabra = 0;

        for (String doc : corpusSpam) {
            if (tokenizar(doc).contains(palabra)) documentosConPalabra++;
        }
        for (String doc : corpusNoSpam) {
            if (tokenizar(doc).contains(palabra)) documentosConPalabra++;
        }

        if (documentosConPalabra == 0) return 0;
        return Math.log((double) totalDocumentos / documentosConPalabra);
    }

    private List<String> tokenizar(String texto) {
        return Arrays.stream(texto.toLowerCase().split("\\W+"))
                .filter(p -> !p.isEmpty())
                .collect(Collectors.toList());
    }
}