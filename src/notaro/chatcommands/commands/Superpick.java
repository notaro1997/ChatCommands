package notaro.chatcommands.commands;

import notaro.chatcommands.ChatCommands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

public class Superpick implements CommandExecutor{

	private ChatCommands plugin;
	public Superpick(ChatCommands plugin){
		this.plugin = plugin;
	}
	
	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (sender instanceof Player == false){
			sender.sendMessage(ChatColor.RED + "This command can only be used in the chat!");
			return true;
		}
		Player player = (Player) sender;
		if(cmd.getName().equalsIgnoreCase("superpick")){
			if(player.hasPermission("notaro.superpick") || player.hasPermission("notaro.*")){
				plugin.log.info(player.getName() + ": ChatCommands: SUPERPICK");
				player.sendMessage(ChatColor.GOLD + "You have now been given a " + ChatColor.AQUA + "superpick");
				PlayerInventory inventory = player.getInventory();
				ItemStack superpick= new ItemStack(Material.DIAMOND_PICKAXE, 1);
				superpick.addUnsafeEnchantment(Enchantment.FORTUNE, 10);
				superpick.addUnsafeEnchantment(Enchantment.KNOCKBACK, 10);
				superpick.addUnsafeEnchantment(Enchantment.FIRE_ASPECT, 10);
				superpick.addUnsafeEnchantment(Enchantment.EFFICIENCY, 10);
				superpick.addUnsafeEnchantment(Enchantment.SHARPNESS, 10);
				superpick.addUnsafeEnchantment(Enchantment.UNBREAKING, 10);
				superpick.addUnsafeEnchantment(Enchantment.LOOTING, 10);
				superpick.addUnsafeEnchantment(Enchantment.AQUA_AFFINITY, 10);
				superpick.addUnsafeEnchantment(Enchantment.RESPIRATION, 10);
				superpick.addUnsafeEnchantment(Enchantment.SMITE, 10);
				superpick.addUnsafeEnchantment(Enchantment.PROTECTION, 10);
				superpick.addUnsafeEnchantment(Enchantment.BLAST_PROTECTION, 10);
				superpick.addUnsafeEnchantment(Enchantment.FIRE_PROTECTION, 10);
				superpick.addUnsafeEnchantment(Enchantment.PROJECTILE_PROTECTION, 10);
				superpick.addUnsafeEnchantment(Enchantment.FEATHER_FALLING, 10);
				superpick.addUnsafeEnchantment(Enchantment.INFINITY, 10);
				superpick.addUnsafeEnchantment(Enchantment.BANE_OF_ARTHROPODS, 10);
				superpick.getItemMeta().setDisplayName("Boomstick");
				ItemMeta meta = superpick.getItemMeta();
				meta.setDisplayName(ChatColor.AQUA + "Superpick");
				superpick.setItemMeta(meta);
				inventory.addItem(superpick);
			}else{
				player.sendMessage(ChatColor.RED + "You need the permission: " + ChatColor.DARK_GREEN + "notaro.superpick " + ChatColor.RED + "to perform this command.");
			}
		}
		return true;
	}
}
