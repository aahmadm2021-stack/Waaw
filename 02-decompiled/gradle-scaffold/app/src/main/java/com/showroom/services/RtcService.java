package com.showroom.services;

import android.view.TextureView;
import androidx.lifecycle.iramdesf;
import com.beauty.manager.BeautyManager;
import com.beauty.manager.BeautyResourceDownloader;
import com.example.common.utils.ApiPoint;
import com.example.common.utils.RtcBluetoothPermissionMonitor;
import com.example.common.utils.RxCallBack;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.log.L;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonRoomLiveRtc;
import com.net.retrofit.http.RetrofitManager2;
import com.showroom.bean.SRRtcPullVideoBean;
import com.showroom.bean.SRRtcPushVideoBean;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCVideo;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.SubscribeState;
import com.ss.bytertc.engine.data.SubscribeStateChangeReason;
import com.ss.bytertc.engine.type.ChannelProfile;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import rcmqpgjt.akwqpsfx;
import rcmqpgjt.rmysgjbx;

public final class RtcService extends com.showroom.services.vmkneqpo {
    public boolean cmdkheqj;
    public final ameqpsol ircmdwst;
    public RtcService$addBackgroundObserver$1 rachnptu;
    public boolean rmdnweqx;
    public irkhnesg.cmnpsoju rmykpgbt;
    public boolean vrmdykex;
    public final String ameqpsol = "Rtc服务";
    public final LinkedHashMap rayksgxt = new LinkedHashMap();
    public final LinkedHashMap ivramyku = new LinkedHashMap();
    public boolean adhwqgfj = true;
    public boolean ikhwpfjl = true;
    public boolean irdyhqob = true;
    public final ConcurrentHashMap<cmnpsoju, Boolean> ihpsofjb = new ConcurrentHashMap<>();
    public final RxCallBack<HashMap<String, Float>> vrdkhpbx = new RxCallBack<>();
    public final RxCallBack<SRRtcPullVideoBean> vryhnwqf = new RxCallBack<>();
    public final RxCallBack<SRRtcPushVideoBean> cdhnwfbx = new RxCallBack<>();

    public static final class ameqpsol implements irkhnesg.vmkneqpo.InterfaceC٠١٠٦vmkneqpo {
        public ameqpsol() {
        }

        @Override // irkhnesg.vmkneqpo.InterfaceC٠١٠٦vmkneqpo
        public final void ameqpsol(String str, String str2, SubscribeState subscribeState, SubscribeStateChangeReason subscribeStateChangeReason) {
            boolean z = false;
            if (subscribeState != null && subscribeState.value() == SubscribeState.SUBSCRIBED.value()) {
                z = true;
            }
            RtcService rtcService = RtcService.this;
            cmnpsoju cmnpsojuVar = (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? null : new cmnpsoju(str, str2);
            if (cmnpsojuVar != null) {
                rtcService.ihpsofjb.put(cmnpsojuVar, Boolean.valueOf(z));
            }
            rtcService.vryhnwqf.vmkneqpo(new SRRtcPullVideoBean(str, str2, subscribeState, subscribeStateChangeReason));
        }

        @Override // irkhnesg.vmkneqpo.InterfaceC٠١٠٦vmkneqpo
        public final void cmnpsoju(String str, String str2, PublishState publishState, PublishStateChangeReason publishStateChangeReason) {
            boolean z = false;
            if (publishState != null && publishState.value() == PublishState.PUBLISHED.value()) {
                z = true;
            }
            RtcService rtcService = RtcService.this;
            cmnpsoju cmnpsojuVar = (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? null : new cmnpsoju(str, str2);
            if (cmnpsojuVar != null) {
                rtcService.ihpsofjb.put(cmnpsojuVar, Boolean.valueOf(z));
            }
            rtcService.cdhnwfbx.vmkneqpo(new SRRtcPushVideoBean(str, str2, publishState, publishStateChangeReason));
        }

        @Override // irkhnesg.vmkneqpo.InterfaceC٠١٠٦vmkneqpo
        public final void rayksgxt() {
            final RtcService rtcService = RtcService.this;
            L.ameqpsol(rtcService.ameqpsol, "refreshRtcToken开始请求");
            ApiPoint.vmkneqpo("直播", "refreshRtcToken开始请求");
            rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vacysoft("LIVE_ROOM", StringExtKt.cmdkheqj(ServiceManager.vmkneqpo.vmkneqpo()), "liveRoomId"), new irckwqgf.rmykpgbt<akwqpsfx<rmysgjbx>, kotlin.cdhnwfbx>() { // from class: com.showroom.services.RtcService$refreshRtcToken$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(akwqpsfx<rmysgjbx> akwqpsfxVar) {
                    rmysgjbx rmysgjbxVar;
                    List listVmkneqpo;
                    akwqpsfx<rmysgjbx> akwqpsfxVar2 = akwqpsfxVar;
                    ApiPoint.vmkneqpo("直播", "refreshRtcToken请求成功");
                    if (akwqpsfxVar2 != null && (rmysgjbxVar = (rmysgjbx) akwqpsfxVar2.cmnpsoju()) != null && (listVmkneqpo = rmysgjbxVar.vmkneqpo()) != null) {
                        String strAmeqpsol = StringExtKt.ameqpsol(listVmkneqpo);
                        irkhnesg.cmnpsoju cmnpsojuVar = rtcService.rmykpgbt;
                        if (cmnpsojuVar != null) {
                            L.ameqpsol(cmnpsojuVar.ameqpsol, "onRtcRefreshToken回调给sdk");
                            ApiPoint.vmkneqpo("直播", "onRtcRefreshToken回调给sdk");
                            RTCRoom rTCRoom = cmnpsojuVar.ivramyku;
                            if (rTCRoom != null) {
                                rTCRoom.updateToken(strAmeqpsol);
                            }
                        }
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.showroom.services.RtcService$refreshRtcToken$2
                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                    ((Number) num).intValue();
                    String msg = str;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
                    kotlin.rayksgxt rayksgxtVar = ApiPoint.vmkneqpo;
                    ApiPoint.vmkneqpo("直播", "refreshRtcToken请求失败:".concat(msg));
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, null, true, null, 52), rtcService.vmkneqpo);
        }

        @Override // irkhnesg.vmkneqpo.InterfaceC٠١٠٦vmkneqpo
        public final void vmkneqpo(HashMap<String, Float> map) {
            RtcService rtcService = RtcService.this;
            rtcService.vrdkhpbx.vmkneqpo(map);
            L.ameqpsol(rtcService.ameqpsol, "soundLevelUpdateListener 音浪:" + map);
        }
    }

    public static final class cmnpsoju {
        public final String cmnpsoju;
        public final String vmkneqpo;

        public cmnpsoju(String roomId, String uid) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(roomId, "roomId");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(uid, "uid");
            this.vmkneqpo = roomId;
            this.cmnpsoju = uid;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof cmnpsoju)) {
                return false;
            }
            cmnpsoju cmnpsojuVar = (cmnpsoju) obj;
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, cmnpsojuVar.vmkneqpo) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.cmnpsoju, cmnpsojuVar.cmnpsoju);
        }

        public final int hashCode() {
            return this.cmnpsoju.hashCode() + (this.vmkneqpo.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoStreamKey(roomId=");
            sb.append(this.vmkneqpo);
            sb.append(", uid=");
            return acdywgoj.rayksgxt.ircmdwst(sb, this.cmnpsoju, ")");
        }
    }

    public static final class vmkneqpo {
        public final String cmnpsoju;
        public final String vmkneqpo;

        public vmkneqpo(String roomId, String uid) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(roomId, "roomId");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(uid, "uid");
            this.vmkneqpo = roomId;
            this.cmnpsoju = uid;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof vmkneqpo)) {
                return false;
            }
            vmkneqpo vmkneqpoVar = (vmkneqpo) obj;
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, vmkneqpoVar.vmkneqpo) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.cmnpsoju, vmkneqpoVar.cmnpsoju);
        }

        public final int hashCode() {
            return this.cmnpsoju.hashCode() + (this.vmkneqpo.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoteStreamInfo(roomId=");
            sb.append(this.vmkneqpo);
            sb.append(", uid=");
            return acdywgoj.rayksgxt.ircmdwst(sb, this.cmnpsoju, ")");
        }
    }

    public RtcService() {
        ameqpsol ameqpsolVar = new ameqpsol();
        this.ircmdwst = ameqpsolVar;
        irkhnesg.cmnpsoju cmnpsojuVar = new irkhnesg.cmnpsoju();
        cmnpsojuVar.cmnpsoju = ameqpsolVar;
        L.ameqpsol(cmnpsojuVar.ameqpsol, "init");
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        RTCVideo rTCVideoCreateRTCVideo = RTCVideo.createRTCVideo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), "682e8d0578ab6f01899f896f", null, null, null);
        cmnpsojuVar.rayksgxt = rTCVideoCreateRTCVideo;
        if (rTCVideoCreateRTCVideo != null) {
            rTCVideoCreateRTCVideo.setRtcVideoEventHandler(new irkhnesg.ivramyku(cmnpsojuVar.cmnpsoju));
        }
        cmnpsojuVar.adhwqgfj = new BeautyManager();
        if (BeautyResourceDownloader.cmnpsoju()) {
            cmnpsojuVar.ameqpsol(null);
        }
        this.rmykpgbt = cmnpsojuVar;
        androidx.lifecycle.rachnptu rachnptuVar = new androidx.lifecycle.adhwqgfj() { // from class: com.showroom.services.RtcService$addBackgroundObserver$1
            public final void onStart(androidx.lifecycle.ircmdwst ircmdwstVar) {
                irkhnesg.cmnpsoju cmnpsojuVar2;
                RtcService rtcService = this.rayksgxt;
                if (!rtcService.rmdnweqx || (cmnpsojuVar2 = rtcService.rmykpgbt) == null) {
                    return;
                }
                L.ameqpsol(cmnpsojuVar2.ameqpsol, "resumeVideoCapture - 恢复视频采集");
                RTCVideo rTCVideo = cmnpsojuVar2.rayksgxt;
                if (rTCVideo != null) {
                    rTCVideo.startVideoCapture();
                }
            }

            public final void onStop(androidx.lifecycle.ircmdwst ircmdwstVar) {
                irkhnesg.cmnpsoju cmnpsojuVar2;
                RtcService rtcService = this.rayksgxt;
                if (!rtcService.rmdnweqx || (cmnpsojuVar2 = rtcService.rmykpgbt) == null) {
                    return;
                }
                L.ameqpsol(cmnpsojuVar2.ameqpsol, "pauseVideoCapture - 暂停视频采集");
                RTCVideo rTCVideo = cmnpsojuVar2.rayksgxt;
                if (rTCVideo != null) {
                    rTCVideo.stopVideoCapture();
                }
            }
        };
        this.rachnptu = rachnptuVar;
        iramdesf.rmykpgbt.getClass();
        iramdesf.ihpsofjb.irdyhqob.vmkneqpo(rachnptuVar);
    }

    public final void adhwqgfj() {
        if (this.cmdkheqj) {
            L.ameqpsol(this.ameqpsol, "已经开启美颜,跳过");
            return;
        }
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.ameqpsol(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.services.RtcService$openBeauty$1
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    RtcService rtcService = this.rayksgxt;
                    L.ameqpsol(rtcService.ameqpsol, "已经开启成功");
                    rtcService.cmdkheqj = true;
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
    }

    @Override // com.showroom.services.vmkneqpo
    public final void ameqpsol() {
        RTCRoom rTCRoomCreateRTCRoom;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj;
        List listRayksgxt;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj2;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj3;
        String strVmkneqpo;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj4;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj5;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj6;
        vacdkhel.vmkneqpo vmkneqpoVar = ServiceManager.vmkneqpo;
        SRCommonRoomInfoBean sRCommonRoomInfoBean = vmkneqpoVar.cmnpsoju;
        this.ihpsofjb.clear();
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if ((cmnpsojuVar != null ? cmnpsojuVar.cmnpsoju : null) == null && cmnpsojuVar != null) {
            cmnpsojuVar.cmnpsoju = this.ircmdwst;
        }
        if (cmnpsojuVar != null) {
            String strRmdnweqx = com.voiceroom.ui.dialog.cmnpsoju.rmdnweqx("onRtcJoinRoom    rtcRoomId:", (sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj6 = sRCommonRoomInfoBean.adhwqgfj()) == null) ? null : sRCommonRoomLiveRtcAdhwqgfj6.vmkneqpo(), "   rtcUserId:", (sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj5 = sRCommonRoomInfoBean.adhwqgfj()) == null) ? null : sRCommonRoomLiveRtcAdhwqgfj5.ivramyku());
            String str = cmnpsojuVar.ameqpsol;
            L.ameqpsol(str, strRmdnweqx);
            RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
            if (rTCVideo != null) {
                if (sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj4 = sRCommonRoomInfoBean.adhwqgfj()) == null || (strVmkneqpo = sRCommonRoomLiveRtcAdhwqgfj4.vmkneqpo()) == null) {
                    strVmkneqpo = "-1";
                }
                rTCRoomCreateRTCRoom = rTCVideo.createRTCRoom(strVmkneqpo);
            } else {
                rTCRoomCreateRTCRoom = null;
            }
            cmnpsojuVar.ivramyku = rTCRoomCreateRTCRoom;
            if (rTCRoomCreateRTCRoom != null) {
                rTCRoomCreateRTCRoom.setRTCRoomEventHandler(new irkhnesg.ameqpsol(cmnpsojuVar.cmnpsoju));
            }
            boolean zCmnpsoju = vmkneqpoVar.cmnpsoju();
            RTCRoom rTCRoom = cmnpsojuVar.ivramyku;
            if (rTCRoom != null) {
                rTCRoom.setUserVisibility(zCmnpsoju);
            }
            RTCVideo rTCVideo2 = cmnpsojuVar.rayksgxt;
            if (rTCVideo2 != null) {
                rTCVideo2.setDefaultAudioRoute(AudioRoute.AUDIO_ROUTE_SPEAKERPHONE);
            }
            RTCVideo rTCVideo3 = cmnpsojuVar.rayksgxt;
            if (rTCVideo3 != null) {
                rTCVideo3.enableAudioPropertiesReport(new AudioPropertiesConfig(500));
            }
            String strAmeqpsol = (!zCmnpsoju ? !(sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj = sRCommonRoomInfoBean.adhwqgfj()) == null || (listRayksgxt = sRCommonRoomLiveRtcAdhwqgfj.rayksgxt()) == null) : !(sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj3 = sRCommonRoomInfoBean.adhwqgfj()) == null || (listRayksgxt = sRCommonRoomLiveRtcAdhwqgfj3.cmnpsoju()) == null)) ? null : StringExtKt.ameqpsol(listRayksgxt);
            UserInfo userInfo = new UserInfo((sRCommonRoomInfoBean == null || (sRCommonRoomLiveRtcAdhwqgfj2 = sRCommonRoomInfoBean.adhwqgfj()) == null) ? null : sRCommonRoomLiveRtcAdhwqgfj2.ivramyku(), null);
            RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(ChannelProfile.CHANNEL_PROFILE_INTERACTIVE_PODCAST, zCmnpsoju, zCmnpsoju, true, true);
            RTCRoom rTCRoom2 = cmnpsojuVar.ivramyku;
            if (rTCRoom2 != null) {
                rTCRoom2.joinRoom(strAmeqpsol, userInfo, rTCRoomConfig);
            }
            L.vmkneqpo(str, "onRtcJoinRoom    rtcToken:" + strAmeqpsol);
        }
    }

    public final void cmdkheqj(String str, boolean z) {
        RTCRoom rTCRoom;
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar == null || (rTCRoom = cmnpsojuVar.ivramyku) == null) {
            return;
        }
        rTCRoom.subscribeStreamAudio(str, z);
    }

    @Override // com.showroom.services.vmkneqpo
    public final void cmnpsoju() {
        this.ihpsofjb.clear();
        vacdkhel.vmkneqpo vmkneqpoVar = ServiceManager.vmkneqpo;
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar != null) {
            L.ameqpsol(cmnpsojuVar.ameqpsol, "onRtcExitRoom");
            RTCRoom rTCRoom = cmnpsojuVar.ivramyku;
            if (rTCRoom != null) {
                rTCRoom.leaveRoom();
                RTCRoom rTCRoom2 = cmnpsojuVar.ivramyku;
                if (rTCRoom2 != null) {
                    rTCRoom2.destroy();
                }
                cmnpsojuVar.ivramyku = null;
            }
            cmnpsojuVar.cmnpsoju = null;
            L.vmkneqpo("连麦回调排查", " onRtcExitRoom() 退出房间销毁 mRtcImplCallback 无法产生rtc回调 ");
        }
        Boolean bool = Boolean.TRUE;
        irkhnesg.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
        if (cmnpsojuVar2 != null) {
            L.ameqpsol(cmnpsojuVar2.ameqpsol, "cleanRtcLocalRenderView");
            if (bool.equals(bool)) {
                RTCVideo rTCVideo = cmnpsojuVar2.rayksgxt;
                if (rTCVideo != null) {
                    rTCVideo.stopVideoCapture();
                }
                RTCVideo rTCVideo2 = cmnpsojuVar2.rayksgxt;
                if (rTCVideo2 != null) {
                    rTCVideo2.stopAudioCapture();
                }
                RtcBluetoothPermissionMonitor.vmkneqpo(cmnpsojuVar2);
            }
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = null;
            RTCVideo rTCVideo3 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo3 != null) {
                rTCVideo3.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas);
            }
        }
        this.rmdnweqx = false;
        ivramyku(null);
        irkhnesg.cmnpsoju cmnpsojuVar3 = this.rmykpgbt;
        if (cmnpsojuVar3 != null) {
            L.ameqpsol(cmnpsojuVar3.ameqpsol, "cleanLinkMicRtcLocalRenderView");
            RTCRoom rTCRoom3 = cmnpsojuVar3.ivramyku;
            if (rTCRoom3 != null) {
                rTCRoom3.publishStreamVideo(false);
            }
            RTCRoom rTCRoom4 = cmnpsojuVar3.ivramyku;
            if (rTCRoom4 != null) {
                rTCRoom4.publishStreamAudio(false);
            }
            RTCVideo rTCVideo4 = cmnpsojuVar3.rayksgxt;
            if (rTCVideo4 != null) {
                rTCVideo4.stopVideoCapture();
            }
            RTCVideo rTCVideo5 = cmnpsojuVar3.rayksgxt;
            if (rTCVideo5 != null) {
                rTCVideo5.stopAudioCapture();
            }
            RtcBluetoothPermissionMonitor.vmkneqpo(cmnpsojuVar3);
            RTCRoom rTCRoom5 = cmnpsojuVar3.ivramyku;
            if (rTCRoom5 != null) {
                rTCRoom5.setUserVisibility(false);
            }
            VideoCanvas videoCanvas2 = new VideoCanvas();
            videoCanvas2.renderView = null;
            RTCVideo rTCVideo6 = cmnpsojuVar3.rayksgxt;
            if (rTCVideo6 != null) {
                rTCVideo6.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas2);
            }
        }
        this.rmdnweqx = false;
        rayksgxt(null);
        this.rmdnweqx = false;
    }

    public final void ikhwpfjl(TextureView textureView, String str, String str2) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(textureView, "textureView");
        this.ivramyku.put(str2, new vmkneqpo(str, str2));
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar != null) {
            L.ameqpsol(cmnpsojuVar.ameqpsol, com.voiceroom.ui.dialog.cmnpsoju.rmdnweqx("setRtcRemoteRenderView  roomId:", str, "    uid:", str2));
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = textureView;
            videoCanvas.renderMode = 1;
            RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
            if (rTCVideo != null) {
                rTCVideo.setRemoteVideoCanvas(new RemoteStreamKey(str, str2, StreamIndex.STREAM_INDEX_MAIN), videoCanvas);
            }
        }
    }

    public final void irdyhqob(Boolean bool) {
        if (bool == null) {
            boolean z = !this.vrmdykex;
            this.vrmdykex = z;
            irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
            if (cmnpsojuVar != null) {
                cmnpsojuVar.rayksgxt(z);
                return;
            }
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.vrmdykex = zBooleanValue;
        irkhnesg.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
        if (cmnpsojuVar2 != null) {
            cmnpsojuVar2.rayksgxt(zBooleanValue);
        }
    }

    public final void ivramyku(String str) {
        irkhnesg.cmnpsoju cmnpsojuVar;
        LinkedHashMap linkedHashMap = this.rayksgxt;
        if (str != null) {
            vmkneqpo vmkneqpoVar = (vmkneqpo) linkedHashMap.remove(str);
            if (vmkneqpoVar == null || (cmnpsojuVar = this.rmykpgbt) == null) {
                return;
            }
            cmnpsojuVar.cmnpsoju(vmkneqpoVar.vmkneqpo, vmkneqpoVar.cmnpsoju);
            return;
        }
        for (vmkneqpo vmkneqpoVar2 : linkedHashMap.values()) {
            irkhnesg.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
            if (cmnpsojuVar2 != null) {
                cmnpsojuVar2.cmnpsoju(vmkneqpoVar2.vmkneqpo, vmkneqpoVar2.cmnpsoju);
            }
        }
        linkedHashMap.clear();
    }

    public final void rayksgxt(String str) {
        irkhnesg.cmnpsoju cmnpsojuVar;
        LinkedHashMap linkedHashMap = this.ivramyku;
        if (str != null) {
            vmkneqpo vmkneqpoVar = (vmkneqpo) linkedHashMap.remove(str);
            if (vmkneqpoVar == null || (cmnpsojuVar = this.rmykpgbt) == null) {
                return;
            }
            cmnpsojuVar.vmkneqpo(vmkneqpoVar.vmkneqpo, vmkneqpoVar.cmnpsoju);
            return;
        }
        for (vmkneqpo vmkneqpoVar2 : linkedHashMap.values()) {
            irkhnesg.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
            if (cmnpsojuVar2 != null) {
                cmnpsojuVar2.vmkneqpo(vmkneqpoVar2.vmkneqpo, vmkneqpoVar2.cmnpsoju);
            }
        }
        linkedHashMap.clear();
    }

    @Override // com.showroom.services.vmkneqpo
    public final void vmkneqpo() {
        this.ihpsofjb.clear();
        RtcService$addBackgroundObserver$1 rtcService$addBackgroundObserver$1 = this.rachnptu;
        if (rtcService$addBackgroundObserver$1 != null) {
            iramdesf.rmykpgbt.getClass();
            iramdesf.ihpsofjb.irdyhqob.ameqpsol(rtcService$addBackgroundObserver$1);
        }
        this.rachnptu = null;
        irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar != null) {
            L.ameqpsol(cmnpsojuVar.ameqpsol, "onDestoryRoom");
            RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
            if (rTCVideo != null) {
                rTCVideo.stopAudioCapture();
            }
            RtcBluetoothPermissionMonitor.vmkneqpo(cmnpsojuVar);
            BeautyManager beautyManager = cmnpsojuVar.adhwqgfj;
            if (beautyManager != null) {
                com.beauty.manager.ivramyku ivramykuVar = beautyManager.ameqpsol;
                synchronized (ivramykuVar) {
                }
                ivramykuVar.vmkneqpo.clear();
                L.vmkneqpo("SendBeautyManager", "释放资源");
                beautyManager.vmkneqpo = null;
                beautyManager.rayksgxt.clear();
                beautyManager.cmnpsoju = null;
                L.vmkneqpo("BeautyManager", "释放美颜资源");
            }
            cmnpsojuVar.adhwqgfj = null;
            cmnpsojuVar.rayksgxt = null;
            if (!cmnpsojuVar.vmkneqpo.ivramyku) {
                cmnpsojuVar.vmkneqpo.dispose();
            }
            cmnpsojuVar.cmnpsoju = null;
            L.vmkneqpo("连麦回调排查", " destroy() 销毁资源 mRtcImplCallback 无法产生rtc回调 ");
        }
        this.rmykpgbt = null;
    }

    public final void vrmdykex(Boolean bool) {
        if (bool == null) {
            boolean z = !this.ikhwpfjl;
            this.ikhwpfjl = z;
            irkhnesg.cmnpsoju cmnpsojuVar = this.rmykpgbt;
            if (cmnpsojuVar != null) {
                cmnpsojuVar.ivramyku(z);
                return;
            }
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        this.ikhwpfjl = zBooleanValue;
        irkhnesg.cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
        if (cmnpsojuVar2 != null) {
            cmnpsojuVar2.ivramyku(zBooleanValue);
        }
    }
}