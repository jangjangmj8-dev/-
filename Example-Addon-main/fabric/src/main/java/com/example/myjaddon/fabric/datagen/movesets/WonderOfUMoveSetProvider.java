package com.example.myjaddon.fabric.datagen.movesets;

import com.example.myjaddon.common.register.StandTypeRegistry;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import net.arna.jcraft.api.attack.MoveMap;
import net.arna.jcraft.api.attack.MoveSet;
import net.arna.jcraft.api.datagen.JCraftMoveSetProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;

import java.util.function.Consumer;

/**
 * Writes Wonder of U move-set JSON used by JCraft stand loading.
 */
public class WonderOfUMoveSetProvider extends JCraftMoveSetProvider<WonderOfUEntity, WonderOfUEntity.State> {
    /**
     * @param dataOutput Fabric datagen output targeting this mod's data pack
     */
    public WonderOfUMoveSetProvider(FabricDataOutput dataOutput) {
        super(dataOutput, MoveMap.Entry.codecFor(WonderOfUEntity.State.class), StandTypeRegistry.WONDER_OF_U.getId());
    }

    @Override
    protected void configureMoveSets(Consumer<MoveSet<WonderOfUEntity, WonderOfUEntity.State>> provider) {
        provider.accept(WonderOfUEntity.MOVE_SET);
    }
}
