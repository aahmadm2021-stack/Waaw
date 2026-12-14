package com.voiceroom.services;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.example.common.utils.RxCallBack;
import com.example.common.utils.log.L;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomPkInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomService extends Service {
    public static final vmkneqpo cmdkheqj = new vmkneqpo(null);
    public static final String rmdnweqx = "key_room_info";
    public static final String rmykpgbt = "key_room_is_recovery";
    public VoiceRoomInfoBean ikhwpfjl;
    public final String rayksgxt = "VoiceRoomService";
    public final idynwqps ivramyku = new idynwqps();
    public final List<com.voiceroom.base.vmkneqpo> adhwqgfj = kotlin.collections.rachnptu.adhwqgfj(new RTCService(), new rachnptu(), new rayksgxt(), new ivramyku(), new irdyhqob(), new WsService(), new icdkqoxt(), new imynwpfb(), new vryhnwqf(), new MusicPlayerService(), new ircmdwst(), new neqsfblt(), new PkService(), new ikhwpfjl(), new BalootService(), new LuckyBagService(), new BaiShunService(), new SudGameService(), new rmdnweqx(this), new iramdesf());
    public final com.voiceroom.bean.rmykpgbt vrmdykex = new com.voiceroom.bean.rmykpgbt();
    public final cmnpsoju irdyhqob = new cmnpsoju(this);

    public static final class cmnpsoju extends Binder {
        public VoiceRoomService vmkneqpo;
        public final RxCallBack<com.voiceroom.bean.rmykpgbt> cmnpsoju = new RxCallBack<>();
        public final RxCallBack<Boolean> ameqpsol = new RxCallBack<>();

        public cmnpsoju(VoiceRoomService voiceRoomService) {
            this.vmkneqpo = voiceRoomService;
        }

        public final void adhwqgfj() {
            kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rcdeqgof(cmnpsoju()), null, null, null, false, null, 63);
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService != null) {
                voiceRoomService.stopSelf();
            }
        }

        public final VoiceRoomInfoBean ameqpsol() {
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService != null) {
                return voiceRoomService.ikhwpfjl;
            }
            return null;
        }

        public final String cmnpsoju() {
            VoiceRoomInfoBean voiceRoomInfoBean;
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService == null || (voiceRoomInfoBean = voiceRoomService.ikhwpfjl) == null) {
                return null;
            }
            return voiceRoomInfoBean.vmnepjlt();
        }

        public final void ivramyku() {
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService != null) {
                this.cmnpsoju.vmkneqpo(voiceRoomService.vrmdykex);
            }
        }

        public final <T extends com.voiceroom.base.vmkneqpo> T rayksgxt(Class<T> cls) throws RuntimeException {
            List<com.voiceroom.base.vmkneqpo> list;
            Object next;
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService != null && (list = voiceRoomService.adhwqgfj) != null) {
                Iterator it = ((Iterable) list).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((com.voiceroom.base.vmkneqpo) next).getClass().getName().equals(cls.getName()));
                T t = (T) next;
                if (t != null) {
                    return t;
                }
            }
            throw new RuntimeException("先注册该服务到allService");
        }

        public final com.voiceroom.bean.rmykpgbt vmkneqpo() {
            VoiceRoomService voiceRoomService = this.vmkneqpo;
            if (voiceRoomService != null) {
                return voiceRoomService.vrmdykex;
            }
            return null;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public final IBinder onBind(Intent intent) {
        L.vmkneqpo(this.rayksgxt, "onBind");
        return this.irdyhqob;
    }

    public final void onCreate() {
        super.onCreate();
        L.vrmdykex(this.rayksgxt, "onCreate");
        if (!rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        com.example.common.utils.rcmdsgjl.rayksgxt = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.VoiceRoomService.onCreate.1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                VoiceRoomService.this.irdyhqob.adhwqgfj();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    public final void onDestroy() {
        com.blankj.utilcode.util.vrmdykex.ikhwpfjl(new Object[]{this.rayksgxt, "onDestroy"});
        super.onDestroy();
        for (com.voiceroom.base.vmkneqpo vmkneqpoVar : this.adhwqgfj) {
            vmkneqpoVar.vmkneqpo();
            kotlinx.coroutines.iramdesf.ivramyku(vmkneqpoVar.adhwqgfj);
            if (!vmkneqpoVar.ivramyku.ivramyku) {
                vmkneqpoVar.ivramyku.dispose();
            }
        }
        if (rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
        String str = com.example.common.utils.rcmdsgjl.ameqpsol;
        VoiceRoomInfoBean voiceRoomInfoBean = this.ikhwpfjl;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null)) {
            com.example.common.utils.rcmdsgjl.ameqpsol = null;
        }
        com.example.common.utils.rcmdsgjl.rayksgxt = null;
        this.irdyhqob.vmkneqpo = null;
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final <T> void onEvent(com.example.common.event.vmkneqpo<T> vmkneqpoVar) {
        String str;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps;
        VoiceRoomInfoBean voiceRoomInfoBean;
        VoiceRoomInfoBean voiceRoomInfoBean2;
        VoiceRoomInfoBean voiceRoomInfoBean3;
        String str2 = vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo : null;
        cmnpsoju cmnpsojuVar = this.irdyhqob;
        if (str2 != null) {
            int iHashCode = str2.hashCode();
            if (iHashCode != -2128862637) {
                if (iHashCode != 689426020) {
                    if (iHashCode == 1371074554 && str2.equals("voice/end/notify")) {
                        cmnpsojuVar.adhwqgfj();
                        cmnpsojuVar.ameqpsol.vmkneqpo(Boolean.TRUE);
                    }
                } else if (str2.equals("user/login/out")) {
                    cmnpsojuVar.adhwqgfj();
                }
            } else if (str2.equals("user/room/followstatus")) {
                Object obj = vmkneqpoVar.cmnpsoju;
                irahqgxt.adhwqgfj adhwqgfjVar = obj instanceof irahqgxt.adhwqgfj ? (irahqgxt.adhwqgfj) obj : null;
                if (adhwqgfjVar != null && (voiceRoomInfoBean3 = this.ikhwpfjl) != null) {
                    voiceRoomInfoBean3.ivcywqou(adhwqgfjVar.cmnpsoju);
                }
            }
        }
        Object obj2 = vmkneqpoVar != null ? vmkneqpoVar.cmnpsoju : null;
        irahqgxt.ivramyku ivramykuVar = obj2 instanceof irahqgxt.ivramyku ? (irahqgxt.ivramyku) obj2 : null;
        if (ivramykuVar != null) {
            VoiceRoomInfoBean voiceRoomInfoBean4 = this.ikhwpfjl;
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(ivramykuVar.vmkneqpo, voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.vmnepjlt() : null)) {
                String str3 = ivramykuVar.cmnpsoju;
                if (str3 != null && (voiceRoomInfoBean2 = this.ikhwpfjl) != null) {
                    voiceRoomInfoBean2.anwgbxtu(str3);
                }
                String strRayksgxt = ivramykuVar.rayksgxt;
                if (strRayksgxt != null && (voiceRoomInfoBean = this.ikhwpfjl) != null) {
                    voiceRoomInfoBean.irmneolu(strRayksgxt);
                }
                imynwpfb imynwpfbVar = (imynwpfb) cmnpsojuVar.rayksgxt(imynwpfb.class);
                VoiceRoomInfoBean voiceRoomInfoBean5 = this.ikhwpfjl;
                String strVrmdykex = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.vrmdykex() : null;
                if (strRayksgxt != null) {
                    str = strRayksgxt;
                } else {
                    VoiceRoomInfoBean voiceRoomInfoBean6 = this.ikhwpfjl;
                    if (voiceRoomInfoBean6 != null) {
                        strRayksgxt = voiceRoomInfoBean6.rayksgxt();
                        str = strRayksgxt;
                    } else {
                        str = null;
                    }
                }
                VoiceRoomInfoBean voiceRoomInfoBean7 = this.ikhwpfjl;
                String strRcmdsgjl = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.rcmdsgjl() : null;
                VoiceRoomInfoBean voiceRoomInfoBean8 = this.ikhwpfjl;
                String strMyweqsfj = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.myweqsfj() : null;
                VoiceRoomInfoBean voiceRoomInfoBean9 = this.ikhwpfjl;
                String strIramdesf = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.iramdesf() : null;
                VoiceRoomInfoBean voiceRoomInfoBean10 = this.ikhwpfjl;
                String strRweobxtu = voiceRoomInfoBean10 != null ? voiceRoomInfoBean10.rweobxtu() : null;
                VoiceRoomInfoBean voiceRoomInfoBean11 = this.ikhwpfjl;
                String strAmeqpsol = voiceRoomInfoBean11 != null ? voiceRoomInfoBean11.ameqpsol() : null;
                VoiceRoomInfoBean voiceRoomInfoBean12 = this.ikhwpfjl;
                String strIvhgbltu = voiceRoomInfoBean12 != null ? voiceRoomInfoBean12.ivhgbltu() : null;
                VoiceRoomInfoBean voiceRoomInfoBean13 = this.ikhwpfjl;
                String strRayksgxt2 = (voiceRoomInfoBean13 == null || (voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean13.idynwqps()) == null) ? null : voiceRoomPkInfoBeanIdynwqps.rayksgxt();
                VoiceRoomInfoBean voiceRoomInfoBean14 = this.ikhwpfjl;
                imynwpfbVar.ikhwpfjl.vmkneqpo(new UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo(strVrmdykex, str, strRcmdsgjl, strMyweqsfj, strIramdesf, strRweobxtu, strAmeqpsol, strIvhgbltu, strRayksgxt2, voiceRoomInfoBean14 != null ? voiceRoomInfoBean14.irayejlu() : null));
            }
        }
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        String strIvramyku = ivdykwfb.cmnpsoju.ivramyku(i, i2, "onStartCommand flags = ", " , startId = ");
        String str = this.rayksgxt;
        com.blankj.utilcode.util.vrmdykex.ikhwpfjl(new Object[]{str, strIvramyku});
        if (intent == null) {
            stopSelf();
            return super.onStartCommand((Intent) null, i, i2);
        }
        boolean booleanExtra = intent.getBooleanExtra(rmykpgbt, false);
        Iterable iterable = this.adhwqgfj;
        if (booleanExtra) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ((com.voiceroom.base.vmkneqpo) it.next()).rayksgxt();
            }
        } else {
            Serializable serializableExtra = intent.getSerializableExtra(rmdnweqx);
            VoiceRoomInfoBean voiceRoomInfoBean = serializableExtra instanceof VoiceRoomInfoBean ? (VoiceRoomInfoBean) serializableExtra : null;
            if (voiceRoomInfoBean == null) {
                L.ameqpsol(str, "请使用 VoiceRoomService.key_room_info 传递一个VoiceRoomInfoBean对象过来");
                stopSelf();
            } else if (this.ikhwpfjl == null) {
                this.ikhwpfjl = voiceRoomInfoBean;
                Iterable<com.voiceroom.base.vmkneqpo> iterable2 = iterable;
                for (com.voiceroom.base.vmkneqpo vmkneqpoVar : iterable2) {
                    vmkneqpoVar.getClass();
                    com.voiceroom.bean.rmykpgbt myVoiceRoomConfigBean = this.vrmdykex;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(myVoiceRoomConfigBean, "myVoiceRoomConfigBean");
                    cmnpsoju binder = this.irdyhqob;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(binder, "binder");
                    idynwqps msgDispatcher = this.ivramyku;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msgDispatcher, "msgDispatcher");
                    vmkneqpoVar.vmkneqpo = voiceRoomInfoBean;
                    vmkneqpoVar.cmnpsoju = myVoiceRoomConfigBean;
                    vmkneqpoVar.ameqpsol = binder;
                    vmkneqpoVar.rayksgxt = msgDispatcher;
                }
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    ((com.voiceroom.base.vmkneqpo) it2.next()).cmnpsoju();
                }
                com.example.common.utils.rcmdsgjl.ameqpsol = voiceRoomInfoBean.vmnepjlt();
            }
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final boolean onUnbind(Intent intent) {
        com.blankj.utilcode.util.vrmdykex.ikhwpfjl(new Object[]{this.rayksgxt, "onUnbind"});
        return super.onUnbind(intent);
    }
}