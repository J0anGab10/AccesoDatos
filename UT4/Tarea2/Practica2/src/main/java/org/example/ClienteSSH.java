package org.example;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * @author Juan Gabriel Galarza Claros
 * Cliente SSH sencillo.
 * Se conecta a un servidor con usuario y contraseña,
 * ejecuta un comando remoto y muestra su salida por consola.
 */

public class ClienteSSH {

    public static void main(String[] args) {

        // 1. Datos de conexión
        // TODO: declara servidor, puerto (int), usuario, contrasena y comando
        //       Usa los datos de la tabla del enunciado. Comando: "ls -l" (en Windows: "dir")

        String servidor = "test.rebex.net";
        int puerto = 22;
        String usuario = "demo";
        String contrasena = "password";
        String comando = "ls -l";

        Session sesion = null;
        ChannelExec canal = null;

        try {
            // 2. Crear la sesión SSH
            // TODO: crea un objeto JSch
            JSch ssh = new JSch();
            // TODO: obtén la sesión con jsch.getSession(usuario, servidor, puerto)
            sesion = ssh.getSession(usuario, servidor, puerto);
            // TODO: indica la contraseña con setPassword(...)
            sesion.setPassword(contrasena);
            // TODO: añade sesion.setConfig("StrictHostKeyChecking", "no");
            sesion.setConfig("StrictHostKeyChecking", "no");

            // 3. Conectar con el servidor
            // TODO: llama a sesion.connect() y muestra un mensaje de "Conectado"
            System.out.println("Conectando a " + servidor + ":" + puerto + "...");
            sesion.connect();
            System.out.println("Conectado.");

            // 4. Abrir un canal para ejecutar el comando
            // Pista: (ChannelExec) sesion.openChannel("exec")
            canal = (ChannelExec) sesion.openChannel("exec");
            // TODO: indica el comando con setCommand(...)
            canal.setCommand(comando);
            // TODO: con setErrStream(System.err), los errores del comando salen por consola
            canal.setErrStream(System.err);
            // TODO: obtén el InputStream del canal ANTES de llamar a canal.connect()
            InputStream salida = canal.getInputStream();
            // TODO: llama a canal.connect()
            canal.connect();

            // 5. Leer la salida del comando línea a línea
            // TODO: crea un BufferedReader sobre el InputStream del canal
            System.out.println("Resultado de \"" + comando + "\"");
            BufferedReader lector = new BufferedReader(new InputStreamReader(salida));
            // TODO: mientras readLine() no devuelva null, muestra cada línea
            String linea;
            while((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (JSchException e) {
            System.out.println("ERROR SSH: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("ERROR en leer la salida: " + e.getMessage());
        } finally {
            // 6. Cerrar el canal y la sesión
            // TODO: si canal no es null, llama a canal.disconnect()
            if(canal != null) {
                canal.disconnect();
            }

            // TODO: si sesion no es null, llama a sesion.disconnect()
            if(sesion != null) {
                sesion.disconnect();
            }
        }
    }
}