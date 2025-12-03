package name.bluearchivehalo.forge

import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.fml.DistExecutor
import net.minecraftforge.fml.common.Mod
import java.util.function.Supplier

@Mod("blue_archive_halo")
class BlueArchiveHaloForge {
    init {
        DistExecutor.safeRunWhenOn(Dist.CLIENT) {
            Supplier {
                Runnable {
                    BlueArchiveHaloClientForge.initClient()
                }
            } as DistExecutor.SafeRunnable?
        }
    }
}
