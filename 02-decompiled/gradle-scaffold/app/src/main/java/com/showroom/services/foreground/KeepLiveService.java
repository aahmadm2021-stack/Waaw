package com.showroom.services.foreground;

import android.content.Intent;
import android.os.Build;
import com.example.common.utils.log.L;
import com.showroom.services.ServiceManager;
import com.showroom.services.vmkneqpo;
import kotlin.ivramyku;
import kotlin.rayksgxt;
import kotlin.reflect.cdhnwfbx;

public final class KeepLiveService extends vmkneqpo {
    public final String ameqpsol = "KeepLiveService";
    public final rayksgxt ivramyku = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<adkhejbu.vmkneqpo>() { // from class: com.showroom.services.foreground.KeepLiveService$context$2
        @Override // irckwqgf.vmkneqpo
        public final adkhejbu.vmkneqpo invoke() {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            return adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
        }
    });
    public boolean rayksgxt;

    public final void adhwqgfj() {
        String str = this.ameqpsol;
        Intent intent = new Intent(rayksgxt(), ForegroundService.class);
        Intent intent2 = new Intent(rayksgxt(), RTCForegroundService.class);
        try {
            rayksgxt().stopService(intent);
        } catch (Exception e) {
            L.rayksgxt(str, new Object[]{"stopService ForegroundService", e});
        }
        try {
            rayksgxt().stopService(intent2);
        } catch (Exception e2) {
            L.rayksgxt(str, new Object[]{"stopService RTCForegroundService", e2});
        }
    }

    @Override // com.showroom.services.vmkneqpo
    public final void ameqpsol() {
        if (this.rayksgxt) {
            L.ameqpsol(this.ameqpsol, "已经开启过前台服务了,跳过");
        } else if (cdhnwfbx.cdhnwfbx(rayksgxt(), "android.permission.RECORD_AUDIO") == 0 && ServiceManager.vmkneqpo.cmnpsoju()) {
            ivramyku(true);
        } else {
            ivramyku(false);
        }
    }

    public final void ivramyku(boolean z) {
        adhwqgfj();
        Intent intent = z ? new Intent(rayksgxt(), RTCForegroundService.class) : new Intent(rayksgxt(), ForegroundService.class);
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                com.netease.nimlib.m.vmkneqpo.rmkwqpsb(rayksgxt(), intent);
            } else {
                rayksgxt().startService(intent);
            }
            L.ameqpsol(this.ameqpsol, "启动服务");
            this.rayksgxt = true;
        } catch (Exception e) {
            this.rayksgxt = false;
            e.printStackTrace();
            L.rayksgxt(KeepLiveService.class.getName(), new Object[]{"startService", e});
        }
    }

    public final adkhejbu.vmkneqpo rayksgxt() {
        return (adkhejbu.vmkneqpo) this.ivramyku.getValue();
    }

    @Override // com.showroom.services.vmkneqpo
    public final void vmkneqpo() {
        adhwqgfj();
    }

    @Override // com.showroom.services.vmkneqpo
    public final void cmnpsoju() {
    }
}