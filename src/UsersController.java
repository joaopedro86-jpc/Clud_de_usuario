import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;// soy gay rebolero



public class UserController {
    private List<Usuario> usuarios;
    private Scanner leia;
    public UserController(List<Usuario> usuarios) {
        this.usuarios = usuarios;
        this.leia = new Scanner(System.in);

    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public Scanner getLeia() {
        return leia;
    }

    public void setLeia(Scanner leia) {
        this.leia = leia;
    }
}
