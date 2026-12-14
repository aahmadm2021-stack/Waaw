package com.voiceroom.services;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import java.lang.ref.WeakReference;

public final class RTCForegroundService extends Service {
    public WeakReference<vmkneqpo> ikhwpfjl;
    public final String rayksgxt = "WAAW";
    public final String ivramyku = "LocalNotificationID";
    public final int adhwqgfj = com.blankj.utilcode.util.irdyhqob.vmkneqpo("").cmnpsoju();

    public static final class vmkneqpo extends Binder {
        public vmkneqpo(RTCForegroundService service) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(service, "service");
            new WeakReference(service);
        }
    }

    public final IBinder onBind(Intent intent) {
        WeakReference<vmkneqpo> weakReference = this.ikhwpfjl;
        if ((weakReference != null ? (vmkneqpo) weakReference.get() : null) == null) {
            this.ikhwpfjl = new WeakReference<>(new vmkneqpo(this));
        }
        WeakReference<vmkneqpo> weakReference2 = this.ikhwpfjl;
        if (weakReference2 != null) {
            return (vmkneqpo) weakReference2.get();
        }
        return null;
    }

    public final void onDestroy() {
        try {
            stopForeground(1);
        } catch (Exception e) {
            com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{"ForegroundService", "stopForeground error", e});
        }
        WeakReference<vmkneqpo> weakReference = this.ikhwpfjl;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.ikhwpfjl = null;
        super.onDestroy();
        com.blankj.utilcode.util.vrmdykex.ivramyku(new Object[]{"ForegroundService", "RTCForegroundService onDestroy"});
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        Notification notificationVmkneqpo;
        com.blankj.utilcode.util.vrmdykex.ivramyku(new Object[]{"ForegroundService", "RTCForegroundService onStartCommand"});
        int i3 = this.adhwqgfj;
        int i4 = Build.VERSION.SDK_INT;
        String str = this.rayksgxt;
        if (i4 >= 26) {
            try {
                androidx.appcompat.widget.ivhgbltu.rmykpgbt();
                NotificationChannel notificationChannelVrmdykex = com.netease.nimlib.m.vmkneqpo.vrmdykex(str, str);
                com.google.android.exoplayer2.util.ameqpsol.ameqpsol(notificationChannelVrmdykex, str);
                com.google.android.exoplayer2.transformer.vmkneqpo.ircmdwst(notificationChannelVrmdykex);
                com.netease.nimlib.m.vmkneqpo.rkepsjbu(notificationChannelVrmdykex);
                androidx.appcompat.widget.ivhgbltu.vryhnwqf((NotificationManager) getSystemService(NotificationManager.class), notificationChannelVrmdykex);
            } catch (Exception e) {
                com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{RTCForegroundService.class.getName(), "createNotificationChannel failed", e});
            }
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                iveqsgju.vryhnwqf vryhnwqfVar = new iveqsgju.vryhnwqf(this, str);
                vryhnwqfVar.ivramyku = iveqsgju.vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_title));
                vryhnwqfVar.adhwqgfj = iveqsgju.vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_content));
                vryhnwqfVar.icmykgfx.icon = R.mipmap.notification_icon;
                notificationVmkneqpo = vryhnwqfVar.vmkneqpo();
            } else {
                iveqsgju.vryhnwqf vryhnwqfVar2 = new iveqsgju.vryhnwqf(this, str);
                vryhnwqfVar2.ivramyku = iveqsgju.vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_title));
                vryhnwqfVar2.adhwqgfj = iveqsgju.vryhnwqf.cmnpsoju(getString(R.string.text_foreground_service_content));
                vryhnwqfVar2.adhwqgfj((Uri) null);
                vryhnwqfVar2.icmykgfx.icon = R.mipmap.notification_icon;
                notificationVmkneqpo = vryhnwqfVar2.vmkneqpo();
            }
            kotlin.jvm.internal.cdhnwfbx.ivramyku(notificationVmkneqpo, "{\n            if (Build.…)\n            }\n        }");
        } catch (Exception e2) {
            com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{RTCForegroundService.class.getName(), "createNotification failed", e2});
            iveqsgju.vryhnwqf vryhnwqfVar3 = new iveqsgju.vryhnwqf(this, str);
            vryhnwqfVar3.ivramyku = iveqsgju.vryhnwqf.cmnpsoju("Waaw");
            vryhnwqfVar3.adhwqgfj = iveqsgju.vryhnwqf.cmnpsoju("Live room is running~");
            vryhnwqfVar3.icmykgfx.icon = R.mipmap.notification_icon;
            notificationVmkneqpo = vryhnwqfVar3.vmkneqpo();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(notificationVmkneqpo, "{\n            uploadExce…       .build()\n        }");
        }
        try {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                int i6 = 0;
                boolean z = kotlin.reflect.cdhnwfbx.cdhnwfbx(this, "android.permission.RECORD_AUDIO") == 0;
                if (i5 >= 30) {
                    i6 = z ? 130 : 2;
                }
                startForeground(i3, notificationVmkneqpo, i6);
            } else {
                startForeground(i3, notificationVmkneqpo);
            }
        } catch (Exception e3) {
            com.blankj.utilcode.util.irdyhqob.vmkneqpo("").ameqpsol(i3 + 1, this.ivramyku);
            com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{RTCForegroundService.class.getName(), "startForeground failed", e3});
            stopSelf();
        }
        return 1;
    }

    public final void onTimeout(int i) {
        super.onTimeout(i);
        com.blankj.utilcode.util.vrmdykex.vrmdykex(new Object[]{"ForegroundService", rweobxtu.ameqpsol.adhwqgfj(i, "RTCForegroundService onTimeout: ")});
        try {
            stopForeground(1);
        } catch (Exception e) {
            com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{"ForegroundService", "onTimeout stopForeground error", e});
        }
        stopSelf();
    }

    public final void onTimeout(int i, int i2) {
        super.onTimeout(i, i2);
        com.blankj.utilcode.util.vrmdykex.vrmdykex(new Object[]{"ForegroundService", ivdykwfb.cmnpsoju.ivramyku(i, i2, "RTCForegroundService onTimeout: ", ", type: ")});
        try {
            stopForeground(1);
        } catch (Exception e) {
            com.blankj.utilcode.util.vrmdykex.cmnpsoju(new Object[]{"ForegroundService", "onTimeout stopForeground error", e});
        }
        stopSelf();
    }
}