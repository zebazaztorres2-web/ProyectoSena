import dao.ClienteDAO;
import modelo.Cliente;
import java.util.List;

public class TestCliente {
    public static void main(String[] args) {

        ClienteDAO dao = new ClienteDAO();

        // INSERTAR
        Cliente c1 = new Cliente("Carlos", "carlos@gmail.com", "300111222");
        Cliente c2 = new Cliente("Ana", "ana@hotmail.com", "301333444");

        dao.insertar(c1);
        dao.insertar(c2);

        // LISTAR
        List<Cliente> lista = dao.listar();
        System.out.println("Clientes:");
        for (Cliente c : lista) {
            System.out.println(c.getId() + " | " + c.getNombre() + " | " + c.getCorreo() + " | " + c.getTelefono());
        }
    }
}