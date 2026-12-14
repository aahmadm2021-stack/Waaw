package com.voiceroom.services;

import com.example.common.utils.RxCallBack;
import com.example.common.utils.log.L;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.silachat.database.SilaChatDataBase;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.data.MediaPlayerConfig;
import com.ss.bytertc.engine.data.PlayerState;
import com.voiceroom.bean.MusicMediaPlayerState;
import com.voiceroom.bean.msgattachments.ChangeRoomUserIdentityAttachment;
import com.voiceroom.bean.msgattachments.PlayMusicAttachment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.random.Random;
import kotlinx.coroutines.irayejlu;
import org.greenrobot.eventbus.ThreadMode;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: myUserId
 * Domain Role Signals: voiceroom
 */

public final class MusicPlayerService extends com.voiceroom.base.vmkneqpo {
    public final cmnpsoju cdhnwfbx;
    public final RxCallBack<com.voiceroom.bean.cmdkheqj> ihpsofjb;
    public final com.voiceroom.bean.cmdkheqj rmdnweqx;
    public final vcmdnwpf.cmnpsoju rmykpgbt;
    public final RxCallBack<com.voiceroom.bean.rmdnweqx> vrdkhpbx;
    public final RxCallBack<Boolean> vryhnwqf;
    public final String ikhwpfjl = "MusicPlayerService";
    public final kotlin.rayksgxt vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<amdkgftu.vmkneqpo>() { // from class: com.voiceroom.services.MusicPlayerService$musicDao$2
        @Override // irckwqgf.vmkneqpo
        public final amdkgftu.vmkneqpo invoke() {
            SilaChatDataBase.vmkneqpo vmkneqpoVar = SilaChatDataBase.vryhnwqf;
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            return vmkneqpoVar.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()).vrdkhpbx();
        }
    });
    public final ArrayList irdyhqob = new ArrayList();
    public final RxCallBack<List<vayheslt.vmkneqpo>> cmdkheqj = new RxCallBack<>();

    public static final class cmnpsoju implements vcmdnwpf.vmkneqpo.InterfaceC٠١٣٧vmkneqpo {
        public cmnpsoju() {
        }

        @Override // vcmdnwpf.vmkneqpo.InterfaceC٠١٣٧vmkneqpo
        public final void cmnpsoju(MusicMediaPlayerState musicMediaPlayerState) {
            vayheslt.vmkneqpo vmkneqpoVar;
            MusicPlayerService musicPlayerService = MusicPlayerService.this;
            com.voiceroom.bean.cmdkheqj cmdkheqjVar = musicPlayerService.rmdnweqx;
            vayheslt.vmkneqpo vmkneqpoVar2 = cmdkheqjVar.vmkneqpo;
            Integer num = vmkneqpoVar2 != null ? vmkneqpoVar2.adhwqgfj : null;
            L.vmkneqpo(musicPlayerService.ikhwpfjl, "房间音乐 服务状态回调 musicId=" + num + ", oldState=" + cmdkheqjVar.cmnpsoju + ", state=" + musicMediaPlayerState + ", mode=" + cmdkheqjVar.ivramyku);
            if (musicMediaPlayerState != cmdkheqjVar.cmnpsoju) {
                cmdkheqjVar.cmnpsoju = musicMediaPlayerState;
                musicPlayerService.ihpsofjb.vmkneqpo(cmdkheqjVar);
            }
            int iOrdinal = musicMediaPlayerState.ordinal();
            if (iOrdinal == 0) {
                com.voiceroom.bean.rmdnweqx rmdnweqxVar = cmdkheqjVar.ameqpsol;
                rmdnweqxVar.vmkneqpo = 0L;
                rmdnweqxVar.cmnpsoju = 0L;
                musicPlayerService.vrdkhpbx.vmkneqpo(rmdnweqxVar);
                return;
            }
            if (iOrdinal != 3) {
                return;
            }
            if (kotlin.collections.rmykpgbt.irdyhqob(new MusicPlayMode[]{MusicPlayMode.ikhwpfjl, MusicPlayMode.adhwqgfj}, cmdkheqjVar.ivramyku)) {
                musicPlayerService.rmdnweqx();
            } else {
                if (cmdkheqjVar.ivramyku != MusicPlayMode.vrmdykex || (vmkneqpoVar = cmdkheqjVar.vmkneqpo) == null) {
                    return;
                }
                musicPlayerService.cmdkheqj(vmkneqpoVar);
            }
        }

        @Override // vcmdnwpf.vmkneqpo.InterfaceC٠١٣٧vmkneqpo
        public final void vmkneqpo(long j, long j2) {
            MusicPlayerService musicPlayerService = MusicPlayerService.this;
            com.voiceroom.bean.rmdnweqx rmdnweqxVar = musicPlayerService.rmdnweqx.ameqpsol;
            rmdnweqxVar.vmkneqpo = j2;
            rmdnweqxVar.cmnpsoju = j;
            musicPlayerService.vrdkhpbx.vmkneqpo(rmdnweqxVar);
        }
    }

    public /* synthetic */ class vmkneqpo {
        public static final /* synthetic */ int[] vmkneqpo;

        static {
            int[] iArr = new int[MusicPlayMode.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            vmkneqpo = iArr;
            int[] iArr2 = new int[MusicMediaPlayerState.values().length];
            try {
                iArr2[1] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[2] = 2;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public MusicPlayerService() {
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = new com.voiceroom.bean.cmdkheqj(null, null, null, 7, null);
        com.voiceroom.bean.ihpsofjb ihpsofjbVar = (com.voiceroom.bean.ihpsofjb) mdhnqpfx.ameqpsol.cmnpsoju(com.voiceroom.bean.ihpsofjb.class, "VoiceRoomMusicPlayerStatus");
        if (ihpsofjbVar != null) {
            MusicPlayMode.vmkneqpo vmkneqpoVar = MusicPlayMode.ivramyku;
            int iVmkneqpo = ihpsofjbVar.vmkneqpo();
            vmkneqpoVar.getClass();
            MusicPlayMode musicPlayMode = iVmkneqpo != 0 ? iVmkneqpo != 1 ? iVmkneqpo != 2 ? MusicPlayMode.adhwqgfj : MusicPlayMode.vrmdykex : MusicPlayMode.ikhwpfjl : MusicPlayMode.adhwqgfj;
            cmdkheqjVar.ivramyku = musicPlayMode;
            mdhnqpfx.ameqpsol.ivramyku(new com.voiceroom.bean.ihpsofjb(cmdkheqjVar.rayksgxt, musicPlayMode.rayksgxt), "VoiceRoomMusicPlayerStatus");
            int iCmnpsoju = ihpsofjbVar.cmnpsoju();
            cmdkheqjVar.rayksgxt = iCmnpsoju;
            mdhnqpfx.ameqpsol.ivramyku(new com.voiceroom.bean.ihpsofjb(iCmnpsoju, cmdkheqjVar.ivramyku.rayksgxt), "VoiceRoomMusicPlayerStatus");
        }
        this.rmdnweqx = cmdkheqjVar;
        this.rmykpgbt = new vcmdnwpf.cmnpsoju(cmdkheqjVar);
        this.ihpsofjb = new RxCallBack<>();
        this.vrdkhpbx = new RxCallBack<>();
        this.vryhnwqf = new RxCallBack<>();
        this.cdhnwfbx = new cmnpsoju();
    }

    public static final amdkgftu.vmkneqpo adhwqgfj(MusicPlayerService musicPlayerService) {
        return (amdkgftu.vmkneqpo) musicPlayerService.vrmdykex.getValue();
    }

    public static final void ivramyku(MusicPlayerService musicPlayerService) {
        vayheslt.vmkneqpo vmkneqpoVar = musicPlayerService.rmdnweqx.vmkneqpo;
        if (vmkneqpoVar == null || musicPlayerService.irdyhqob.contains(vmkneqpoVar)) {
            return;
        }
        L.vmkneqpo(musicPlayerService.ikhwpfjl, "房间音乐 当前歌曲已不在列表，触发停止 musicId=" + vmkneqpoVar.adhwqgfj);
        kotlinx.coroutines.scheduling.cmnpsoju cmnpsojuVar = irayejlu.vmkneqpo;
        kotlinx.coroutines.iramdesf.cdhnwfbx(musicPlayerService.adhwqgfj, kotlinx.coroutines.internal.ircmdwst.vmkneqpo, null, new MusicPlayerService$checkDeleteCurrentPlayMusic$1$1(musicPlayerService, null), 2);
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, java.util.Map] */
    public final void cmdkheqj(final vayheslt.vmkneqpo music) {
        Object obj;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(music, "music");
        String str = music.cmnpsoju;
        if (!new File(str).canRead()) {
            kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$playMusic$1(this, null, music), 3);
            return;
        }
        File file = new File(str);
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        boolean zExists = file.exists();
        boolean zIsFile = file.isFile();
        boolean zCanRead = file.canRead();
        long length = file.length();
        ArrayList arrayList = this.irdyhqob;
        int size = arrayList.size();
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        int i = cmdkheqjVar.rayksgxt;
        StringBuilder sbCdhnwfbx = ivdykwfb.cmnpsoju.cdhnwfbx("房间音乐 服务播放请求 roomId=", strVmnepjlt, ", musicId=");
        Integer num = music.adhwqgfj;
        com.voiceroom.ui.dialog.cmnpsoju.cdhnwfbx(sbCdhnwfbx, num, ", path=", str, ", exists=");
        sbCdhnwfbx.append(zExists);
        sbCdhnwfbx.append(", isFile=");
        sbCdhnwfbx.append(zIsFile);
        sbCdhnwfbx.append(", canRead=");
        sbCdhnwfbx.append(zCanRead);
        sbCdhnwfbx.append(", size=");
        sbCdhnwfbx.append(length);
        sbCdhnwfbx.append(", listCount=");
        sbCdhnwfbx.append(size);
        sbCdhnwfbx.append(", volume=");
        sbCdhnwfbx.append(i);
        String string = sbCdhnwfbx.toString();
        String str2 = this.ikhwpfjl;
        L.vmkneqpo(str2, string);
        if (arrayList != null && arrayList.isEmpty()) {
            L.vmkneqpo(str2, "房间音乐 请求歌曲不在当前列表，原流程不会调用SDK musicId=" + num);
            break;
        } else {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    L.vmkneqpo(str2, "房间音乐 请求歌曲不在当前列表，原流程不会调用SDK musicId=" + num);
                    break;
                }
            } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((vayheslt.vmkneqpo) it.next()).adhwqgfj, num));
        }
        cmdkheqjVar.vmkneqpo = music;
        cmdkheqjVar.cmnpsoju = MusicMediaPlayerState.rayksgxt;
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            Object next = it2.next();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((vayheslt.vmkneqpo) next).adhwqgfj, num)) {
                obj = next;
                break;
            }
        }
        if (((vayheslt.vmkneqpo) obj) != null) {
            irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx> rmykpgbtVar = new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.MusicPlayerService$playMusic$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    MusicPlayerService musicPlayerService = this.rayksgxt;
                    String str3 = musicPlayerService.ikhwpfjl;
                    Integer num2 = music.adhwqgfj;
                    com.voiceroom.bean.cmdkheqj cmdkheqjVar2 = musicPlayerService.rmdnweqx;
                    L.vmkneqpo(str3, "房间音乐 播放请求回调 musicId=" + num2 + ", playSuccess=" + zBooleanValue + ", state=" + cmdkheqjVar2.cmnpsoju);
                    if (!zBooleanValue) {
                        cmdkheqjVar2.cmnpsoju = MusicMediaPlayerState.rayksgxt;
                        com.voiceroom.bean.rmdnweqx rmdnweqxVar = cmdkheqjVar2.ameqpsol;
                        rmdnweqxVar.vmkneqpo = 0L;
                        rmdnweqxVar.cmnpsoju = 0L;
                        cmdkheqjVar2.vmkneqpo = null;
                        musicPlayerService.ihpsofjb.vmkneqpo(cmdkheqjVar2);
                        musicPlayerService.vrmdykex();
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            };
            vcmdnwpf.cmnpsoju cmnpsojuVar = this.rmykpgbt;
            cmnpsojuVar.getClass();
            PlayerState playerState = cmnpsojuVar.rayksgxt;
            com.voiceroom.bean.cmdkheqj cmdkheqjVar2 = cmnpsojuVar.vmkneqpo;
            String str3 = "房间音乐 SDK播放请求 musicId=" + num + ", path=" + str + ", startPosition=0, state=" + playerState + ", volume=" + cmdkheqjVar2.rayksgxt;
            String str4 = cmnpsojuVar.ameqpsol;
            L.vmkneqpo(str4, str3);
            cmnpsojuVar.ivramyku = -1L;
            if (cmnpsojuVar.adhwqgfj.get(cmnpsojuVar.rayksgxt) == MusicMediaPlayerState.ivramyku) {
                cmnpsojuVar.ameqpsol();
            }
            MediaPlayerConfig mediaPlayerConfig = new MediaPlayerConfig();
            mediaPlayerConfig.startPos = (int) 0;
            kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
            IMediaPlayer iMediaPlayer = cmnpsojuVar.ikhwpfjl;
            int iOpen = iMediaPlayer.open(str, mediaPlayerConfig);
            L.vmkneqpo(str4, "房间音乐 SDK打开文件返回 musicId=" + num + ", code=" + iOpen);
            if (iOpen != 0) {
                rmykpgbtVar.invoke(Boolean.FALSE);
                return;
            }
            cmnpsojuVar.cmnpsoju(cmdkheqjVar2.rayksgxt);
            L.vmkneqpo(str4, "房间音乐 SDK开始播放返回 musicId=" + num + ", code=" + iMediaPlayer.start() + ", totalDuration=" + iMediaPlayer.getTotalDuration());
            vcmdnwpf.vmkneqpo.InterfaceC٠١٣٧vmkneqpo r1 = cmnpsojuVar.cmnpsoju;
            if (r1 != null) {
                r1.vmkneqpo(iMediaPlayer.getTotalDuration(), 0L);
            }
            L.vmkneqpo(str4, "房间音乐 SDK设置进度回调返回 code=" + iMediaPlayer.setProgressInterval(1000L) + "，准备回调播放请求成功，实际状态以SDK回调为准");
            rmykpgbtVar.invoke(Boolean.TRUE);
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<ChangeRoomUserIdentityAttachment> rxCallBack;
        RxCallBack<Boolean> rxCallBack2;
        RxCallBack<PlayMusicAttachment> rxCallBack3;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        int i = cmdkheqjVar.rayksgxt;
        MusicPlayMode musicPlayMode = cmdkheqjVar.ivramyku;
        StringBuilder sbRmykpgbt = cmpsfbxt.vrmdykex.rmykpgbt(i, "房间音乐 服务初始化 roomId=", strVmnepjlt, ", volume=", ", mode=");
        sbRmykpgbt.append(musicPlayMode);
        L.vmkneqpo(this.ikhwpfjl, sbRmykpgbt.toString());
        cmnpsoju cmnpsojuVar = this.cdhnwfbx;
        vcmdnwpf.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
        cmnpsojuVar2.cmnpsoju = cmnpsojuVar;
        L.vmkneqpo(cmnpsojuVar2.ameqpsol, "房间音乐 SDK初始化 state=" + cmnpsojuVar2.rayksgxt + ", volume=" + cmnpsojuVar2.vmkneqpo.rayksgxt);
        if (!rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        idynwqps idynwqpsVar = this.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        if (idynwqpsVar != null && (rxCallBack3 = idynwqpsVar.vrdkhpbx) != null) {
            final int i2 = 0;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rcmdsgjl
                public final /* synthetic */ MusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt2;
                    ChangeRoomUserIdentityAttachment.vmkneqpo data;
                    switch (i2) {
                        case 0:
                            PlayMusicAttachment playMusicAttachment = (PlayMusicAttachment) obj;
                            MusicPlayerService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            PlayMusicAttachment.vmkneqpo data2 = playMusicAttachment.getData();
                            if (data2 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$0.vmkneqpo;
                                String strVmnepjlt3 = voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null;
                                String strVmkneqpo = data2.vmkneqpo();
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar = this$0.cmnpsoju;
                                String str = rmykpgbtVar != null ? rmykpgbtVar.vmkneqpo : null;
                                boolean zAmeqpsol = data2.ameqpsol();
                                vcmdnwpf.cmnpsoju cmnpsojuVar3 = this$0.rmykpgbt;
                                MusicMediaPlayerState musicMediaPlayerStateVmkneqpo = cmnpsojuVar3.vmkneqpo();
                                StringBuilder sbVrdkhpbx = com.voiceroom.ui.dialog.cmnpsoju.vrdkhpbx("房间音乐 收到播放通知 roomId=", strVmnepjlt3, ", operator=", strVmkneqpo, ", myUserId=");
                                sbVrdkhpbx.append(str);
                                sbVrdkhpbx.append(", isPlay=");
                                sbVrdkhpbx.append(zAmeqpsol);
                                sbVrdkhpbx.append(", state=");
                                sbVrdkhpbx.append(musicMediaPlayerStateVmkneqpo);
                                String string = sbVrdkhpbx.toString();
                                String str2 = this$0.ikhwpfjl;
                                L.vmkneqpo(str2, string);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$0.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    PlayMusicAttachment.vmkneqpo data3 = playMusicAttachment.getData();
                                    voiceRoomInfoBean3.vahqsobl(data3 != null ? data3.cmnpsoju() : null);
                                }
                                if (cmnpsojuVar3.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                    String strVmkneqpo2 = data2.vmkneqpo();
                                    com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$0.cmnpsoju;
                                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo2, rmykpgbtVar2 != null ? rmykpgbtVar2.vmkneqpo : null) && data2.ameqpsol()) {
                                        L.vmkneqpo(str2, "房间音乐 其他用户开始播放，停止当前音乐");
                                        this$0.vrdkhpbx();
                                    }
                                }
                                this$0.vryhnwqf.vmkneqpo(Boolean.valueOf(data2.ameqpsol()));
                                break;
                            }
                            break;
                        case 1:
                            MusicPlayerService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            vcmdnwpf.cmnpsoju cmnpsojuVar4 = this$1.rmykpgbt;
                            String str3 = "房间音乐 收到麦位状态通知 state=" + cmnpsojuVar4.vmkneqpo();
                            String str4 = this$1.ikhwpfjl;
                            L.vmkneqpo(str4, str3);
                            if (cmnpsojuVar4.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                L.vmkneqpo(str4, "房间音乐 麦位状态通知触发暂停");
                                this$1.irdyhqob();
                            }
                            break;
                        default:
                            ChangeRoomUserIdentityAttachment changeRoomUserIdentityAttachment = (ChangeRoomUserIdentityAttachment) obj;
                            MusicPlayerService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            String strVmkneqpo3 = (changeRoomUserIdentityAttachment == null || (data = changeRoomUserIdentityAttachment.getData()) == null) ? null : data.vmkneqpo();
                            if (!kotlin.collections.rmykpgbt.irdyhqob(new String[]{"OWNER", "MANAGER"}, strVmkneqpo3)) {
                                L.vmkneqpo(this$2.ikhwpfjl, acdywgoj.rayksgxt.rmykpgbt("房间音乐 身份变化触发停止 identity=", strVmkneqpo3));
                                this$2.vrdkhpbx();
                                VoiceRoomInfoBean voiceRoomInfoBean4 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean4 != null && (strVmnepjlt2 = voiceRoomInfoBean4.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vrkhpgxt(strVmnepjlt2), null, null, null, true, null, 55), this$2.ivramyku);
                                    break;
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = this.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack2 = idynwqpsVar2.rmdnweqx) != null) {
            final int i3 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rcmdsgjl
                public final /* synthetic */ MusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt2;
                    ChangeRoomUserIdentityAttachment.vmkneqpo data;
                    switch (i3) {
                        case 0:
                            PlayMusicAttachment playMusicAttachment = (PlayMusicAttachment) obj;
                            MusicPlayerService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            PlayMusicAttachment.vmkneqpo data2 = playMusicAttachment.getData();
                            if (data2 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$0.vmkneqpo;
                                String strVmnepjlt3 = voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null;
                                String strVmkneqpo = data2.vmkneqpo();
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar = this$0.cmnpsoju;
                                String str = rmykpgbtVar != null ? rmykpgbtVar.vmkneqpo : null;
                                boolean zAmeqpsol = data2.ameqpsol();
                                vcmdnwpf.cmnpsoju cmnpsojuVar3 = this$0.rmykpgbt;
                                MusicMediaPlayerState musicMediaPlayerStateVmkneqpo = cmnpsojuVar3.vmkneqpo();
                                StringBuilder sbVrdkhpbx = com.voiceroom.ui.dialog.cmnpsoju.vrdkhpbx("房间音乐 收到播放通知 roomId=", strVmnepjlt3, ", operator=", strVmkneqpo, ", myUserId=");
                                sbVrdkhpbx.append(str);
                                sbVrdkhpbx.append(", isPlay=");
                                sbVrdkhpbx.append(zAmeqpsol);
                                sbVrdkhpbx.append(", state=");
                                sbVrdkhpbx.append(musicMediaPlayerStateVmkneqpo);
                                String string = sbVrdkhpbx.toString();
                                String str2 = this$0.ikhwpfjl;
                                L.vmkneqpo(str2, string);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$0.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    PlayMusicAttachment.vmkneqpo data3 = playMusicAttachment.getData();
                                    voiceRoomInfoBean3.vahqsobl(data3 != null ? data3.cmnpsoju() : null);
                                }
                                if (cmnpsojuVar3.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                    String strVmkneqpo2 = data2.vmkneqpo();
                                    com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$0.cmnpsoju;
                                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo2, rmykpgbtVar2 != null ? rmykpgbtVar2.vmkneqpo : null) && data2.ameqpsol()) {
                                        L.vmkneqpo(str2, "房间音乐 其他用户开始播放，停止当前音乐");
                                        this$0.vrdkhpbx();
                                    }
                                }
                                this$0.vryhnwqf.vmkneqpo(Boolean.valueOf(data2.ameqpsol()));
                                break;
                            }
                            break;
                        case 1:
                            MusicPlayerService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            vcmdnwpf.cmnpsoju cmnpsojuVar4 = this$1.rmykpgbt;
                            String str3 = "房间音乐 收到麦位状态通知 state=" + cmnpsojuVar4.vmkneqpo();
                            String str4 = this$1.ikhwpfjl;
                            L.vmkneqpo(str4, str3);
                            if (cmnpsojuVar4.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                L.vmkneqpo(str4, "房间音乐 麦位状态通知触发暂停");
                                this$1.irdyhqob();
                            }
                            break;
                        default:
                            ChangeRoomUserIdentityAttachment changeRoomUserIdentityAttachment = (ChangeRoomUserIdentityAttachment) obj;
                            MusicPlayerService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            String strVmkneqpo3 = (changeRoomUserIdentityAttachment == null || (data = changeRoomUserIdentityAttachment.getData()) == null) ? null : data.vmkneqpo();
                            if (!kotlin.collections.rmykpgbt.irdyhqob(new String[]{"OWNER", "MANAGER"}, strVmkneqpo3)) {
                                L.vmkneqpo(this$2.ikhwpfjl, acdywgoj.rayksgxt.rmykpgbt("房间音乐 身份变化触发停止 identity=", strVmkneqpo3));
                                this$2.vrdkhpbx();
                                VoiceRoomInfoBean voiceRoomInfoBean4 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean4 != null && (strVmnepjlt2 = voiceRoomInfoBean4.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vrkhpgxt(strVmnepjlt2), null, null, null, true, null, 55), this$2.ivramyku);
                                    break;
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = this.rayksgxt;
        if (idynwqpsVar3 != null && (rxCallBack = idynwqpsVar3.ihpsofjb) != null) {
            final int i4 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rcmdsgjl
                public final /* synthetic */ MusicPlayerService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt2;
                    ChangeRoomUserIdentityAttachment.vmkneqpo data;
                    switch (i4) {
                        case 0:
                            PlayMusicAttachment playMusicAttachment = (PlayMusicAttachment) obj;
                            MusicPlayerService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            PlayMusicAttachment.vmkneqpo data2 = playMusicAttachment.getData();
                            if (data2 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$0.vmkneqpo;
                                String strVmnepjlt3 = voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null;
                                String strVmkneqpo = data2.vmkneqpo();
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar = this$0.cmnpsoju;
                                String str = rmykpgbtVar != null ? rmykpgbtVar.vmkneqpo : null;
                                boolean zAmeqpsol = data2.ameqpsol();
                                vcmdnwpf.cmnpsoju cmnpsojuVar3 = this$0.rmykpgbt;
                                MusicMediaPlayerState musicMediaPlayerStateVmkneqpo = cmnpsojuVar3.vmkneqpo();
                                StringBuilder sbVrdkhpbx = com.voiceroom.ui.dialog.cmnpsoju.vrdkhpbx("房间音乐 收到播放通知 roomId=", strVmnepjlt3, ", operator=", strVmkneqpo, ", myUserId=");
                                sbVrdkhpbx.append(str);
                                sbVrdkhpbx.append(", isPlay=");
                                sbVrdkhpbx.append(zAmeqpsol);
                                sbVrdkhpbx.append(", state=");
                                sbVrdkhpbx.append(musicMediaPlayerStateVmkneqpo);
                                String string = sbVrdkhpbx.toString();
                                String str2 = this$0.ikhwpfjl;
                                L.vmkneqpo(str2, string);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$0.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    PlayMusicAttachment.vmkneqpo data3 = playMusicAttachment.getData();
                                    voiceRoomInfoBean3.vahqsobl(data3 != null ? data3.cmnpsoju() : null);
                                }
                                if (cmnpsojuVar3.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                    String strVmkneqpo2 = data2.vmkneqpo();
                                    com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$0.cmnpsoju;
                                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo2, rmykpgbtVar2 != null ? rmykpgbtVar2.vmkneqpo : null) && data2.ameqpsol()) {
                                        L.vmkneqpo(str2, "房间音乐 其他用户开始播放，停止当前音乐");
                                        this$0.vrdkhpbx();
                                    }
                                }
                                this$0.vryhnwqf.vmkneqpo(Boolean.valueOf(data2.ameqpsol()));
                                break;
                            }
                            break;
                        case 1:
                            MusicPlayerService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            vcmdnwpf.cmnpsoju cmnpsojuVar4 = this$1.rmykpgbt;
                            String str3 = "房间音乐 收到麦位状态通知 state=" + cmnpsojuVar4.vmkneqpo();
                            String str4 = this$1.ikhwpfjl;
                            L.vmkneqpo(str4, str3);
                            if (cmnpsojuVar4.vmkneqpo() == MusicMediaPlayerState.ivramyku) {
                                L.vmkneqpo(str4, "房间音乐 麦位状态通知触发暂停");
                                this$1.irdyhqob();
                            }
                            break;
                        default:
                            ChangeRoomUserIdentityAttachment changeRoomUserIdentityAttachment = (ChangeRoomUserIdentityAttachment) obj;
                            MusicPlayerService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            String strVmkneqpo3 = (changeRoomUserIdentityAttachment == null || (data = changeRoomUserIdentityAttachment.getData()) == null) ? null : data.vmkneqpo();
                            if (!kotlin.collections.rmykpgbt.irdyhqob(new String[]{"OWNER", "MANAGER"}, strVmkneqpo3)) {
                                L.vmkneqpo(this$2.ikhwpfjl, acdywgoj.rayksgxt.rmykpgbt("房间音乐 身份变化触发停止 identity=", strVmkneqpo3));
                                this$2.vrdkhpbx();
                                VoiceRoomInfoBean voiceRoomInfoBean4 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean4 != null && (strVmnepjlt2 = voiceRoomInfoBean4.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vrkhpgxt(strVmnepjlt2), null, null, null, true, null, 55), this$2.ivramyku);
                                    break;
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$refreshMusicList$1(this, false, null), 3);
    }

    public final void ihpsofjb(vayheslt.vmkneqpo vmkneqpoVar) {
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$stickyMusic$1(this, null, vmkneqpoVar), 3);
    }

    public final void ikhwpfjl(List<vayheslt.vmkneqpo> list) {
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$deleteMusic$1(this, list, null), 3);
    }

    public final void irdyhqob() {
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        vayheslt.vmkneqpo vmkneqpoVar = cmdkheqjVar.vmkneqpo;
        Integer num = vmkneqpoVar != null ? vmkneqpoVar.adhwqgfj : null;
        L.vmkneqpo(this.ikhwpfjl, "房间音乐 服务暂停 musicId=" + num + ", state=" + cmdkheqjVar.cmnpsoju);
        vcmdnwpf.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        PlayerState playerState = cmnpsojuVar.rayksgxt;
        vayheslt.vmkneqpo vmkneqpoVar2 = cmnpsojuVar.vmkneqpo.vmkneqpo;
        String str = "房间音乐 SDK暂停 state=" + playerState + ", musicId=" + (vmkneqpoVar2 != null ? vmkneqpoVar2.adhwqgfj : null);
        String str2 = cmnpsojuVar.ameqpsol;
        L.vmkneqpo(str2, str);
        L.vmkneqpo(str2, "房间音乐 SDK暂停返回 code=" + cmnpsojuVar.ikhwpfjl.pause());
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.BACKGROUND)
    public final void receiverEvent(ramkhnpb.vmkneqpo event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$refreshMusicList$1(this, false, null), 3);
    }

    public final void rmdnweqx() {
        vayheslt.vmkneqpo vmkneqpoVar;
        ArrayList arrayList = this.irdyhqob;
        int size = arrayList.size();
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        MusicPlayMode musicPlayMode = cmdkheqjVar.ivramyku;
        vayheslt.vmkneqpo vmkneqpoVar2 = cmdkheqjVar.vmkneqpo;
        String str = "房间音乐 下一首 listCount=" + size + ", mode=" + musicPlayMode + ", musicId=" + (vmkneqpoVar2 != null ? vmkneqpoVar2.adhwqgfj : null);
        String str2 = this.ikhwpfjl;
        L.vmkneqpo(str2, str);
        if (arrayList.isEmpty()) {
            return;
        }
        if (vmkneqpo.vmkneqpo[cmdkheqjVar.ivramyku.ordinal()] != 1) {
            int iRkepsjbu = kotlin.collections.neqsfblt.rkepsjbu(arrayList, cmdkheqjVar.vmkneqpo);
            vmkneqpoVar = iRkepsjbu >= arrayList.size() - 1 ? (vayheslt.vmkneqpo) arrayList.get(0) : (vayheslt.vmkneqpo) arrayList.get(iRkepsjbu + 1);
        } else if (arrayList.size() == 1) {
            vmkneqpoVar = (vayheslt.vmkneqpo) arrayList.get(0);
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((vayheslt.vmkneqpo) obj, cmdkheqjVar.vmkneqpo)) {
                    arrayList2.add(obj);
                }
            }
            vmkneqpoVar = (vayheslt.vmkneqpo) kotlin.collections.neqsfblt.imykhjxu(arrayList2, Random.rayksgxt);
        }
        File file = new File(vmkneqpoVar.cmnpsoju);
        if (file.isFile() && file.exists()) {
            cmdkheqj(vmkneqpoVar);
            return;
        }
        L.vmkneqpo(str2, "房间音乐 下一首文件无效，刷新列表 musicId=" + vmkneqpoVar.adhwqgfj + ", path=" + vmkneqpoVar.cmnpsoju);
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$refreshMusicList$1(this, true, null), 3);
    }

    public final void rmykpgbt() {
        vayheslt.vmkneqpo vmkneqpoVar;
        ArrayList arrayList = this.irdyhqob;
        int size = arrayList.size();
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        MusicPlayMode musicPlayMode = cmdkheqjVar.ivramyku;
        vayheslt.vmkneqpo vmkneqpoVar2 = cmdkheqjVar.vmkneqpo;
        String str = "房间音乐 上一首 listCount=" + size + ", mode=" + musicPlayMode + ", musicId=" + (vmkneqpoVar2 != null ? vmkneqpoVar2.adhwqgfj : null);
        String str2 = this.ikhwpfjl;
        L.vmkneqpo(str2, str);
        if (arrayList.isEmpty()) {
            return;
        }
        if (vmkneqpo.vmkneqpo[cmdkheqjVar.ivramyku.ordinal()] != 1) {
            int iRkepsjbu = kotlin.collections.neqsfblt.rkepsjbu(arrayList, cmdkheqjVar.vmkneqpo);
            vmkneqpoVar = iRkepsjbu <= 0 ? (vayheslt.vmkneqpo) kotlin.collections.neqsfblt.imynwpfb(arrayList) : (vayheslt.vmkneqpo) arrayList.get(iRkepsjbu - 1);
        } else if (arrayList.size() == 1) {
            vmkneqpoVar = (vayheslt.vmkneqpo) arrayList.get(0);
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((vayheslt.vmkneqpo) obj, cmdkheqjVar.vmkneqpo)) {
                    arrayList2.add(obj);
                }
            }
            vmkneqpoVar = (vayheslt.vmkneqpo) kotlin.collections.neqsfblt.imykhjxu(arrayList2, Random.rayksgxt);
        }
        File file = new File(vmkneqpoVar.cmnpsoju);
        if (file.isFile() && file.exists()) {
            cmdkheqj(vmkneqpoVar);
            return;
        }
        L.vmkneqpo(str2, "房间音乐 上一首文件无效，刷新列表 musicId=" + vmkneqpoVar.adhwqgfj + ", path=" + vmkneqpoVar.cmnpsoju);
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$refreshMusicList$1(this, true, null), 3);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        vayheslt.vmkneqpo vmkneqpoVar = this.rmdnweqx.vmkneqpo;
        Integer num = vmkneqpoVar != null ? vmkneqpoVar.adhwqgfj : null;
        vcmdnwpf.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        L.vmkneqpo(this.ikhwpfjl, "房间音乐 退出房间 roomId=" + strVmnepjlt + ", musicId=" + num + ", state=" + cmnpsojuVar.vmkneqpo());
        if (rmkpgoxt.cmnpsoju.cmnpsoju().ivramyku(this)) {
            rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
        PlayerState playerState = cmnpsojuVar.rayksgxt;
        vayheslt.vmkneqpo vmkneqpoVar2 = cmnpsojuVar.vmkneqpo.vmkneqpo;
        String str = "房间音乐 SDK销毁 state=" + playerState + ", musicId=" + (vmkneqpoVar2 != null ? vmkneqpoVar2.adhwqgfj : null);
        String str2 = cmnpsojuVar.ameqpsol;
        L.vmkneqpo(str2, str);
        com.blankj.utilcode.util.vrmdykex.vmkneqpo(new Object[]{str2, "onDestroy"});
        IMediaPlayer iMediaPlayer = cmnpsojuVar.ikhwpfjl;
        iMediaPlayer.setEventHandler(null);
        if (cmnpsojuVar.adhwqgfj.get(cmnpsojuVar.rayksgxt) == MusicMediaPlayerState.ivramyku) {
            iMediaPlayer.stop();
        }
    }

    public final void vrdkhpbx() {
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = this.rmdnweqx;
        vayheslt.vmkneqpo vmkneqpoVar = cmdkheqjVar.vmkneqpo;
        Integer num = vmkneqpoVar != null ? vmkneqpoVar.adhwqgfj : null;
        L.vmkneqpo(this.ikhwpfjl, "房间音乐 服务停止 musicId=" + num + ", state=" + cmdkheqjVar.cmnpsoju);
        cmdkheqjVar.vmkneqpo = null;
        cmdkheqjVar.cmnpsoju = null;
        com.voiceroom.bean.rmdnweqx rmdnweqxVar = cmdkheqjVar.ameqpsol;
        rmdnweqxVar.vmkneqpo = 0L;
        rmdnweqxVar.cmnpsoju = 0L;
        this.rmykpgbt.ameqpsol();
    }

    public final void vrmdykex() {
        if (this.irdyhqob.isEmpty()) {
            return;
        }
        kotlinx.coroutines.iramdesf.cdhnwfbx(this.adhwqgfj, null, null, new MusicPlayerService$filterNoExitMusic$1(this, null), 3);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
    }
}