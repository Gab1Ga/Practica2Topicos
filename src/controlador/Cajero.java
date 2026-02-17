package controlador;
import modelo.Usuario;
import java.util.ArrayList;
import java.util.List;
public class Cajero {
    private List<Usuario> ListaUsuarios;
    private Usuario usuarioSesion;

    public Cajero(){
        ListaUsuarios = new ArrayList<>();

        ListaUsuarios.add(new Usuario("1234","Juan", 1000.0));
        ListaUsuarios.add(new Usuario("5678", "Maria", 2500.0));
    }
    public boolean autenticar (String pin){
        for (Usuario u :ListaUsuarios){
            if (u.getPin().equals(pin)){
                usuarioSesion =u;
                return true;
            }
        }
        return false;
    }
    public Usuario getUsuarioSesion() { return usuarioSesion;}
    public void depositar(double cantidad){
        usuarioSesion.setSaldo(usuarioSesion.getSaldo() + cantidad);
    }
    public boolean retirar (double cantidad){
        if(cantidad<= usuarioSesion.getSaldo()){
            usuarioSesion.setSaldo(usuarioSesion.getSaldo() - cantidad);            return true;
        }
        return false;
    }
}
