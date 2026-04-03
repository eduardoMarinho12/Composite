public class Main {
    public static void main(String[] args) {

        // Produtos
        Produto mouse = new Produto("Mouse", 80);
        Produto teclado = new Produto("Teclado", 150);
        Produto monitor = new Produto("Monitor", 900);
        Produto mousepad = new Produto("Mousepad", 40);

        // Kit Periféricos
        Kit kitPerifericos = new Kit("Kit Periféricos");
        kitPerifericos.adicionar(mouse);
        kitPerifericos.adicionar(teclado);
        kitPerifericos.adicionar(mousepad);

        // Kit Setup
        Kit kitSetup = new Kit("Kit Setup");
        kitSetup.adicionar(monitor);
        kitSetup.adicionar(kitPerifericos);

        kitSetup.exibir("");
    }
}