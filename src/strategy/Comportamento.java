package strategy;
// O padrão Strategy permite definir uma família de algoritmos, 
//colocar cada um deles em uma classe separada e torná-los intercambiáveis. 
//Isso permite que o algoritmo varie independentemente dos clientes que o utilizam.

public interface Comportamento {
    void mover();
}
