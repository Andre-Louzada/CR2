/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desconto;

import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

public class DescontoPorDataRepository{
    private List<DescontoPorDataModel> descontosDisponiveis = new ArrayList<>();
    
    public DescontoPorDataRepository(){
        descontosDisponiveis.add( new DescontoPorDataModel("aniversário da loja", 
            LocalDate.of(2025, 05, 22), 
            LocalDate.of(2025, 05 ,27),
            0.10));
        descontosDisponiveis.add( new DescontoPorDataModel("dia do cliente", 
            LocalDate.of(2025, 06, 16),
            LocalDate.of(2025, 06, 16),
            0.10
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("promo maio", 
            LocalDate.of(2025, 05, 25),
            LocalDate.of(2025, 05, 25),
            0.15
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("dia das maes", 
            LocalDate.of(2025, 05, 10),
            LocalDate.of(2025, 05, 12),
            0.15
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("dia dos pais", 
            LocalDate.of(2025, 8, 9),
            LocalDate.of(2025, 8, 10),
            0.15
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("natal", 
            LocalDate.of(2025, 12, 25),
            LocalDate.of(2025, 12, 25),
            0.15
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("semana black", 
            LocalDate.of(2025, 11, 24),
            LocalDate.of(2025, 11, 30),
            0.20
            ));
        
        
        descontosDisponiveis.add( new DescontoPorDataModel("teste maior", 
            LocalDate.of(2025, 11, 8),
            LocalDate.of(2025, 12, 8),
            0.30
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("teste menor", 
            LocalDate.of(2025, 11, 8),
            LocalDate.of(2025, 12, 8),
            0.05
            ));
        descontosDisponiveis.add( new DescontoPorDataModel("teste igual", 
            LocalDate.of(2025, 11, 8),
            LocalDate.of(2025, 12, 8),
            0.10
            ));
    }
    
    
    public void criarDesconto(String nome, double percentual, LocalDateTime abertura, LocalDateTime fechamento){
        descontosDisponiveis.add( new DescontoPorDataModel(nome, abertura.toLocalDate(), fechamento.toLocalDate(), percentual));
        }
    
    
    public void removerDesconto(String nome){
        descontosDisponiveis.removeIf(item -> item.getCodigo().map(codigo -> codigo.equalsIgnoreCase(nome)).orElse(false) 
    );
}
    
    public Optional<DescontoPorDataModel> buscarDesconto(String codigo){
        if(codigo == null || codigo.trim().isEmpty()){ // trim serve para remover os espacos vazios antes e depois da string
            return Optional.empty();
        }
        
        for(DescontoPorDataModel desc : this.descontosDisponiveis){
            Optional<String> optCodigo = desc.getCodigo();
        
            if(optCodigo.isPresent() && codigo.equalsIgnoreCase(optCodigo.get())) 
                return Optional.of(desc);
        }
        return Optional.empty();
    }
}