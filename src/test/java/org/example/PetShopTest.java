package org.example;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PetshopTest {

    @Test
    void deveRetornarClientes() {
        Petshop petshop = new Petshop();
        petshop.matricular("Carlos", "Juiz de Fora", "MG");
        petshop.matricular("Mariana", "Juiz de Fora", "MG");
        petshop.matricular("Ana", "Juiz de Fora", "MG");
        petshop.matricular("Joao", "Santos Dumont", "MG");

        List<String> saida = Arrays.asList(
                "Cliente{nome='Carlos', cidade='Juiz de Fora', uf='MG'}",
                "Cliente{nome='Mariana', cidade='Juiz de Fora', uf='MG'}",
                "Cliente{nome='Ana', cidade='Juiz de Fora', uf='MG'}",
                "Cliente{nome='Joao', cidade='Santos Dumont', uf='MG'}"
        );

        assertEquals(saida, petshop.obterClientes());
    }

    @Test
    void deveRetornarTotalCidades() {
        Petshop petshop = new Petshop();
        petshop.matricular("Carlos", "Juiz de Fora", "MG");
        petshop.matricular("Mariana", "Juiz de Fora", "MG");
        petshop.matricular("Ana", "Juiz de Fora", "MG");
        petshop.matricular("Joao", "Santos Dumont", "MG");

        assertEquals(2, CidadeFactory.getTotalCidades());
    }

}