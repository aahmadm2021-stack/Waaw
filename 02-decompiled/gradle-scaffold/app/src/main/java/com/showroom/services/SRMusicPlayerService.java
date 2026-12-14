package com.showroom.services;

import com.example.common.utils.RxCallBack;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.showroom.bean.SRMusicMediaPlayerState;
import com.showroom.bean.SRMusicPlayerStatusBean;
import com.showroom.bean.SRMusicPlayerStatusBeanKt;
import com.showroom.bean.SRMusicProgressBean;
import com.showroom.bean.SRPlayerStatusRecord;
import com.showroom.services.music.SRVolcanoMusicPlayer;
import com.silachat.database.SilaChatDataBase;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.data.AudioMixingType;
import com.ss.bytertc.engine.data.MediaPlayerConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.neqsfblt;
import kotlin.random.Random;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import org.greenrobot.eventbus.ThreadMode;

public final class SRMusicPlayerService extends com.showroom.services.vmkneqpo {
    public final SRMusicPlayerStatusBean adhwqgfj;
    public final RxCallBack<Boolean> cmdkheqj;
    public final SRVolcanoMusicPlayer ikhwpfjl;
    public final RxCallBack<SRMusicProgressBean> irdyhqob;
    public final RxCallBack<Boolean> rmdnweqx;
    public final cmnpsoju rmykpgbt;
    public final RxCallBack<SRMusicPlayerStatusBean> vrmdykex;
    public final kotlin.rayksgxt ameqpsol = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<amdkgftu.vmkneqpo>() { // from class: com.showroom.services.SRMusicPlayerService$mMusicDao$2
        @Override // irckwqgf.vmkneqpo
        public final amdkgftu.vmkneqpo invoke() {
            SilaChatDataBase.vmkneqpo vmkneqpoVar = SilaChatDataBase.vryhnwqf;
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            return vmkneqpoVar.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()).vrdkhpbx();
        }
    });
    public final ArrayList rayksgxt = new ArrayList();
    public final RxCallBack<List<vayheslt.vmkneqpo>> ivramyku = new RxCallBack<>();

    public static final class cmnpsoju implements com.showroom.services.music.vmkneqpo.InterfaceC٠٠٢٠vmkneqpo {

        public /* synthetic */ class vmkneqpo {
            public static final /* synthetic */ int[] vmkneqpo;

            static {
                int[] iArr = new int[SRMusicMediaPlayerState.values().length];
                try {
                    iArr[SRMusicMediaPlayerState.PLAY_ENDED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SRMusicMediaPlayerState.NO_PLAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                vmkneqpo = iArr;
            }
        }

        public cmnpsoju() {
        }

        @Override // com.showroom.services.music.vmkneqpo.InterfaceC٠٠٢٠vmkneqpo
        public final void cmnpsoju(SRMusicMediaPlayerState sRMusicMediaPlayerState) {
            vayheslt.vmkneqpo musicBean;
            SRMusicPlayerService sRMusicPlayerService = SRMusicPlayerService.this;
            SRMusicPlayerStatusBean sRMusicPlayerStatusBean = sRMusicPlayerService.adhwqgfj;
            if (sRMusicMediaPlayerState != sRMusicPlayerStatusBean.getPlayStatus()) {
                sRMusicPlayerStatusBean.setPlayStatus(sRMusicMediaPlayerState);
                sRMusicPlayerService.ihpsofjb();
            }
            int i = vmkneqpo.vmkneqpo[sRMusicMediaPlayerState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                sRMusicPlayerStatusBean.getMusicProgress().reset();
                sRMusicPlayerService.irdyhqob.vmkneqpo(sRMusicPlayerStatusBean.getMusicProgress());
                return;
            }
            if (kotlin.collections.rmykpgbt.irdyhqob(new MusicPlayMode[]{MusicPlayMode.ikhwpfjl, MusicPlayMode.adhwqgfj}, sRMusicPlayerStatusBean.getPlayerMode())) {
                sRMusicPlayerService.rmdnweqx();
            } else {
                if (sRMusicPlayerStatusBean.getPlayerMode() != MusicPlayMode.vrmdykex || (musicBean = sRMusicPlayerStatusBean.getMusicBean()) == null) {
                    return;
                }
                sRMusicPlayerService.cmdkheqj(musicBean);
            }
        }

        @Override // com.showroom.services.music.vmkneqpo.InterfaceC٠٠٢٠vmkneqpo
        public final void vmkneqpo(long j, long j2) {
            SRMusicPlayerService sRMusicPlayerService = SRMusicPlayerService.this;
            sRMusicPlayerService.adhwqgfj.getMusicProgress().setCurrentTime(j2);
            sRMusicPlayerService.adhwqgfj.getMusicProgress().setTotalTime(j);
            sRMusicPlayerService.irdyhqob.vmkneqpo(sRMusicPlayerService.adhwqgfj.getMusicProgress());
        }
    }

    public /* synthetic */ class vmkneqpo {
        public static final /* synthetic */ int[] cmnpsoju;
        public static final /* synthetic */ int[] vmkneqpo;

        static {
            int[] iArr = new int[MusicPlayMode.values().length];
            try {
                MusicPlayMode.vmkneqpo vmkneqpoVar = MusicPlayMode.ivramyku;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            vmkneqpo = iArr;
            int[] iArr2 = new int[SRMusicMediaPlayerState.values().length];
            try {
                iArr2[SRMusicMediaPlayerState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[SRMusicMediaPlayerState.PAUSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            cmnpsoju = iArr2;
        }
    }

    public SRMusicPlayerService() {
        SRMusicPlayerStatusBean sRMusicPlayerStatusBean = new SRMusicPlayerStatusBean(null, null, null, 7, null);
        SRPlayerStatusRecord sRPlayerStatusRecord = (SRPlayerStatusRecord) mdhnqpfx.ameqpsol.cmnpsoju(SRPlayerStatusRecord.class, SRMusicPlayerStatusBeanKt.KEY_SR_MUSIC_PLAYER_STATUS);
        if (sRPlayerStatusRecord != null) {
            MusicPlayMode.vmkneqpo vmkneqpoVar = MusicPlayMode.ivramyku;
            int playerMode = sRPlayerStatusRecord.getPlayerMode();
            vmkneqpoVar.getClass();
            sRMusicPlayerStatusBean.setPlayerMode(playerMode != 0 ? playerMode != 1 ? playerMode != 2 ? MusicPlayMode.adhwqgfj : MusicPlayMode.vrmdykex : MusicPlayMode.ikhwpfjl : MusicPlayMode.adhwqgfj);
            sRMusicPlayerStatusBean.setVolumeValue(sRPlayerStatusRecord.getVolumeValue());
        }
        this.adhwqgfj = sRMusicPlayerStatusBean;
        this.ikhwpfjl = new SRVolcanoMusicPlayer(sRMusicPlayerStatusBean);
        this.vrmdykex = new RxCallBack<>();
        this.irdyhqob = new RxCallBack<>();
        this.cmdkheqj = new RxCallBack<>();
        this.rmdnweqx = new RxCallBack<>();
        this.rmykpgbt = new cmnpsoju();
    }

    public static final amdkgftu.vmkneqpo ivramyku(SRMusicPlayerService sRMusicPlayerService) {
        return (amdkgftu.vmkneqpo) sRMusicPlayerService.ameqpsol.getValue();
    }

    public static final void rayksgxt(SRMusicPlayerService sRMusicPlayerService) {
        vayheslt.vmkneqpo musicBean = sRMusicPlayerService.adhwqgfj.getMusicBean();
        if (musicBean == null || sRMusicPlayerService.rayksgxt.contains(musicBean)) {
            return;
        }
        kotlinx.coroutines.scheduling.cmnpsoju cmnpsojuVar = irayejlu.vmkneqpo;
        iramdesf.cdhnwfbx(sRMusicPlayerService.cmnpsoju, kotlinx.coroutines.internal.ircmdwst.vmkneqpo, null, new SRMusicPlayerService$checkDeleteCurrentPlayMusic$1$1(sRMusicPlayerService, null), 2);
    }

    public final void adhwqgfj(List<vayheslt.vmkneqpo> list) {
        iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$deleteMusic$1(this, list, null), 3);
    }

    @Override // com.showroom.services.vmkneqpo
    public final void ameqpsol() {
        final int i = 0;
        this.ikhwpfjl.cmnpsoju = this.rmykpgbt;
        if (!rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.vmkneqpo;
        try {
            int i2 = Result.rayksgxt;
            ikhwpfjl ikhwpfjlVar = (ikhwpfjl) ServiceManager.cmnpsoju(ikhwpfjl.class);
            rayknepf.vmkneqpo.vrdkhpbx(ikhwpfjlVar.rayksgxt.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.icdkqoxt
                public final /* synthetic */ SRMusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    switch (i) {
                        case 0:
                            SRMusicPlayerService this_runCatching = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching, "$this_runCatching");
                            this_runCatching.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack = this_runCatching.cmdkheqj;
                            Boolean bool = Boolean.FALSE;
                            rxCallBack.vmkneqpo(bool);
                            this_runCatching.rmdnweqx.vmkneqpo(bool);
                            break;
                        case 1:
                            SRMusicPlayerService this_runCatching2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching2, "$this_runCatching");
                            this_runCatching2.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack2 = this_runCatching2.cmdkheqj;
                            Boolean bool2 = Boolean.FALSE;
                            rxCallBack2.vmkneqpo(bool2);
                            this_runCatching2.rmdnweqx.vmkneqpo(bool2);
                            break;
                        default:
                            SRMusicPlayerService this_runCatching3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching3, "$this_runCatching");
                            this_runCatching3.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack3 = this_runCatching3.cmdkheqj;
                            Boolean bool3 = Boolean.FALSE;
                            rxCallBack3.vmkneqpo(bool3);
                            this_runCatching3.rmdnweqx.vmkneqpo(bool3);
                            break;
                    }
                }
            }), vmkneqpoVar);
            final int i3 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(ikhwpfjlVar.ikhwpfjl.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.icdkqoxt
                public final /* synthetic */ SRMusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    switch (i3) {
                        case 0:
                            SRMusicPlayerService this_runCatching = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching, "$this_runCatching");
                            this_runCatching.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack = this_runCatching.cmdkheqj;
                            Boolean bool = Boolean.FALSE;
                            rxCallBack.vmkneqpo(bool);
                            this_runCatching.rmdnweqx.vmkneqpo(bool);
                            break;
                        case 1:
                            SRMusicPlayerService this_runCatching2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching2, "$this_runCatching");
                            this_runCatching2.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack2 = this_runCatching2.cmdkheqj;
                            Boolean bool2 = Boolean.FALSE;
                            rxCallBack2.vmkneqpo(bool2);
                            this_runCatching2.rmdnweqx.vmkneqpo(bool2);
                            break;
                        default:
                            SRMusicPlayerService this_runCatching3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching3, "$this_runCatching");
                            this_runCatching3.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack3 = this_runCatching3.cmdkheqj;
                            Boolean bool3 = Boolean.FALSE;
                            rxCallBack3.vmkneqpo(bool3);
                            this_runCatching3.rmdnweqx.vmkneqpo(bool3);
                            break;
                    }
                }
            }), vmkneqpoVar);
            final int i4 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(ikhwpfjlVar.cmdkheqj.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.icdkqoxt
                public final /* synthetic */ SRMusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    switch (i4) {
                        case 0:
                            SRMusicPlayerService this_runCatching = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching, "$this_runCatching");
                            this_runCatching.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack = this_runCatching.cmdkheqj;
                            Boolean bool = Boolean.FALSE;
                            rxCallBack.vmkneqpo(bool);
                            this_runCatching.rmdnweqx.vmkneqpo(bool);
                            break;
                        case 1:
                            SRMusicPlayerService this_runCatching2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching2, "$this_runCatching");
                            this_runCatching2.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack2 = this_runCatching2.cmdkheqj;
                            Boolean bool2 = Boolean.FALSE;
                            rxCallBack2.vmkneqpo(bool2);
                            this_runCatching2.rmdnweqx.vmkneqpo(bool2);
                            break;
                        default:
                            SRMusicPlayerService this_runCatching3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this_runCatching3, "$this_runCatching");
                            this_runCatching3.vryhnwqf();
                            RxCallBack<Boolean> rxCallBack3 = this_runCatching3.cmdkheqj;
                            Boolean bool3 = Boolean.FALSE;
                            rxCallBack3.vmkneqpo(bool3);
                            this_runCatching3.rmdnweqx.vmkneqpo(bool3);
                            break;
                    }
                }
            }), vmkneqpoVar);
            kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
        } catch (Throwable th) {
            int i5 = Result.rayksgxt;
            kotlin.ihpsofjb.vmkneqpo(th);
        }
        iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$refreshMusicList$1(this, false, null), 3);
        this.rmdnweqx.vmkneqpo(Boolean.valueOf(ServiceManager.vmkneqpo.cmnpsoju()));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    public final void cmdkheqj(vayheslt.vmkneqpo vmkneqpoVar) {
        Object next;
        IMediaPlayer iMediaPlayerVmkneqpo;
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            SRMusicPlayerStatusBean sRMusicPlayerStatusBean = this.adhwqgfj;
            sRMusicPlayerStatusBean.setMusicBean(vmkneqpoVar);
            sRMusicPlayerStatusBean.setPlayStatus(SRMusicMediaPlayerState.NO_PLAY);
            Iterator it = this.rayksgxt.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((vayheslt.vmkneqpo) next).adhwqgfj, vmkneqpoVar.adhwqgfj));
            if (((vayheslt.vmkneqpo) next) != null) {
                irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx> rmykpgbtVar = new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.services.SRMusicPlayerService$playMusic$2$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(Boolean bool) {
                        if (!bool.booleanValue()) {
                            SRMusicPlayerService sRMusicPlayerService = this.rayksgxt;
                            sRMusicPlayerService.adhwqgfj.setPlayStatus(SRMusicMediaPlayerState.NO_PLAY);
                            SRMusicPlayerStatusBean sRMusicPlayerStatusBean2 = sRMusicPlayerService.adhwqgfj;
                            sRMusicPlayerStatusBean2.getMusicProgress().reset();
                            sRMusicPlayerStatusBean2.setMusicBean(null);
                            sRMusicPlayerService.ihpsofjb();
                            sRMusicPlayerService.ikhwpfjl();
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
                SRVolcanoMusicPlayer sRVolcanoMusicPlayer = this.ikhwpfjl;
                sRVolcanoMusicPlayer.getClass();
                IMediaPlayer iMediaPlayerVmkneqpo2 = sRVolcanoMusicPlayer.vmkneqpo();
                if (iMediaPlayerVmkneqpo2 == null) {
                    rmykpgbtVar.invoke(Boolean.FALSE);
                    return;
                }
                if (sRVolcanoMusicPlayer.ivramyku.get(sRVolcanoMusicPlayer.rayksgxt) == SRMusicMediaPlayerState.PLAYING && (iMediaPlayerVmkneqpo = sRVolcanoMusicPlayer.vmkneqpo()) != null) {
                    iMediaPlayerVmkneqpo.stop();
                }
                MediaPlayerConfig mediaPlayerConfig = new MediaPlayerConfig();
                mediaPlayerConfig.startPos = (int) 0;
                kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                if (iMediaPlayerVmkneqpo2.open(vmkneqpoVar.cmnpsoju, mediaPlayerConfig) != 0) {
                    rmykpgbtVar.invoke(Boolean.FALSE);
                    return;
                }
                int volumeValue = sRVolcanoMusicPlayer.vmkneqpo.getVolumeValue();
                IMediaPlayer iMediaPlayerVmkneqpo3 = sRVolcanoMusicPlayer.vmkneqpo();
                if (iMediaPlayerVmkneqpo3 != null) {
                    iMediaPlayerVmkneqpo3.setVolume(volumeValue, AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT_AND_PUBLISH);
                }
                iMediaPlayerVmkneqpo2.start();
                com.showroom.services.music.vmkneqpo.InterfaceC٠٠٢٠vmkneqpo r9 = sRVolcanoMusicPlayer.cmnpsoju;
                if (r9 != null) {
                    r9.vmkneqpo(iMediaPlayerVmkneqpo2.getTotalDuration(), 0L);
                }
                iMediaPlayerVmkneqpo2.setProgressInterval(1000L);
                rmykpgbtVar.invoke(Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    @Override // com.showroom.services.vmkneqpo
    public final void cmnpsoju() {
        IMediaPlayer iMediaPlayerVmkneqpo;
        if (rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
        this.rmdnweqx.vmkneqpo(Boolean.FALSE);
        SRVolcanoMusicPlayer sRVolcanoMusicPlayer = this.ikhwpfjl;
        com.blankj.utilcode.util.vrmdykex.vmkneqpo(new Object[]{sRVolcanoMusicPlayer.ameqpsol, "onDestroy"});
        IMediaPlayer iMediaPlayerVmkneqpo2 = sRVolcanoMusicPlayer.vmkneqpo();
        if (iMediaPlayerVmkneqpo2 != null) {
            iMediaPlayerVmkneqpo2.setEventHandler(null);
        }
        if (sRVolcanoMusicPlayer.ivramyku.get(sRVolcanoMusicPlayer.rayksgxt) != SRMusicMediaPlayerState.PLAYING || (iMediaPlayerVmkneqpo = sRVolcanoMusicPlayer.vmkneqpo()) == null) {
            return;
        }
        iMediaPlayerVmkneqpo.stop();
    }

    public final void ihpsofjb() {
        this.vrmdykex.vmkneqpo(this.adhwqgfj);
    }

    public final void ikhwpfjl() {
        if (this.rayksgxt.isEmpty()) {
            return;
        }
        iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$filterNoExitMusic$1(this, null), 3);
    }

    public final void irdyhqob() {
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            IMediaPlayer iMediaPlayerVmkneqpo = this.ikhwpfjl.vmkneqpo();
            if (iMediaPlayerVmkneqpo != null) {
                iMediaPlayerVmkneqpo.pause();
            }
            this.adhwqgfj.setPlayStatus(SRMusicMediaPlayerState.PAUSING);
            ihpsofjb();
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.BACKGROUND)
    public final void receiverEvent(vchwpgol.vmkneqpo event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$refreshMusicList$1(this, false, null), 3);
    }

    public final void rmdnweqx() {
        vayheslt.vmkneqpo vmkneqpoVar;
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            ArrayList arrayList = this.rayksgxt;
            if (arrayList.isEmpty()) {
                return;
            }
            SRMusicPlayerStatusBean sRMusicPlayerStatusBean = this.adhwqgfj;
            if (vmkneqpo.vmkneqpo[sRMusicPlayerStatusBean.getPlayerMode().ordinal()] != 1) {
                int iRkepsjbu = neqsfblt.rkepsjbu(arrayList, sRMusicPlayerStatusBean.getMusicBean());
                vmkneqpoVar = iRkepsjbu >= arrayList.size() - 1 ? (vayheslt.vmkneqpo) arrayList.get(0) : (vayheslt.vmkneqpo) arrayList.get(iRkepsjbu + 1);
            } else if (arrayList.size() == 1) {
                vmkneqpoVar = (vayheslt.vmkneqpo) arrayList.get(0);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((vayheslt.vmkneqpo) obj, sRMusicPlayerStatusBean.getMusicBean())) {
                        arrayList2.add(obj);
                    }
                }
                vmkneqpoVar = (vayheslt.vmkneqpo) neqsfblt.imykhjxu(arrayList2, Random.rayksgxt);
            }
            File file = new File(vmkneqpoVar.cmnpsoju);
            if (file.isFile() && file.exists()) {
                cmdkheqj(vmkneqpoVar);
            } else {
                iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$refreshMusicList$1(this, true, null), 3);
            }
        }
    }

    public final void rmykpgbt() {
        vayheslt.vmkneqpo vmkneqpoVar;
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            ArrayList arrayList = this.rayksgxt;
            if (arrayList.isEmpty()) {
                return;
            }
            SRMusicPlayerStatusBean sRMusicPlayerStatusBean = this.adhwqgfj;
            if (vmkneqpo.vmkneqpo[sRMusicPlayerStatusBean.getPlayerMode().ordinal()] != 1) {
                int iRkepsjbu = neqsfblt.rkepsjbu(arrayList, sRMusicPlayerStatusBean.getMusicBean());
                vmkneqpoVar = iRkepsjbu <= 0 ? (vayheslt.vmkneqpo) neqsfblt.imynwpfb(arrayList) : (vayheslt.vmkneqpo) arrayList.get(iRkepsjbu - 1);
            } else if (arrayList.size() == 1) {
                vmkneqpoVar = (vayheslt.vmkneqpo) arrayList.get(0);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((vayheslt.vmkneqpo) obj, sRMusicPlayerStatusBean.getMusicBean())) {
                        arrayList2.add(obj);
                    }
                }
                vmkneqpoVar = (vayheslt.vmkneqpo) neqsfblt.imykhjxu(arrayList2, Random.rayksgxt);
            }
            File file = new File(vmkneqpoVar.cmnpsoju);
            if (file.isFile() && file.exists()) {
                cmdkheqj(vmkneqpoVar);
            } else {
                iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$refreshMusicList$1(this, true, null), 3);
            }
        }
    }

    public final void vrdkhpbx(vayheslt.vmkneqpo vmkneqpoVar) {
        iramdesf.cdhnwfbx(this.cmnpsoju, null, null, new SRMusicPlayerService$stickyMusic$1(this, vmkneqpoVar, null), 3);
    }

    public final void vrmdykex(irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            this.cmdkheqj.vmkneqpo(Boolean.TRUE);
            vmkneqpoVar.invoke();
        }
    }

    public final void vryhnwqf() {
        SRMusicPlayerStatusBean sRMusicPlayerStatusBean = this.adhwqgfj;
        sRMusicPlayerStatusBean.setMusicBean(null);
        sRMusicPlayerStatusBean.setPlayStatus(null);
        sRMusicPlayerStatusBean.getMusicProgress().reset();
        IMediaPlayer iMediaPlayerVmkneqpo = this.ikhwpfjl.vmkneqpo();
        if (iMediaPlayerVmkneqpo != null) {
            iMediaPlayerVmkneqpo.stop();
        }
        ihpsofjb();
        this.irdyhqob.vmkneqpo(sRMusicPlayerStatusBean.getMusicProgress());
    }

    @Override // com.showroom.services.vmkneqpo
    public final void vmkneqpo() {
    }
}