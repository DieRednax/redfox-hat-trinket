package com.redfox.rht;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;

import java.util.List;

public record SlotModelList(String slot, List<Identifier> itemModels) {
    public static final Codec<SlotModelList> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.STRING.fieldOf("slot").forGetter(SlotModelList::slot),
            ExtraCodecs.compactListCodec(Identifier.CODEC).fieldOf("item_models").forGetter(SlotModelList::itemModels)
    ).apply(i, SlotModelList::new));
}
