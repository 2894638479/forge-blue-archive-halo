package name.bluearchivehalo.forge

import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.fml.DistExecutor
import net.minecraftforge.fml.common.Mod

@Mod("blue_archive_halo")
class BlueArchiveHaloForge {
    init {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT) {
            Runnable {
                BlueArchiveHaloClientForge.initClient()
            }
        }
    }
}
