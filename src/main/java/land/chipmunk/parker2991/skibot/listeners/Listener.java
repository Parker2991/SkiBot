package land.chipmunk.parker2991.skibot.listeners;

import org.geysermc.mcprotocollib.network.Session;
import org.geysermc.mcprotocollib.network.packet.Packet;
import org.geysermc.mcprotocollib.network.event.session.PacketErrorEvent;

import net.kyori.adventure.text.Component;

public interface Listener {
  default void packetSent (Session session, Packet packet) { }

  default void packetError (PacketErrorEvent error) { }

  default void packetReceived (Session Session, Packet packet) { }

  default void diguisedChatReceived (Component message) { }

  default void playerChatReceived (Component message) { }

  default void systemChatReceived (Component message) { }
}
