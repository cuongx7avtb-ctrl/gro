import java.io.*;
import java.nio.file.*;

public class GameDataGenerator {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(buffer);
        
        // ItemOptionTemplate (0 items)
        out.writeShort(0);
        
        // EffectTemplate (0 items)
        out.writeShort(0);
        
        // ItemTemplate (0 items)
        out.writeShort(0);
        
        // d(Reader) - byte arrays for maps (0 maps)
        out.writeByte(0);
        
        // e(Reader) - map data
        out.writeShort(0); // 0 zones
        
        // f(Reader) - zone data
        out.writeShort(0); // 0 zone links
        
        // g(Reader) - teleport data
        out.writeShort(0);
        
        // h(Reader) - more data
        out.writeShort(0);
        
        // j(Reader) - task data
        out.writeShort(0); // 0 tasks
        
        // dataTaskDay
        out.writeByte(0); // 0 day tasks
        
        // MapTemplate
        out.writeShort(0); // 0 maps
        
        // ItemOptionTemplate (again)
        out.writeShort(0); // 0 item options
        
        // EffectTemplate (again)
        out.writeShort(0); // 0 effects
        
        // ItemTemplate (again)
        out.writeShort(0); // 0 items
        
        // MobTemplate
        out.writeShort(0); // 0 mobs
        
        // NpcTemplate
        out.writeShort(0); // 0 npcs
        
        // SkillTemplate - 2 minimal skills
        out.writeShort(2);
        
        // Skill 0: basic attack
        out.writeUTF("Tấn công");      // name
        out.writeUTF("Tấn công cơ bản"); // detail
        out.writeShort(0);              // levelNeed
        out.writeByte(1);               // idChar
        out.writeByte(1);               // levelMax
        out.writeByte(0);               // type
        out.writeShort(0);              // idIcon
        out.writeShort(0);              // i
        
        // Skill 1: magic
        out.writeUTF("Phép thuật");     // name
        out.writeUTF("Phép thuật cơ bản"); // detail
        out.writeShort(1);              // levelNeed
        out.writeByte(1);               // idChar
        out.writeByte(10);              // levelMax
        out.writeByte(1);               // type
        out.writeShort(1);              // idIcon
        out.writeShort(1);              // i
        
        // Skill instances
        out.writeShort(2); // 2 skills
        
        // Skill instance 0
        out.writeShort(0);              // c (skill ID)
        out.writeShort(0);              // d (template ID)
        out.writeByte(0);               // e (level)
        out.writeByte(0);               // f
        out.writeShort(0);              // g
        out.writeInt(0);                // h
        out.writeShort(0);              // i
        out.writeShort(0);              // j
        out.writeByte(0);               // k
        out.writeLong(0);               // l
        out.writeUTF("");               // m
        
        // Skill instance 1
        out.writeShort(1);              // c (skill ID)
        out.writeShort(1);              // d (template ID)
        out.writeByte(0);               // e (level)
        out.writeByte(0);               // f
        out.writeShort(0);              // g
        out.writeInt(0);                // h
        out.writeShort(0);              // i
        out.writeShort(0);              // j
        out.writeByte(0);               // k
        out.writeLong(0);               // l
        out.writeUTF("");               // m
        
        // SkillClan
        out.writeByte(0); // 0 clan skills
        
        // DataTypeItemBody
        out.writeByte(0); // 0 item types
        
        // ab, ad, ac, ae (hashtables - simplified as 0)
        out.writeShort(0); // ab - 0 entries
        out.writeShort(0); // ad - 0 entries
        out.writeShort(0); // ac - 0 entries
        out.writeShort(0); // ae - 0 entries
        
        byte[] data = buffer.toByteArray();
        Files.write(
            Paths.get("workspace/client-local/vdtt/arr_data_game"),
            data
        );
        
        System.out.println("Generated arr_data_game: " + data.length + " bytes");
    }
}

