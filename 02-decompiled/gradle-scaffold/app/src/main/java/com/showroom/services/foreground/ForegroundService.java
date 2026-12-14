package com.showroom.services.foreground;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.appcompat.widget.ivhgbltu;
import com.blankj.utilcode.util.irdyhqob;
import com.example.common.utils.log.L;
import com.google.android.exoplayer2.audio.ivramyku;
import com.google.android.exoplayer2.util.ameqpsol;
import iveqsgju.vryhnwqf;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.cdhnwfbx;

public final class ForegroundService extends Service {
    public WeakReference<vmkneqpo> vrmdykex;
    public final String rayksgxt = "前台保活服务";
    public final String ivramyku = "WAAW";
    public final String adhwqgfj = "LocalNotificationID";
    public final int ikhwpfjl = irdyhqob.vmkneqpo("").cmnpsoju();

    public static final class vmkneqpo extends Binder {
        public vmkneqpo(ForegroundService service) {
            cdhnwfbx.adhwqgfj(service, "service");
        }
    }

    public final IBinder onBind(Intent intent) {
        WeakReference<vmkneqpo> weakReference = this.vrmdykex;
        if ((weakReference != null ? (vmkneqpo) weakReference.get() : null) == null) {
            this.vrmdykex = new WeakReference<>(new vmkneqpo(this));
        }
        WeakReference<vmkneqpo> weakReference2 = this.vrmdykex;
        if (weakReference2 != null) {
            return (vmkneqpo) weakReference2.get();
        }
        return null;
    }

    public final void onDestroy() {
        String str = this.rayksgxt;
        try {
            stopForeground(1);
        } catch (Exception e) {
            L.ameqpsol(str, "onDestroy Exception " + e);
        }
        WeakReference<vmkneqpo> weakReference = this.vrmdykex;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.vrmdykex = null;
        super.onDestroy();
        L.adhwqgfj(str, " onDestroy");
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        Notification notificationVmkneqpo;
        String str = this.rayksgxt;
        L.adhwqgfj(str, "onStartCommand");
        int i3 = this.ikhwpfjl;
        int i4 = Build.VERSION.SDK_INT;
        String str2 = this.ivramyku;
        if (i4 >= 26) {
            try {
                ivhgbltu.rmykpgbt();
                NotificationChannel notificationChannelVrmdykex = com.netease.nimlib.m.vmkneqpo.vrmdykex(str2, str2);
                ameqpsol.ameqpsol(notificationChannelVrmdykex, str2);
                com.google.android.exoplayer2.transformer.vmkneqpo.ircmdwst(notificationChannelVrmdykex);
                com.netease.nimlib.m.vmkneqpo.rkepsjbu(notificationChannelVrmdykex);
                ivhgbltu.vryhnwqf((NotificationManager) getSystemService(NotificationManager.class), notificationChannelVrmdykex);
            } catch (Exception e) {
                L.ameqpsol(str, "createNotificationChannel Exception " + e);
            }
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                vryhnwqf vryhnwqfVar = new vryhnwqf(this, str2);
                vryhnwqfVar.ivramyku = vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_title));
                vryhnwqfVar.adhwqgfj = vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_content));
                vryhnwqfVar.icmykgfx.icon = R.mipmap.notification_icon;
                notificationVmkneqpo = vryhnwqfVar.vmkneqpo();
            } else {
                vryhnwqf vryhnwqfVar2 = new vryhnwqf(this, str2);
                vryhnwqfVar2.ivramyku = vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_title));
                vryhnwqfVar2.adhwqgfj = vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_content));
                vryhnwqfVar2.adhwqgfj((Uri) null);
                vryhnwqfVar2.icmykgfx.icon = R.mipmap.notification_icon;
                notificationVmkneqpo = vryhnwqfVar2.vmkneqpo();
            }
            cdhnwfbx.ivramyku(notificationVmkneqpo, "{\n            if (Build.…)\n            }\n        }");
        } catch (Exception e2) {
            L.ameqpsol(str, "createNotification Exception " + e2);
            vryhnwqf vryhnwqfVar3 = new vryhnwqf(this, str2);
            vryhnwqfVar3.ivramyku = vryhnwqf.cmnpsoju("Waaw");
            vryhnwqfVar3.adhwqgfj = vryhnwqf.cmnpsoju("You are in the live stream.");
            vryhnwqfVar3.icmykgfx.icon = R.mipmap.notification_icon;
            notificationVmkneqpo = vryhnwqfVar3.vmkneqpo();
            cdhnwfbx.ivramyku(notificationVmkneqpo, "{\n            L.e(TAG, \"…       .build()\n        }");
        }
        try {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                ivramyku.rmdnweqx(this, i3, notificationVmkneqpo, i5 >= 30 ? 2 : 0);
            } else {
                startForeground(i3, notificationVmkneqpo);
            }
        } catch (Exception e3) {
            irdyhqob.vmkneqpo("").ameqpsol(i3 + 1, this.adhwqgfj);
            L.ameqpsol(str, "startForegroundNow Exception " + e3);
            stopSelf();
        }
        return 1;
    }

    public final void onTimeout(int i) {
        super.onTimeout(i);
        String str = this.rayksgxt;
        L.vmkneqpo(str, "onTimeout(startId = " + i + ")");
        try {
            stopForeground(1);
        } catch (Exception e) {
            L.ameqpsol(str, " onTimeout(startId: Int) Exception " + e);
        }
        stopSelf();
    }

    public final void onTimeout(int i, int i2) {
        super.onTimeout(i, i2);
        String strIrdyhqob = rayksgxt.irdyhqob(i, i2, "onTimeout(startId = ", ", fgsType = ", ")");
        String str = this.rayksgxt;
        L.vmkneqpo(str, strIrdyhqob);
        try {
            stopForeground(1);
        } catch (Exception e) {
            L.ameqpsol(str, "onTimeout(startId: Int, fgsType: Int) Exception " + e);
        }
        stopSelf();
    }
}