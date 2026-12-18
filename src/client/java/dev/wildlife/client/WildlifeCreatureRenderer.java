package dev.wildlife.client;

import dev.wildlife.entity.WildlifeCreature;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.silverfish.SilverfishModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public final class WildlifeCreatureRenderer
        extends MobRenderer<WildlifeCreature, LivingEntityRenderState, SilverfishModel> {

    private static final Identifier TEXTURE =
            Identifier.withDefaultNamespace("textures/entity/silverfish.png");

    public WildlifeCreatureRenderer(EntityRendererProvider.Context context) {
        super(context, new SilverfishModel(context.bakeLayer(ModelLayers.SILVERFISH)), 0.12F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
