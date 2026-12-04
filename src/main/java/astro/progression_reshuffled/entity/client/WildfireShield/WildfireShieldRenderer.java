package astro.progression_reshuffled.entity.client.WildfireShield;

import astro.progression_reshuffled.ProgressionReshuffled;
import astro.progression_reshuffled.entity.client.ModEntityModelLayers;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.BannerBlockEntityRenderer;
import net.minecraft.client.render.command.ModelCommandRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.ShieldEntityModel;
import net.minecraft.client.render.item.model.special.ShieldModelRenderer;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.SpriteIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.Objects;
import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class WildfireShieldRenderer implements SpecialModelRenderer<ComponentMap> {
    private final WildfireShieldModel model;

    private static final Identifier WILDFIRE_SHIELD_NOPATTERN = Identifier.of(ProgressionReshuffled.MOD_ID, "textures/entity/wildfire_shield/wildfire_shield_nopattern.png");

    public WildfireShieldRenderer(WildfireShieldModel model) {
        this.model = model;
    }

    @Nullable
    public ComponentMap getData(ItemStack itemStack) {
        return itemStack.getImmutableComponents();
    }

    @Override
    public void render(@Nullable ComponentMap data, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, boolean glint, int i) {
        matrices.push();
        matrices.scale(1.0f, -1.0f, -1.0f);

        queue.submitModelPart(this.model.getHandle(), matrices, this.model.getLayer(WILDFIRE_SHIELD_NOPATTERN), light, overlay, null, false, glint, -1, null, i);
        queue.submitModelPart(this.model.getPlate(), matrices, this.model.getLayer(WILDFIRE_SHIELD_NOPATTERN), light, overlay, null, false, glint, -1, null, i);

        matrices.pop();
    }

    @Override
    public void collectVertices(Consumer<Vector3fc> consumer) {
        MatrixStack matrixStack = new MatrixStack();
        matrixStack.scale(1.0F, -1.0F, -1.0F);
        this.model.getRootPart().collectVertices(matrixStack, consumer);
    }

    @Environment(EnvType.CLIENT)
    public record Unbaked() implements SpecialModelRenderer.Unbaked {
        public static final WildfireShieldRenderer.Unbaked INSTANCE = new WildfireShieldRenderer.Unbaked();
        public static final MapCodec<WildfireShieldRenderer.Unbaked> CODEC = MapCodec.unit(INSTANCE);

        @Override
        public @Nullable SpecialModelRenderer<?> bake(BakeContext context) {
            return new WildfireShieldRenderer(new WildfireShieldModel(context.entityModelSet().getModelPart(WildfireShieldModel.WILDFIRE_SHIELD)));
        }

        public MapCodec<WildfireShieldRenderer.Unbaked> getCodec() {
            return CODEC;
        }
    }
}