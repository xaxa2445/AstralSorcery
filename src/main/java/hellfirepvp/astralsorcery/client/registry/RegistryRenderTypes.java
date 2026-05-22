/*******************************************************************************
 * HellFirePvP / Astral Sorcery 2022
 *
 * All rights reserved.
 * The source code is available on github: https://github.com/HellFirePvP/AstralSorcery
 * For further details, see the License file there.
 ******************************************************************************/

package hellfirepvp.astralsorcery.client.registry;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import hellfirepvp.astralsorcery.AstralSorcery;
import hellfirepvp.astralsorcery.client.constellation.ConstellationRenderInfos;
import hellfirepvp.astralsorcery.client.lib.TexturesAS;
import hellfirepvp.astralsorcery.client.render.RenderStateBuilder;
import hellfirepvp.astralsorcery.client.resource.AbstractRenderableTexture;
import hellfirepvp.astralsorcery.client.resource.AssetLibrary;
import hellfirepvp.astralsorcery.client.resource.AssetLoader;
import hellfirepvp.astralsorcery.client.util.Blending;
import hellfirepvp.astralsorcery.client.util.image.SkyImageGenerator;
import hellfirepvp.astralsorcery.common.constellation.IConstellation;

import hellfirepvp.astralsorcery.common.registry.RegistryConstellations;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderStateShard;
import org.joml.Matrix4f; // MatrixMode se reemplaza con transformaciones de matriz JOML
import org.lwjgl.opengl.GL11;

import static hellfirepvp.astralsorcery.client.lib.RenderTypesAS.*;

/**
 * This class is part of the Astral Sorcery Mod
 * The complete source code for this mod can be found on github.
 * Class: RegistryRenderTypes
 * Created by HellFirePvP
 * Date: 05.06.2020 / 15:59
 */
public class RegistryRenderTypes {

    public static void init() {
        initEffectTypes();
        initEffects();
        initConstellationTypes();
        initGuiTypes();
        initTERTypes();
        initModels();
    }

    private static void initEffectTypes() {
        EFFECT_FX_GENERIC_PARTICLE = createType("effect_fx_generic_particle", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_PARTICLE_SMALL)
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_GENERIC_PARTICLE_DEPTH = createType("effect_fx_generic_particle_depth", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_PARTICLE_SMALL)
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .disableDepthMask()
                        .disableDepth()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_GENERIC_PARTICLE_ATLAS = createType("effect_fx_generic_particle_atlas", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_LIGHTNING = createType("effect_fx_lightning", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_LIGHTNING_PART)
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_LIGHTBEAM = createType("effect_fx_lightbeam", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_LIGHTBEAM)
                        .blend(Blending.ADDITIVE_ALPHA)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_CRYSTAL = createType("effect_fx_crystal", POSITION_COLOR_TEX_NORMAL, VertexFormat.Mode.TRIANGLES, 32768,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_MODEL_CRYSTAL_WHITE)
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_BURST = createType("effect_fx_burst", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_DYNAMIC_TEXTURE_SPRITE = createType("effect_fx_dynamic_texture_sprite", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_TEXTURE_SPRITE = createType("effect_fx_texture_sprite", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_CUBE_OPAQUE_ATLAS = createType("effect_fx_cube_opaque_atlas", DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .enableLighting()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_BLOCK_TRANSLUCENT = createType("effect_fx_block_translucent", DefaultVertexFormat.BLOCK,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.ADDITIVEDARK)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_BLOCK_TRANSLUCENT_DEPTH = createType("effect_fx_block_translucent_depth", DefaultVertexFormat.BLOCK,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.ADDITIVEDARK)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepth()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_CUBE_TRANSLUCENT_ATLAS = createType("effect_fx_cube_translucent_atlas", DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.ADDITIVEDARK)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_CUBE_TRANSLUCENT_ATLAS_DEPTH = createType("effect_fx_cube_translucent_atlas_depth", DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.ADDITIVEDARK)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .disableDepth()
                        .build());
        EFFECT_FX_CUBE_AREA_OF_EFFECT = createType("effect_fx_cube_area_of_effect", DefaultVertexFormat.POSITION_COLOR_TEX_LIGHTMAP,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_AREA_OF_EFFECT_CUBE)
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableCull()
                        .disableDepthMask()
                        .particleShaderTarget()
                        .build());
        EFFECT_FX_COLOR_SPHERE = createType("effect_fx_color_sphere", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.TRIANGLE_FAN, 32768,
                RenderStateBuilder.builder()
                        .blend(Blending.DEFAULT)
                        .disableTexture()
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .particleShaderTarget()
                        .build());
    }

    private static void initEffects() {
        EFFECT_LIGHTRAY_FAN = createType("effect_lightray_fan", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.TRIANGLE_FAN, 32768,
                RenderStateBuilder.builder()
                        .blend(Blending.ADDITIVE_ALPHA)
                        .disableDepthMask()
                        // .smoothShade() <- ELIMINADO: El shader lo gestiona
                        // .enableDiffuseLighting() <- ELIMINADO: Los efectos de luz suelen ser auto-iluminados
                        .shader(RenderStateBuilder.POS_COLOR_SHADER) // Shader básico para efectos de color
                        .vanillaBuilder()
                        .createCompositeState(false));

        CONSTELLATION_WORLD_STAR = createType("effect_render_cst_star", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_STAR_1)
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .build());

        CONSTELLATION_WORLD_CONNECTION = createType("effect_render_cst_connection", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_STAR_CONNECTION)
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .build());
    }

    private static void initConstellationTypes() {
        CONSTELLATION_DISCIDIA_BACKGROUND   = createConstellationBackgroundType(RegistryConstellations.DISCIDIA.get(), TexturesAS.TEX_DISCIDIA_BACKGROUND);
        CONSTELLATION_ARMARA_BACKGROUND     = createConstellationBackgroundType(RegistryConstellations.ARMARA.get(), TexturesAS.TEX_ARMARA_BACKGROUND);
        CONSTELLATION_VICIO_BACKGROUND      = createConstellationBackgroundType(RegistryConstellations.VICIO.get(), TexturesAS.TEX_VICIO_BACKGROUND);
        CONSTELLATION_AEVITAS_BACKGROUND    = createConstellationBackgroundType(RegistryConstellations.AEVITAS.get(), TexturesAS.TEX_AEVITAS_BACKGROUND);
        CONSTELLATION_EVORSIO_BACKGROUND    = createConstellationBackgroundType(RegistryConstellations.EVORSIO.get(), TexturesAS.TEX_EVORSIO_BACKGROUND);
        CONSTELLATION_LUCERNA_BACKGROUND    = createConstellationBackgroundType(RegistryConstellations.LUCERNA.get(), TexturesAS.TEX_LUCERNA_BACKGROUND);
        CONSTELLATION_MINERALIS_BACKGROUND  = createConstellationBackgroundType(RegistryConstellations.MINERALIS.get(), TexturesAS.TEX_MINERALIS_BACKGROUND);
        CONSTELLATION_HOROLOGIUM_BACKGROUND = createConstellationBackgroundType(RegistryConstellations.HOROLOGIUM.get(), TexturesAS.TEX_HOROLOGIUM_BACKGROUND);
        CONSTELLATION_OCTANS_BACKGROUND     = createConstellationBackgroundType(RegistryConstellations.OCTANS.get(), TexturesAS.TEX_OCTANS_BACKGROUND);
        CONSTELLATION_BOOTES_BACKGROUND     = createConstellationBackgroundType(RegistryConstellations.BOOTES.get(), TexturesAS.TEX_BOOTES_BACKGROUND);
        CONSTELLATION_FORNAX_BACKGROUND     = createConstellationBackgroundType(RegistryConstellations.FORNAX.get(), TexturesAS.TEX_FORNAX_BACKGROUND);
        CONSTELLATION_PELOTRIO_BACKGROUND   = createConstellationBackgroundType(RegistryConstellations.PELOTRIO.get(), TexturesAS.TEX_PELOTRIO_BACKGROUND);
        CONSTELLATION_GELU_BACKGROUND       = createConstellationBackgroundType(RegistryConstellations.GELU.get(), TexturesAS.TEX_GELU_BACKGROUND);
        CONSTELLATION_ULTERIA_BACKGROUND    = createConstellationBackgroundType(RegistryConstellations.ULTERIA.get(), TexturesAS.TEX_ULTERIA_BACKGROUND);
        CONSTELLATION_ALCARA_BACKGROUND     = createConstellationBackgroundType(RegistryConstellations.ALCARA.get(), TexturesAS.TEX_ALCARA_BACKGROUND);
        CONSTELLATION_VORUX_BACKGROUND      = createConstellationBackgroundType(RegistryConstellations.VORUX.get(), TexturesAS.TEX_VORUX_BACKGROUND);
    }

    private static void initGuiTypes() {
        GUI_MISC_INFO_STAR = createType("gui_misc_info_star", DefaultVertexFormat.POSITION_TEX,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_STAR_1)
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .build());
    }

    private static void initTERTypes() {
        TER_WELL_LIQUID = createType("ter_well_liquid", DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableDepthMask()
                        // IMPORTANTE: Definir el shader para líquidos con normales
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT)
                        .vanillaBuilder()
                        .createCompositeState(false));
        TER_CHALICE_LIQUID = createType("ter_chalice_liquid", POSITION_COLOR_TEX_NORMAL,
                RenderStateBuilder.builder()
                        .altasTexture()
                        .blend(Blending.DEFAULT)
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT)
                        .disableDepthMask()
                        // IMPORTANTE: Definir el shader para líquidos con normales
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT)
                        .vanillaBuilder()
                        .createCompositeState(false));
    }

    private static void initModels() {
        MODEL_ATTUNEMENT_ALTAR = createType("model_attunement_altar", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "attunement_altar"))
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_LENS_SOLID = createType("model_lens", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "lens_frame"))
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_LENS_GLASS = createType("model_lens_glass", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "lens_frame"))
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_LENS_COLORED_SOLID = createType("model_lens_colored", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "lens_color"))
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_LENS_COLORED_GLASS = createType("model_lens_colored_glass", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "lens_color"))
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_OBSERVATORY = createType("model_observatory", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "observatory"))
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_REFRACTION_TABLE = createType("model_refraction_table", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "refraction_table"))
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_REFRACTION_TABLE_GLASS = createType("model_refraction_table_glass", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "refraction_table"))
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_TELESCOPE = createType("model_telescope", DefaultVertexFormat.NEW_ENTITY,
                RenderStateBuilder.builder()
                        .texture(AssetLibrary.loadTexture(AssetLoader.TextureLocation.BLOCKS, "entity", "telescope"))
                        .blend(Blending.DEFAULT)
                        .disableCull()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .enableOverlay()
                        .build());

        MODEL_DEMON_WINGS = createType("model_demon_wings", POSITION_COLOR_TEX_NORMAL,
                RenderStateBuilder.builder()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .vanillaBuilder()
                        .createCompositeState(true));

        MODEL_CELESTIAL_WINGS = createType("model_celestial_wings", POSITION_COLOR_TEX_NORMAL,
                RenderStateBuilder.builder()
                        .texture(TexturesAS.TEX_MODEL_CELESTIAL_WINGS)
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .vanillaBuilder()
                        .createCompositeState(true));

        MODEL_WRAITH_WINGS = createType("model_wraith_wings", POSITION_COLOR_TEX_NORMAL,
                RenderStateBuilder.builder()
                        .enableLighting()
                        .shader(RenderStateBuilder.ENTITY_TRANSLUCENT) // El "nuevo" diffuse
                        .vanillaBuilder()
                        .createCompositeState(true));
    }

    public static RenderType createDepthProjectionType(int zoom) {
        return createType("player_starry_sky_layer", DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS, 256, false, true,
                RenderStateBuilder.builder()
                        .blend(Blending.ADDITIVE)
                        .texture(AssetLibrary.loadGeneratedResource(AstralSorcery.key("player_starry_sky_layer"), SkyImageGenerator::generateStarBackground, true))
                        // .alpha(0.001F) <- ELIMINA ESTA LÍNEA
                        .transparency(RenderStateBuilder.AS_TRANSLUCENT) // Usa esto en su lugar
                        .positionColorShader()
                        .vanillaBuilder()
                        .setTexturingState(new IdentityProjectionModelTexturingState(zoom))
                        .createCompositeState(false));
    }

    private static RenderType createType(String name, VertexFormat vertexFormat, RenderType.CompositeState state) {
        return createType(name, vertexFormat, VertexFormat.Mode.QUADS, 32768, state);
    }

    // Segunda sobrecarga: permite definir el modo de dibujo y tamaño del buffer
    private static RenderType createType(String name, VertexFormat vertexFormat, VertexFormat.Mode mode, int bufferSize, RenderType.CompositeState state) {
        return createType(name, vertexFormat, mode, bufferSize, false, false, state);
    }

    // Método base: utiliza RenderType.create (reemplaza a makeType)
    private static RenderType createType(String name, VertexFormat vertexFormat, VertexFormat.Mode mode, int bufferSize, boolean usesDelegateDrawing, boolean sortVertices, RenderType.CompositeState state) {
        return RenderType.create(
                AstralSorcery.key(name).toString(),
                vertexFormat,
                mode,
                bufferSize,
                usesDelegateDrawing,
                sortVertices,
                state
        );
    }

    private static RenderType createConstellationBackgroundType(IConstellation cst, AbstractRenderableTexture tex) {
        RenderType rType = createType("constellation_background_" + cst.getSimpleName(), DefaultVertexFormat.POSITION_COLOR_TEX,
                RenderStateBuilder.builder()
                        .texture(tex)
                        .blend(Blending.DEFAULT)
                        .disableDepthMask()
                        .build());

        ConstellationRenderInfos.registerBackground(cst, rType, tex);
        return rType;
    }

    private static class IdentityProjectionModelTexturingState extends RenderStateShard.TexturingStateShard {

        private final int zoom;

        public IdentityProjectionModelTexturingState(int zoom) {
            super("depth_projection_texturing_" + zoom, () -> {
                // Util.milliTime() -> Util.getMillis()
                float movementV = ((float) (Util.getMillis() % 200000L) / 200000.0F);

                // En 1.20.1 usamos JOML Matrix4f en lugar de manipulación directa de GL_TEXTURE
                org.joml.Matrix4f matrix = new org.joml.Matrix4f();
                matrix.translation(0.5F, 0.5F, 0.0F);
                matrix.scale(0.25F, 0.25F, 1.0F);
                matrix.translate(17.0F / zoom, (2.0F + zoom / 1.5F) * movementV, 0.0F);

                // rotatef -> rotate (en radianes)
                float degrees = ((zoom * zoom) * 4321.0F + zoom * 9.0F) * 2.0F;
                matrix.rotate((float) Math.toRadians(degrees), 0.0F, 0.0F, 1.0F);

                matrix.scale(4.5F - zoom / 4.0F, 4.5F - zoom / 4.0F, 1.0F);

                // Reemplaza mulTextureByProjModelView y setupEndPortalTexGen
                // El shader de "End Portal" o proyección se encarga de esto ahora
                RenderSystem.setTextureMatrix(matrix);
            }, () -> {
                // Reseteamos a la matriz identidad
                RenderSystem.setTextureMatrix(new org.joml.Matrix4f());
            });
            this.zoom = zoom;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            IdentityProjectionModelTexturingState that = (IdentityProjectionModelTexturingState) o;
            return zoom == that.zoom;
        }

        @Override
        public int hashCode() {
            return zoom;
        }
    }
}
