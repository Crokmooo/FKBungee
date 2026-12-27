package fk.dragon.fkbungee.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import fk.dragon.fkbungee.network.OutgoingMessage;

public class LobbyCommand implements CommandExecutor {

    private static final String LOBBY_SERVER = "Spawn";

    private final JavaPlugin plugin;

    public LobbyCommand(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Cette commande ne peut être exécutée que par un joueur !");
            return false;
        }

        Player player = (Player) sender;
        player.sendMessage("§6[§3FK§6]§8 » §7Redirection vers le serveur §6Lobby§7...");

        // Redirection du joueur vers le serveur "Lobby" via l'API BungeeCord
        new OutgoingMessage("Connect").block(LOBBY_SERVER).send(plugin, player);

        return true;
    }
}
