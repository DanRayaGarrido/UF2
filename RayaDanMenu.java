public class RayaDanMenu {
    private RayaDanProducto platoPrincipal;
    private RayaDanProducto complemento;
    private RayaDanProducto postre;
    private RayaDanProducto bebida;
    private String sorpresa;

    // Constructor vacío
    public RayaDanMenu() {}

    // Setters
    public void setPlatoPrincipal(RayaDanProducto plato) {
        this.platoPrincipal = plato;
    }

    public void setComplemento(RayaDanProducto complemento) {
        this.complemento = complemento;
    }

    public void setPostre(RayaDanProducto postre) {
        this.postre = postre;
    }

    public void setBebida(RayaDanProducto bebida) {
        this.bebida = bebida;
    }

    public void setSorpresa(String sorpresa) {
        this.sorpresa = sorpresa;
    }

    // Calcular total
    public double calcularTotal() {
        return platoPrincipal.getPrecio()
                + complemento.getPrecio()
                + postre.getPrecio()
                + bebida.getPrecio();
    }

    // Mostrar resumen
    public void mostrarResumen() {
        System.out.printf("Plato principal: %s %.2f€\n",
                platoPrincipal.getNombre(), platoPrincipal.getPrecio());

        System.out.printf("Complemento: %s %.2f€\n",
                complemento.getNombre(), complemento.getPrecio());

        System.out.printf("Postre: %s %.2f€\n",
                postre.getNombre(), postre.getPrecio());

        System.out.printf("Bebida: %s %.2f€\n",
                bebida.getNombre(), bebida.getPrecio());

        System.out.println("Sorpresa: " + sorpresa);

        System.out.printf("----- Total: %.2f€\n", calcularTotal());
    }
}