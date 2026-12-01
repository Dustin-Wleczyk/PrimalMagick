package com.verdantartifice.primalmagick.common.network;

import com.verdantartifice.primalmagick.common.network.packets.data.ContainerSetVarintDataPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SetResearchTopicHistoryPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncAttunementsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncCompanionsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncCooldownsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncKnowledgePacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncLinguisticsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncProgressPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncResearchFlagsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncStatsPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncWardPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.TileToClientPacket;
import com.verdantartifice.primalmagick.common.network.packets.data.TileToServerPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.ManaSparklePacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.OfferingChannelPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.PlayClientSoundPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.PotionExplosionPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.PropMarkerPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.RemovePropMarkerPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.SpellBoltPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.SpellImpactPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.SpellTrailPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.SpellcraftingRunePacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.TeleportArrivalPacket;
import com.verdantartifice.primalmagick.common.network.packets.fx.WandPoofPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.AnalysisActionPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.OpenEnchantedBookScreenPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.OpenGrimoireScreenPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.OpenStaticBookScreenPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.ResetFallDistancePacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.ScanEntityPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.ScanItemPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.ScanPositionPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.SetActiveRecipeDisplayPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.SetActiveSpellPacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.UnlockDisciplinePacket;
import com.verdantartifice.primalmagick.common.network.packets.misc.WithdrawCaskEssencePacket;
import com.verdantartifice.primalmagick.common.network.packets.scribe_table.ChangeScribeTableModePacket;
import com.verdantartifice.primalmagick.common.network.packets.scribe_table.StudyVocabularyActionPacket;
import com.verdantartifice.primalmagick.common.network.packets.scribe_table.TranscribeActionPacket;
import com.verdantartifice.primalmagick.common.network.packets.scribe_table.UnlockGridNodeActionPacket;
import com.verdantartifice.primalmagick.common.network.packets.spellcrafting.SetSpellComponentPropertyPacket;
import com.verdantartifice.primalmagick.common.network.packets.spellcrafting.SetSpellComponentTypeIndexPacket;
import com.verdantartifice.primalmagick.common.network.packets.spellcrafting.SetSpellNamePacket;
import com.verdantartifice.primalmagick.common.network.packets.theorycrafting.CompleteProjectPacket;
import com.verdantartifice.primalmagick.common.network.packets.theorycrafting.SetProjectMaterialSelectionPacket;
import com.verdantartifice.primalmagick.common.network.packets.theorycrafting.StartProjectPacket;
import commonnetwork.api.Network;

public class PlayPacketRegistration {
    public static void registerMessages() {
        Network
                // Client-bound play channel packets
                .registerPacket(SyncKnowledgePacket.TYPE, SyncKnowledgePacket.STREAM_CODEC, SyncKnowledgePacket::onMessage)
                .registerPacket(WandPoofPacket.TYPE, WandPoofPacket.STREAM_CODEC, WandPoofPacket::onMessage)
                .registerPacket(ManaSparklePacket.TYPE, ManaSparklePacket.STREAM_CODEC, ManaSparklePacket::onMessage)
                .registerPacket(SyncCooldownsPacket.TYPE, SyncCooldownsPacket.STREAM_CODEC, SyncCooldownsPacket::onMessage)
                .registerPacket(SpellTrailPacket.TYPE, SpellTrailPacket.STREAM_CODEC, SpellTrailPacket::onMessage)
                .registerPacket(SpellImpactPacket.TYPE, SpellImpactPacket.STREAM_CODEC, SpellImpactPacket::onMessage)
                .registerPacket(TileToClientPacket.TYPE, TileToClientPacket.STREAM_CODEC, TileToClientPacket::onMessage)
                .registerPacket(TeleportArrivalPacket.TYPE, TeleportArrivalPacket.STREAM_CODEC, TeleportArrivalPacket::onMessage)
                .registerPacket(SpellBoltPacket.TYPE, SpellBoltPacket.STREAM_CODEC, SpellBoltPacket::onMessage)
                .registerPacket(SyncStatsPacket.TYPE, SyncStatsPacket.STREAM_CODEC, SyncStatsPacket::onMessage)
                .registerPacket(SyncAttunementsPacket.TYPE, SyncAttunementsPacket.STREAM_CODEC, SyncAttunementsPacket::onMessage)
                .registerPacket(PlayClientSoundPacket.TYPE, PlayClientSoundPacket.STREAM_CODEC, PlayClientSoundPacket::onMessage)
                .registerPacket(OfferingChannelPacket.TYPE, OfferingChannelPacket.STREAM_CODEC, OfferingChannelPacket::onMessage)
                .registerPacket(PropMarkerPacket.TYPE, PropMarkerPacket.STREAM_CODEC, PropMarkerPacket::onMessage)
                .registerPacket(RemovePropMarkerPacket.TYPE, RemovePropMarkerPacket.STREAM_CODEC, RemovePropMarkerPacket::onMessage)
                .registerPacket(SyncCompanionsPacket.TYPE, SyncCompanionsPacket.STREAM_CODEC, SyncCompanionsPacket::onMessage)
                .registerPacket(PotionExplosionPacket.TYPE, PotionExplosionPacket.STREAM_CODEC, PotionExplosionPacket::onMessage)
                .registerPacket(SpellcraftingRunePacket.TYPE, SpellcraftingRunePacket.STREAM_CODEC, SpellcraftingRunePacket::onMessage)
                .registerPacket(OpenGrimoireScreenPacket.TYPE, OpenGrimoireScreenPacket.STREAM_CODEC, OpenGrimoireScreenPacket::onMessage)
                .registerPacket(SyncWardPacket.TYPE, SyncWardPacket.STREAM_CODEC, SyncWardPacket::onMessage)
                .registerPacket(OpenStaticBookScreenPacket.TYPE, OpenStaticBookScreenPacket.STREAM_CODEC, OpenStaticBookScreenPacket::onMessage)
                .registerPacket(OpenEnchantedBookScreenPacket.TYPE, OpenEnchantedBookScreenPacket.STREAM_CODEC, OpenEnchantedBookScreenPacket::onMessage)
                .registerPacket(SyncLinguisticsPacket.TYPE, SyncLinguisticsPacket.STREAM_CODEC, SyncLinguisticsPacket::onMessage)
                .registerPacket(ContainerSetVarintDataPacket.TYPE, ContainerSetVarintDataPacket.STREAM_CODEC, ContainerSetVarintDataPacket::onMessage)
                .registerPacket(UnlockDisciplinePacket.TYPE, UnlockDisciplinePacket.STREAM_CODEC, UnlockDisciplinePacket::onMessage)
                .registerPacket(SetActiveRecipeDisplayPacket.TYPE, SetActiveRecipeDisplayPacket.STREAM_CODEC, SetActiveRecipeDisplayPacket::onMessage)
                // Server-bound play channel packets
                .registerPacket(SyncProgressPacket.TYPE, SyncProgressPacket.STREAM_CODEC, SyncProgressPacket::onMessage)
                .registerPacket(SyncResearchFlagsPacket.TYPE, SyncResearchFlagsPacket.STREAM_CODEC, SyncResearchFlagsPacket::onMessage)
                .registerPacket(ScanItemPacket.TYPE, ScanItemPacket.STREAM_CODEC, ScanItemPacket::onMessage)
                .registerPacket(ScanPositionPacket.TYPE, ScanPositionPacket.STREAM_CODEC, ScanPositionPacket::onMessage)
                .registerPacket(AnalysisActionPacket.TYPE, AnalysisActionPacket.STREAM_CODEC, AnalysisActionPacket::onMessage)
                .registerPacket(SetSpellNamePacket.TYPE, SetSpellNamePacket.STREAM_CODEC, SetSpellNamePacket::onMessage)
                .registerPacket(SetSpellComponentTypeIndexPacket.TYPE, SetSpellComponentTypeIndexPacket.STREAM_CODEC, SetSpellComponentTypeIndexPacket::onMessage)
                .registerPacket(SetSpellComponentPropertyPacket.TYPE, SetSpellComponentPropertyPacket.STREAM_CODEC, SetSpellComponentPropertyPacket::onMessage)
                .registerPacket(TileToServerPacket.TYPE, TileToServerPacket.STREAM_CODEC, TileToServerPacket::onMessage)
                .registerPacket(ResetFallDistancePacket.TYPE, ResetFallDistancePacket.STREAM_CODEC, ResetFallDistancePacket::onMessage)
                .registerPacket(StartProjectPacket.TYPE, StartProjectPacket.STREAM_CODEC, StartProjectPacket::onMessage)
                .registerPacket(CompleteProjectPacket.TYPE, CompleteProjectPacket.STREAM_CODEC, CompleteProjectPacket::onMessage)
                .registerPacket(SetProjectMaterialSelectionPacket.TYPE, SetProjectMaterialSelectionPacket.STREAM_CODEC, SetProjectMaterialSelectionPacket::onMessage)
                .registerPacket(ScanEntityPacket.TYPE, ScanEntityPacket.STREAM_CODEC, ScanEntityPacket::onMessage)
                .registerPacket(SetResearchTopicHistoryPacket.TYPE, SetResearchTopicHistoryPacket.STREAM_CODEC, SetResearchTopicHistoryPacket::onMessage)
                .registerPacket(SetActiveSpellPacket.TYPE, SetActiveSpellPacket.STREAM_CODEC, SetActiveSpellPacket::onMessage)
                .registerPacket(WithdrawCaskEssencePacket.TYPE, WithdrawCaskEssencePacket.STREAM_CODEC, WithdrawCaskEssencePacket::onMessage)
                .registerPacket(ChangeScribeTableModePacket.TYPE, ChangeScribeTableModePacket.STREAM_CODEC, ChangeScribeTableModePacket::onMessage)
                .registerPacket(TranscribeActionPacket.TYPE, TranscribeActionPacket.STREAM_CODEC, TranscribeActionPacket::onMessage)
                .registerPacket(StudyVocabularyActionPacket.TYPE, StudyVocabularyActionPacket.STREAM_CODEC, StudyVocabularyActionPacket::onMessage)
                .registerPacket(UnlockGridNodeActionPacket.TYPE, UnlockGridNodeActionPacket.STREAM_CODEC, UnlockGridNodeActionPacket::onMessage)
                ;
    }
}
