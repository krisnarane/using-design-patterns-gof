package singleton;

import facade.Facade;
import strategy.Comportamento;
import strategy.ComportamentoAgressivo;
import strategy.ComportamentoDesenfensivo;
import strategy.ComportamentoNormal;
import strategy.Robo;

/* O padrão Singleton garante que uma classe tenha apenas uma única instância
 e fornece um ponto de acesso global a essa instância.

 * 
 */
public class Test {
    public static void main(String[] args) {

        // SINGLETON

        SingletonLazy lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);
        lazy = SingletonLazy.getInstancia();
        System.out.println(lazy); // endereço de memoria é o mesmo

        SingletonEager eager = SingletonEager.getInstancia();
        System.out.println(eager);
        eager = SingletonEager.getInstancia();
        System.out.println(eager);

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);
        lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);

        // STRATEGY

        Comportamento defensivo = new ComportamentoDesenfensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setStrategy(normal);
        robo.mover();
        robo.setStrategy(defensivo);
        robo.mover();
        robo.setStrategy(agressivo);
        robo.mover();


        // FACEDE

        Facade facade = new Facade();
        facade.migrarCliente("Julia", "33223");
    }
}
