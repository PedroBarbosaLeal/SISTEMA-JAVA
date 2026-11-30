package control;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Collections;

/**
 * Monta o texto com os enderecos de rede da maquina, mostrado na tela de conexao.
 */
public class GetIp {

    private static final String SEPARADOR =
            "\n ----------------------------------------------------------------------------------- \n";

    public static String Get() throws UnknownHostException, SocketException {
        StringBuilder ip = new StringBuilder();
        for (InetAddress ia : InetAddress.getAllByName("localhost")) {
            ip.append("localhost: ").append(ia).append("\n");
        }
        for (InetAddress ia : InetAddress.getAllByName(InetAddress.getLocalHost().getHostName())) {
            ip.append(ia).append("\n");
        }
        ip.append(SEPARADOR);
        for (NetworkInterface ni : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            ip.append("Interface de rede: ").append(ni.getName())
                    .append(" (").append(ni.getDisplayName()).append(")\n");
            ip.append("Endereços de rede associados à interface ").append(ni.getName()).append(":\n");
            for (InetAddress ia : Collections.list(ni.getInetAddresses())) {
                ip.append(ia).append("\n");
            }
        }
        ip.append(" ").append(SEPARADOR);
        for (NetworkInterface ni : Collections.list(NetworkInterface.getNetworkInterfaces())) {
            if (ni.getName().equals("lo")) {
                continue;
            }
            for (InetAddress ia : Collections.list(ni.getInetAddresses())) {
                ip.append(ia.getHostAddress()).append("\n");
            }
        }
        return ip.toString();
    }
}

