package br.com.jessicasilva;

import br.com.jessicasilva.anotacao.Tabela;
import br.com.jessicasilva.model.Produto;

public class Main {
    public static void main(String[] args) {
        // Obtém a classe do objeto Produto para fazer a introspecção (Reflection)
        Class<Produto> classeProduto = Produto.class;

        // Verifica se a anotação @Tabela está presente na classe
        if (classeProduto.isAnnotationPresent(Tabela.class)) {
            // Recupera a instância da anotação aplicada na classe
            Tabela anotacaoTabela = classeProduto.getAnnotation(Tabela.class);
            
            // Extrai o valor configurado na anotação
            String nomeDaTabela = anotacaoTabela.value();
            
            // Exibe o resultado no console de forma organizada
            System.out.println("=========================================");
            System.out.println("Anotação @Tabela detectada com sucesso!");
            System.out.println("Nome da tabela mapeada: " + nomeDaTabela);
            System.out.println("=========================================");
        } else {
            System.out.println("A anotação @Tabela não foi encontrada na classe Produto.");
        }
    }
}