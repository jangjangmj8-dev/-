package com.example.myjaddon.fabric.datagen.movesets;

import com.example.myjaddon.common.register.StandTypeRegistry;
import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import net.arna.jcraft.api.attack.MoveMap;
import net.arna.jcraft.api.attack.MoveSet;
import net.arna.jcraft.api.datagen.JCraftMoveSetProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;

import java.util.function.Consumer;

/**
 * Writes The Hand: The World move-set JSON used by JCraft stand loading.
 */
public class TheHandTheWorldMoveSetProvider
        extends JCraftMoveSetProvider<TheHandTheWorldEntity, TheHandTheWorldEntity.State> {
    /**
     * @param dataOutput Fabric datagen output targeting this mod's data pack
     */
    public TheHandTheWorldMoveSetProvider(FabricDataOutput dataOutput) {
        super(
                dataOutput,
                MoveMap.Entry.codecFor(TheHandTheWorldEntity.State.class),
                StandTypeRegistry.THE_HAND_THE_WORLD.getId());
    }

    @Override
    protected void configureMoveSets(Consumer<MoveSet<TheHandTheWorldEntity, TheHandTheWorldEntity.State>> provider) {
        provider.accept(TheHandTheWorldEntity.MOVE_SET);
    }
}
