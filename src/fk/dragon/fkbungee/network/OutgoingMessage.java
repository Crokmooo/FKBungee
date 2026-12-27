package fk.dragon.fkbungee.network;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

/**
 * Message pour BungeeCord, construit bloc par bloc :
 * <pre>new OutgoingMessage("Connect").block("Spawn").send(plugin, player);</pre>
 */
public class OutgoingMessage {

    public static final String CHANNEL = "BungeeCord";

    private final ByteArrayDataOutput out = ByteStreams.newDataOutput();

    /** @param action premier bloc, qui dit à BungeeCord quoi faire (Connect, Forward...) */
    public OutgoingMessage(String action) {
        block(action);
    }

    public OutgoingMessage block(String text) {
        out.writeUTF(text);
        return this;
    }

    /** Le message voyage par la connexion de ce joueur. */
    public void send(Plugin plugin, Player player) {
        player.sendPluginMessage(plugin, CHANNEL, out.toByteArray());
    }
}
