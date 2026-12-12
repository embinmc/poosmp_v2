package embinmc.mod.poosmp.item;

import embinmc.mod.poosmp.block.PooBlockTags;
import net.minecraft.world.item.ToolMaterial;

public interface PooToolMaterials {
    ToolMaterial RED_POO = new ToolMaterial(
            PooBlockTags.INCORRECT_FOR_RED_POO_TOOLS,
            4096,
            10.0F,
            5.0f,
            25,
            PooItemTags.RED_POO_REPAIR_ITEMS
    );
    ToolMaterial POOP_STAR = new ToolMaterial(
        PooBlockTags.INCORRECT_FOR_POOP_STAR_TOOLS,
        8192,
        12.0F,
        6.0f,
        35,
        PooItemTags.POOP_STAR_REPAIR_ITEMS
    );
}
