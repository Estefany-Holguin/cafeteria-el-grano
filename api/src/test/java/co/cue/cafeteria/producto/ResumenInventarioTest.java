package co.cue.cafeteria.producto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class ResumenInventarioTest {

    @Test
    void calculaResumenDelMenuInicial() {
        List<Producto> menu = List.of(
                new Producto("Café americano", Categoria.BEBIDA, 3500, 50),
                new Producto("Capuchino", Categoria.BEBIDA, 5500, 40),
                new Producto("Jugo de mora", Categoria.BEBIDA, 6000, 20),
                new Producto("Pandebono", Categoria.PANADERIA, 2500, 30),
                new Producto("Croissant", Categoria.PANADERIA, 4500, 15),
                new Producto("Torta de zanahoria", Categoria.POSTRE, 7000, 4));

        assertThat(ResumenInventario.de(menu))
                .isEqualTo(new ResumenInventario(6, 159, 685500, 0));
    }

    @Test
    void listaVaciaDevuelveTodoEnCero() {
        assertThat(ResumenInventario.de(List.of()))
                .isEqualTo(new ResumenInventario(0, 0, 0, 0));
    }

    @Test
    void noSeDesbordaConValoresGrandes() {
        List<Producto> caro = List.of(new Producto("Edición especial", Categoria.POSTRE, 2_000_000_000, 2));

        assertThat(ResumenInventario.de(caro).valorInventario()).isEqualTo(4_000_000_000L);
    }
}
