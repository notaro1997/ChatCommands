package notaro.chatcommands.files;
 
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
 
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
 
import notaro.chatcommands.ChatCommands;
 
public class WarpFile {
 
    private ChatCommands plugin;
 
    public WarpFile(ChatCommands plugin) {
        this.plugin = plugin;
    }
 
    private File WarpFile = null;
    private FileConfiguration Warps = null;
 
    public void loadData() {
        this.getWarps().options().copyDefaults(true);
        saveData();
    }
 
    public void reloadData() {
 
        if (WarpFile == null) {
            WarpFile = new File(
                new File(plugin.getDataFolder(), "TpData"),
                "Warps.yml"
            );
        }
 
        File parent = WarpFile.getParentFile();
 
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
 
        Warps = YamlConfiguration.loadConfiguration(WarpFile);
 
        InputStream ConfigStream =
            plugin.getResource("TpData/WarpFile.yml");
 
        if (ConfigStream != null) {
            try (InputStreamReader reader =
                    new InputStreamReader(
                        ConfigStream,
                        StandardCharsets.UTF_8
                    )) {
 
                YamlConfiguration Config =
                    YamlConfiguration.loadConfiguration(reader);
 
                Warps.setDefaults(Config);
 
            } catch (IOException error) {
                error.printStackTrace();
            }
        }
    }
 
    public FileConfiguration getWarps() {
        if (Warps == null) {
            reloadData();
        }
 
        return Warps;
    }
 
    public void saveData() {
 
        if (Warps == null || WarpFile == null) {
            return;
        }
 
        try {
            Warps.save(WarpFile);
        } catch (IOException error) {
            error.printStackTrace();
        }
    }
}