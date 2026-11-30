package rynnavinx.sspb.common.client.options.legacy;

import com.google.common.collect.ImmutableList;

import net.minecraft.network.chat.Component;

import net.minecraft.resources.ResourceLocation;
import org.embeddedt.embeddium.api.options.OptionIdentifier;
import org.embeddedt.embeddium.api.options.control.ControlValueFormatter;
import org.embeddedt.embeddium.api.options.control.SliderControl;
import org.embeddedt.embeddium.api.options.control.TickBoxControl;
import org.embeddedt.embeddium.api.options.structure.OptionFlag;
import org.embeddedt.embeddium.api.options.structure.OptionGroup;
import org.embeddedt.embeddium.api.options.structure.OptionImpl;
import org.embeddedt.embeddium.api.options.structure.OptionPage;
import rynnavinx.sspb.common.client.SSPBClientMod;
import rynnavinx.sspb.common.client.options.SSPBOptions;

import java.util.ArrayList;
import java.util.List;


public class SSPBGameOptionPages {

    private static final SSPBOptionsStorage sspbOpts = new SSPBOptionsStorage();


    public static OptionPage sspb() {
        List<OptionGroup> groups = new ArrayList<>();
        groups.add(OptionGroup.createBuilder()
                .setId(ResourceLocation.fromNamespaceAndPath("ssbp", "mgroup"))
                .add(OptionImpl.createBuilder(int.class, sspbOpts)
                        .setId(ResourceLocation.fromNamespaceAndPath("sspb", "shadowyness"))
                        .setName(Component.translatable("sspb.options.shadowyness.name"))
                        .setTooltip(Component.translatable("sspb.options.shadowyness.tooltip"))
                        .setControl(option -> new SliderControl(option, 0, 100, 1, ControlValueFormatter.percentage()))
                        .setBinding(SSPBOptions::updateShadowyness, opts -> opts.shadowynessPercent)
                        .setFlags(OptionFlag.REQUIRES_RENDERER_RELOAD)
                        .build())
                .add(OptionImpl.createBuilder(boolean.class, sspbOpts)
                        .setId(ResourceLocation.fromNamespaceAndPath("sspb", "onlyaffectpathblocks"))
                        .setName(Component.translatable("sspb.options.onlyaffectpathblocks.name"))
                        .setTooltip(Component.translatable("sspb.options.onlyaffectpathblocks.tooltip"))
                        .setControl(TickBoxControl::new)
                        .setBinding((opts, value) -> opts.onlyAffectPathBlocks = value, opts -> opts.onlyAffectPathBlocks)
                        .setFlags(OptionFlag.REQUIRES_RENDERER_RELOAD)
                        .build())
                .add(OptionImpl.createBuilder(boolean.class, sspbOpts)
                        .setId(ResourceLocation.fromNamespaceAndPath("sspb", "vanillapathblocklighting"))
                        .setName(Component.translatable("sspb.options.vanillapathblocklighting.name"))
                        .setTooltip(Component.translatable("sspb.options.vanillapathblocklighting.tooltip"))
                        .setControl(TickBoxControl::new)
                        .setBinding((opts, value) -> opts.vanillaPathBlockLighting = value, opts -> opts.vanillaPathBlockLighting)
                        .setFlags(OptionFlag.REQUIRES_RENDERER_RELOAD)
                        .build())
                .build());

        return new OptionPage(OptionIdentifier.create(ResourceLocation.fromNamespaceAndPath(SSPBClientMod.MOD_ID, "config")),Component.translatable("sspb.pages.sspb_page.name"), ImmutableList.copyOf(groups));
    }
}
