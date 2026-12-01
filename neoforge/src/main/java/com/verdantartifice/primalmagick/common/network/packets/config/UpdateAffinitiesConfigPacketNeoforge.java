package com.verdantartifice.primalmagick.common.network.packets.config;

import com.verdantartifice.primalmagick.common.affinities.AbstractAffinity;
import com.verdantartifice.primalmagick.common.affinities.AffinityManager;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UpdateAffinitiesConfigPacketNeoforge implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<UpdateAffinitiesConfigPacketNeoforge> TYPE = new CustomPacketPayload.Type<>(ResourceUtils.loc("update_affinities_neoforge"));
    public static final StreamCodec<FriendlyByteBuf, UpdateAffinitiesConfigPacketNeoforge> STREAM_CODEC = StreamCodec.ofMember(UpdateAffinitiesConfigPacketNeoforge::encode, UpdateAffinitiesConfigPacketNeoforge::decode);
    private static final Logger LOGGER = LogManager.getLogger();

    protected final List<AbstractAffinity<?, ?>> affinities;

    public UpdateAffinitiesConfigPacketNeoforge(Collection<AbstractAffinity<?, ?>> affinities) {
        this.affinities = new ArrayList<>(affinities);
    }

    private static final StreamCodec<FriendlyByteBuf, List<AbstractAffinity<?, ?>>> AFFINITIES_CODEC =
            AbstractAffinity.dispatchStreamCodec().apply(ByteBufCodecs.list());

    public static void encode(UpdateAffinitiesConfigPacketNeoforge message, FriendlyByteBuf buf) {
        AFFINITIES_CODEC.encode(buf, message.affinities);
    }

    public static UpdateAffinitiesConfigPacketNeoforge decode(FriendlyByteBuf buf) {
        return new UpdateAffinitiesConfigPacketNeoforge(AFFINITIES_CODEC.decode(buf));
    }

    @Override
    @NotNull
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void onMessage(final UpdateAffinitiesConfigPacketNeoforge message, final IPayloadContext context) {
        context.enqueueWork(() -> {
            AffinityManager.getOrCreateInstance().replaceAffinities(message.affinities);
        }).thenRun(() -> context.reply(AcknowledgeAffinitiesConfigPacketNeoforge.INSTANCE)).exceptionally(e -> {
            LOGGER.error("Config task failed to replace affinity data", e);
            context.disconnect(Component.literal("Config task failed to replace affinity data"));
            return null;
        });
    }
}
