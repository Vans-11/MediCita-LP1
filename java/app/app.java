package app;

import java.time.LocalDate;

import entidad.Paciente;
import entidad.Usuario;
import impl.dao.PacienteImplDao;
import impl.dao.UsuarioImplDao;

public class app {

    public static void main(String[] args) {

        Usuario u = new Usuario();

        u.setNombre("Juan");
        u.setApellido("Perez");
        u.setDni("12345678");
        u.setEmail("juan@test.com");
        u.setTelefono("987654321");
        u.setUsername("juan01");
        u.setPasswordHash("123456");
        u.setRol("PACIENTE");

        UsuarioImplDao dao = new UsuarioImplDao();

        int id = dao.insertarRetornandoId(u);

        System.out.println("ID generado: " + id);
        
        Paciente p = new Paciente();

        p.setIdUsuario(1);
        p.setFechaNacimiento(LocalDate.of(2000, 1, 1));
        p.setSexo("M");
        p.setDireccion("Lima");

        PacienteImplDao pacienteDao = new PacienteImplDao();

        int r = pacienteDao.insertar(p);

        System.out.println("Resultado: " + r);
    }
}
