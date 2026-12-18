package notaro.chatcommands.files;
 
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
 
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
 
import notaro.chatcommands.ChatCommands;
 
public class HomeFile {
 
    private final ChatCommands plugin;
 
    public HomeFile(ChatCommands plugin) {
        this.plugin = plugin;
    }
 
    private File HomeFile = null;
    private FileConfiguration Homes = null;
 
    public void loadData() {
        this.getHome().options().copyDefaults(true);
        saveData();
    }
 
    public void reloadData() {
 
        if (HomeFile == null) {
            HomeFile = new File(
                new File(plugin.getDataFolder(), "TpData"),
                "Homes.yml"
            );
        }
 
        File parent = HomeFile.getParentFile();
 
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
 
        Homes = YamlConfiguration.loadConfiguration(HomeFile);
 
        InputStream ConfigStream =
            plugin.getResource("TpData/HomeFile.yml");
 
        if (ConfigStream != null) {
            try (InputStreamReader reader =
                    new InputStreamReader(
                        ConfigStream,
                        StandardCharsets.UTF_8
                    )) {
 
                YamlConfiguration Config =
                    YamlConfiguration.loadConfiguration(reader);
 
                Homes.setDefaults(Config);
 
            } catch (IOException error) {
                error.printStackTrace();
            }
        }
    }
 
    public FileConfiguration getHome() {
        if (Homes == null) {
            reloadData();
        }
 
        return Homes;
    }
 
    public void saveData() {
 
        if (Homes == null || HomeFile == null) {
            return;
        }
 
        try {
            Homes.save(HomeFile);
        } catch (IOException error) {
            error.printStackTrace();
        }
    }
}