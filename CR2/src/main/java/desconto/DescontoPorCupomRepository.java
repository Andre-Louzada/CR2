/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desconto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

/**
 *
 * @author André
 */
public class DescontoPorCupomRepository{
    private ArrayList<DescontoPorCupomModel> cuponsDisponiveis = new ArrayList<>();
    
    public DescontoPorCupomRepository(){
        cuponsDisponiveis.add(new DescontoPorCupomModel("DESC10", 0.10,
            LocalDateTime.of(2025, 10, 25, 0, 0, 0),
            LocalDateTime.of(2025, 10, 27, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("DESC20", 0.20,
            LocalDateTime.of(2025, 11, 1, 0, 0, 0),
            LocalDateTime.of(2025, 11, 5, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("DESC30", 0.30,
            LocalDateTime.of(2025, 12, 24, 0, 0, 0),
            LocalDateTime.of(2025, 12, 24, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("DIAPAI12", 0.12,
            LocalDateTime.of(2025, 8, 9, 0, 0, 0),
            LocalDateTime.of(2025, 8, 10, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("DIAMAE12", 0.12,
            LocalDateTime.of(2025, 05, 10, 0, 0, 0),
            LocalDateTime.of(2025, 05, 12, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("NATAL10", 0.10,
            LocalDateTime.of(2025, 12, 20, 0, 0, 0),
            LocalDateTime.of(2025, 12, 26, 23, 59, 59)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("FESTA15",0.15 ,
            LocalDateTime.of(2025, 12, 30, 0, 0, 0),
            LocalDateTime.of(2026, 01, 01, 6, 0, 0)
        ));
        cuponsDisponiveis.add(new DescontoPorCupomModel("BLACK50",0.50 ,
            LocalDateTime.of(2025, 11, 28, 0, 0, 0),
            LocalDateTime.of(2025, 11, 28, 23, 59, 59)
        ));
    }
    
    public Optional<DescontoPorCupomModel> buscarDesconto(String codigo) { 
        if(codigo == null || codigo.trim().isEmpty()){ // trim serve para remover os espacos vazios antes e depois da string
            return Optional.empty();
        }
        for (DescontoPorCupomModel cupom : this.cuponsDisponiveis) {
            Optional<String> optCodigo = cupom.getCodigo();
            if (optCodigo.isPresent() && codigo.equalsIgnoreCase(optCodigo.get())){
                return Optional.of(cupom);
            }
            
        }
        return Optional.empty();
        
    }
    public void criarDesconto(String nome, double percentual, LocalDateTime abertura, LocalDateTime fechamento){
        cuponsDisponiveis.add( new DescontoPorCupomModel(nome, percentual, abertura, fechamento));
    }
    
    public void removerDesconto(String nome){
        cuponsDisponiveis.removeIf(item -> item.getCodigo().map(codigo -> codigo.equalsIgnoreCase(nome)).orElse(false));
    }
    
}
