package br.com.jessicasilva.anotacao;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE) // Define que a anotação só pode ser usada em Classes/Interfaces
@Retention(RetentionPolicy.RUNTIME) // Garante que a anotação seja lida em tempo de execução
public @interface Tabela {
    String value(); // O elemento padrão 'value' permite passar o nome direto: @Tabela("nome")
}