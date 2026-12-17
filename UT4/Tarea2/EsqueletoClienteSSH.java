import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Cliente SSH sencillo.
 * Se conecta a un servidor con usuario y contraseña,
 * ejecuta un comando remoto y muestra su salida por consola.
 */
public class EsqueletoClienteSSH {

    public static void main(String[] args) {

        // 1. Datos de conexión
        // TODO: declara servidor, puerto (int), usuario, contrasena y comando
        //       Usa los datos de la tabla del enunciado. Comando: "ls -l" (en Windows: "dir")

        Session sesion = null;
        ChannelExec canal = null;

        try {
            // 2. Crear la sesión SSH
            // TODO: crea un objeto JSch
            // TODO: obtén la sesión con jsch.getSession(usuario, servidor, puerto)
            // TODO: indica la contraseña con setPassword(...)
            // TODO: añade sesion.setConfig("StrictHostKeyChecking", "no");

            // 3. Conectar con el servidor
            // TODO: llama a sesion.connect() y muestra un mensaje de "Conectado"

            // 4. Abrir un canal para ejecutar el comando
            // Pista: (ChannelExec) sesion.openChannel("exec")
            // TODO: indica el comando con setCommand(...)
            // TODO: con setErrStream(System.err), los errores del comando salen por consola
            // TODO: obtén el InputStream del canal ANTES de llamar a canal.connect()
            // TODO: llama a canal.connect()

            // 5. Leer la salida del comando línea a línea
            // TODO: crea un BufferedReader sobre el InputStream del canal
            // TODO: mientras readLine() no devuelva null, muestra cada línea

        } catch (JSchException e) {
            System.out.println("Error SSH: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error al leer la salida: " + e.getMessage());
        } finally {
            // 6. Cerrar el canal y la sesión
            // TODO: si canal no es null, llama a canal.disconnect()
            // TODO: si sesion no es null, llama a sesion.disconnect()
        }
    }
}
