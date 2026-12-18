package notaro.chatcommands.listeners;

import notaro.chatcommands.ChatCommands;

import org.bukkit.Material;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.SpectralArrow;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.projectiles.ProjectileSource;

public class ExplodingArrowsListener implements Listener{

	private ChatCommands plugin;
	public ExplodingArrowsListener(ChatCommands plugin){
		this.plugin = plugin;
	}

	@EventHandler(priority = EventPriority.NORMAL)
	public void onProjectileHit(ProjectileHitEvent event) {
		Entity entity = event.getEntity();
		if (entity instanceof Arrow) {
			Arrow arrow = (Arrow) entity;
			SpectralArrow Sarrow = (SpectralArrow) event.getEntity();
			ProjectileSource shooter = arrow.getShooter();
			ProjectileSource sshooter = Sarrow.getShooter();
			if (shooter instanceof Player) {
				Player player = (Player) shooter;
				if (player.hasPermission("notaro.ea") || player.hasPermission("notaro.*")){
					if (plugin.explodingArrowsPlayers.contains(player.getName())){
						player.getWorld().createExplosion(arrow.getLocation(), 6F);
					}else{
							player.getWorld().createExplosion(Sarrow.getLocation(), 10F);	
						
					}
				}
			}
		}
	}
}
