package hellfirepvp.astralsorcery.client.render;

import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.resource.BlockAtlasTexture;
import hellfirepvp.astralsorcery.client.util.Blending;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;

/**
 * This class is part of the Astral Sorcery Mod
 * Class: RenderStateBuilder
 * Corrected for Minecraft 1.20.1 (Forge) - Fixed Access Modifiers using inheritance.
 */
// Heredamos de RenderStateShard para poder acceder de forma nativa a los campos 'protected'
public class RenderStateBuilder extends RenderStateShard {

    private final RenderType.CompositeState.CompositeStateBuilder builder;

    // Ahora que heredamos, podemos exponer estos campos protegidos de manera pública para el resto del mod
    public static final TransparencyStateShard AS_TRANSLUCENT = TRANSLUCENT_TRANSPARENCY;
    public static final ShaderStateShard ENTITY_TRANSLUCENT = RENDERTYPE_ENTITY_TRANSLUCENT_SHADER;
    public static final ShaderStateShard POS_COLOR_SHADER = POSITION_COLOR_SHADER;

    // Constructor privado dummy para cumplir con el super() obligatorio
    private RenderStateBuilder(RenderType.CompositeState.CompositeStateBuilder builder) {
        super("as_render_state_builder", () -> {}, () -> {});
        this.builder = builder;
    }

    public static RenderStateBuilder builder() {
        return new RenderStateBuilder(RenderType.CompositeState.builder());
    }

    // --- TEXTURAS ---

    public RenderStateBuilder texture(AbstractRenderableTexture texture) {
        this.builder.setTextureState(texture.asState());
        return this;
    }

    public RenderStateBuilder altasTexture() {
        // Usamos el atlas personalizado de Astral, no el BLOCK_SHEET genérico
        this.builder.setTextureState(BlockAtlasTexture.getInstance().asState());
        return this;
    }

    public RenderStateBuilder disableTexture() {
        this.builder.setTextureState(NO_TEXTURE);
        return this;
    }

    // --- ESTADOS DE RENDER ---

    public RenderStateBuilder blend(Blending blendMode) {
        this.builder.setTransparencyState(blendMode.asState());
        return this;
    }

    public RenderStateBuilder disableDepth() {
        this.builder.setDepthTestState(NO_DEPTH_TEST);
        return this;
    }

    public RenderStateBuilder disableDepthMask() {
        this.builder.setWriteMaskState(COLOR_WRITE);
        return this;
    }

    public RenderStateBuilder enableDepthTest() {
        this.builder.setDepthTestState(LEQUAL_DEPTH_TEST);
        return this;
    }

    public RenderStateBuilder enableDepthMask() {
        // Restaura escritura completa: color + depth (estado normal de geometría)
        this.builder.setWriteMaskState(COLOR_DEPTH_WRITE);
        return this;
    }

    public RenderStateBuilder enableLighting() {
        this.builder.setLightmapState(LIGHTMAP);
        return this;
    }

    public RenderStateBuilder enableItemRendering() {
        this.builder.setLightmapState(LIGHTMAP);
        return this;
    }

    public RenderStateBuilder enableOverlay() {
        this.builder.setOverlayState(OVERLAY);
        return this;
    }

    public RenderStateBuilder disableCull() {
        this.builder.setCullState(NO_CULL);
        return this;
    }

    public RenderStateBuilder shader(ShaderStateShard shader) {
        this.builder.setShaderState(shader);
        return this;
    }

    public RenderStateBuilder transparency(TransparencyStateShard transparencyState) {
        this.builder.setTransparencyState(transparencyState);
        return this;
    }

    public RenderStateBuilder positionColorShader() {
        this.builder.setShaderState(POSITION_COLOR_SHADER);
        return this;
    }

    public RenderStateBuilder positionColorTexShader() {
        this.builder.setShaderState(POSITION_COLOR_TEX_SHADER);
        return this;
    }

    // --- TARGETS ---

    public RenderStateBuilder particleShaderTarget() {
        this.builder.setOutputState(PARTICLES_TARGET);
        return this;
    }

    // --- FINALIZADORES ---

    public RenderType.CompositeState.CompositeStateBuilder vanillaBuilder() {
        return this.builder;
    }

    public RenderType.CompositeState buildAsOverlay() {
        return this.builder.createCompositeState(true);
    }

    public RenderType.CompositeState build() {
        return this.builder.createCompositeState(false);
    }

}