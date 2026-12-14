package com.showroom.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.example.common.utils.RxCallBack;
import com.example.common.utils.log.L;
import com.example.module_net.http.RetrofitManager;
import com.net.retrofit.http.RetrofitManager2;
import com.showroom.services.dispatcher.base.CustomAttachParser;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import okhttp3.akwqpsfx;
import okhttp3.cmykqsjt;
import okhttp3.imykhjxu;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.irayejlu;
import okhttp3.neqsfblt;
import okio.ByteString;

public final class WsService extends com.showroom.services.vmkneqpo {
    public volatile RealWebSocket adhwqgfj;
    public final String cmdkheqj;
    public final Random ihpsofjb;
    public volatile WsConnectStatus ikhwpfjl;
    public volatile VoiceRoomUserHeartBeatStatus irdyhqob;
    public final RxCallBack<VoiceRoomUserHeartBeatStatus> rmdnweqx;
    public long rmykpgbt;
    public final WsConnectStatus[] vrdkhpbx;
    public volatile boolean vrmdykex;
    public final vmkneqpo vryhnwqf;
    public final String ameqpsol = "日志-socket";
    public final long rayksgxt = 5;
    public final neqsfblt ivramyku = new neqsfblt(new neqsfblt.vmkneqpo());

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VoiceRoomUserHeartBeatStatus {
        public static final VoiceRoomUserHeartBeatStatus adhwqgfj;
        public static final VoiceRoomUserHeartBeatStatus ikhwpfjl;
        public static final VoiceRoomUserHeartBeatStatus ivramyku;
        public static final VoiceRoomUserHeartBeatStatus rayksgxt;
        public static final /* synthetic */ VoiceRoomUserHeartBeatStatus[] vrmdykex;

        static {
            VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus = new VoiceRoomUserHeartBeatStatus("None", 0);
            rayksgxt = voiceRoomUserHeartBeatStatus;
            VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus2 = new VoiceRoomUserHeartBeatStatus("Online", 1);
            ivramyku = voiceRoomUserHeartBeatStatus2;
            VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus3 = new VoiceRoomUserHeartBeatStatus("Offline", 2);
            adhwqgfj = voiceRoomUserHeartBeatStatus3;
            VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus4 = new VoiceRoomUserHeartBeatStatus("ReConnectOnline", 3);
            ikhwpfjl = voiceRoomUserHeartBeatStatus4;
            vrmdykex = new VoiceRoomUserHeartBeatStatus[]{voiceRoomUserHeartBeatStatus, voiceRoomUserHeartBeatStatus2, voiceRoomUserHeartBeatStatus3, voiceRoomUserHeartBeatStatus4};
        }

        public VoiceRoomUserHeartBeatStatus() {
            throw null;
        }

        public static VoiceRoomUserHeartBeatStatus valueOf(String str) {
            return (VoiceRoomUserHeartBeatStatus) Enum.valueOf(VoiceRoomUserHeartBeatStatus.class, str);
        }

        public static VoiceRoomUserHeartBeatStatus[] values() {
            return (VoiceRoomUserHeartBeatStatus[]) vrmdykex.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WsConnectStatus {
        public static final WsConnectStatus adhwqgfj;
        public static final WsConnectStatus ikhwpfjl;
        public static final /* synthetic */ WsConnectStatus[] irdyhqob;
        public static final WsConnectStatus ivramyku;
        public static final WsConnectStatus rayksgxt;
        public static final WsConnectStatus vrmdykex;

        static {
            WsConnectStatus wsConnectStatus = new WsConnectStatus("None", 0);
            rayksgxt = wsConnectStatus;
            WsConnectStatus wsConnectStatus2 = new WsConnectStatus("Connecting", 1);
            ivramyku = wsConnectStatus2;
            WsConnectStatus wsConnectStatus3 = new WsConnectStatus("OnOpen", 2);
            adhwqgfj = wsConnectStatus3;
            WsConnectStatus wsConnectStatus4 = new WsConnectStatus("OnFail", 3);
            ikhwpfjl = wsConnectStatus4;
            WsConnectStatus wsConnectStatus5 = new WsConnectStatus("OnClose", 4);
            vrmdykex = wsConnectStatus5;
            irdyhqob = new WsConnectStatus[]{wsConnectStatus, wsConnectStatus2, wsConnectStatus3, wsConnectStatus4, wsConnectStatus5};
        }

        public WsConnectStatus() {
            throw null;
        }

        public static WsConnectStatus valueOf(String str) {
            return (WsConnectStatus) Enum.valueOf(WsConnectStatus.class, str);
        }

        public static WsConnectStatus[] values() {
            return (WsConnectStatus[]) irdyhqob.clone();
        }
    }

    public WsService() {
        WsConnectStatus wsConnectStatus = WsConnectStatus.rayksgxt;
        this.ikhwpfjl = wsConnectStatus;
        this.irdyhqob = VoiceRoomUserHeartBeatStatus.rayksgxt;
        this.cmdkheqj = "{\"command\":\"PING\",\"payload\":{}}";
        this.rmdnweqx = new RxCallBack<>();
        this.ihpsofjb = new Random();
        this.vrdkhpbx = new WsConnectStatus[]{wsConnectStatus, WsConnectStatus.ikhwpfjl, WsConnectStatus.vrmdykex};
        this.vryhnwqf = new vmkneqpo();
    }

    public final void adhwqgfj() {
        String strIvramyku = RetrofitManager.ivramyku();
        if (strIvramyku.length() != 0 && kotlin.collections.rmykpgbt.irdyhqob(this.vrdkhpbx, this.ikhwpfjl)) {
            this.ikhwpfjl = WsConnectStatus.ivramyku;
            akwqpsfx.vmkneqpo vmkneqpoVar = new akwqpsfx.vmkneqpo();
            String str = String.format("wss://ws.%s/voice-ws/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
            if (context == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            String string = sharedPreferences.getString("voice_room_ws", str);
            if (string != null) {
                str = string;
            }
            vmkneqpoVar.ikhwpfjl(str);
            vmkneqpoVar.vmkneqpo("Authorization", "Bearer ".concat(strIvramyku));
            vmkneqpoVar.vmkneqpo("audioSpaceId", ServiceManager.vmkneqpo.vmkneqpo());
            vmkneqpoVar.vmkneqpo("parcelId", "206");
            vmkneqpoVar.vmkneqpo("parentParcelId", "9");
            vmkneqpoVar.vmkneqpo("traceId", Build.BRAND + Build.MODEL + System.currentTimeMillis() + new Random().nextLong());
            vmkneqpoVar.vmkneqpo("spaceType", "live");
            akwqpsfx akwqpsfxVarCmnpsoju = vmkneqpoVar.cmnpsoju();
            L.vrmdykex(this.ameqpsol, "connectWebSocket headers = " + akwqpsfxVarCmnpsoju.ameqpsol);
            RealWebSocket realWebSocketVrmdykex = com.example.common.utils.rcmdsgjl.vrmdykex(this.ivramyku, akwqpsfxVarCmnpsoju, this.vryhnwqf);
            this.adhwqgfj = realWebSocketVrmdykex;
            realWebSocketVrmdykex.connect(this.ivramyku);
        }
    }

    @Override // com.showroom.services.vmkneqpo
    public final void ameqpsol() {
        L.ameqpsol(this.ameqpsol, "onInitRoom");
        this.vrmdykex = false;
        adhwqgfj();
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = ivrknqgj.rmdnweqx.interval(1L, TimeUnit.SECONDS).observeOn(iamqpgoj.vmkneqpo.cmnpsoju).subscribe(new rcmdsgjl(2, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.showroom.services.WsService$startTimer$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                RealWebSocket realWebSocket;
                Long l2 = l;
                WsService wsService = this.rayksgxt;
                if (!wsService.vrmdykex && kotlin.collections.rmykpgbt.irdyhqob(wsService.vrdkhpbx, wsService.ikhwpfjl)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jNextInt = ((long) wsService.ihpsofjb.nextInt(2001)) + 1000;
                    if (jCurrentTimeMillis - wsService.rmykpgbt < jNextInt) {
                        L.ameqpsol(wsService.ameqpsol, "间隔时间不够，跳过重连,间隔" + jNextInt + "ms\"");
                    } else {
                        wsService.rmykpgbt = jCurrentTimeMillis;
                        L.vmkneqpo(wsService.ameqpsol, "准备重连，间隔" + jNextInt + "ms");
                        wsService.adhwqgfj();
                    }
                }
                long jLongValue = l2.longValue();
                WsService wsService2 = this.rayksgxt;
                if (jLongValue % wsService2.rayksgxt == 0 && wsService2.ikhwpfjl == WsService.WsConnectStatus.adhwqgfj && (realWebSocket = wsService2.adhwqgfj) != null) {
                    realWebSocket.send(wsService2.cmdkheqj);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "private fun startTimer()…RoomExitDisposable)\n    }");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, this.vmkneqpo);
        RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack = this.rmdnweqx;
        if (rxCallBack != null) {
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new cmnpsoju(this, 2)), this.vmkneqpo);
        }
    }

    @Override // com.showroom.services.vmkneqpo
    public final void cmnpsoju() {
        L.ameqpsol(this.ameqpsol, "onExitRoom");
        this.vrmdykex = true;
        ivramyku();
        this.ikhwpfjl = WsConnectStatus.vrmdykex;
        rayksgxt();
    }

    public final void ivramyku() {
        RealWebSocket realWebSocket = this.adhwqgfj;
        if (realWebSocket != null) {
            realWebSocket.close(1000, "客户端关闭，退出语聊房。");
        }
        this.adhwqgfj = null;
    }

    public final void rayksgxt() {
        VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus = this.irdyhqob;
        VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus2 = VoiceRoomUserHeartBeatStatus.adhwqgfj;
        if (voiceRoomUserHeartBeatStatus != voiceRoomUserHeartBeatStatus2) {
            this.irdyhqob = voiceRoomUserHeartBeatStatus2;
            RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack = this.rmdnweqx;
            if (rxCallBack != null) {
                rxCallBack.vmkneqpo(this.irdyhqob);
            }
        }
    }

    @Override // com.showroom.services.vmkneqpo
    public final void vmkneqpo() {
        String str = this.ameqpsol;
        L.ameqpsol(str, "onDestoryRoom");
        cmnpsoju();
        L.ameqpsol(str, "exitRoomApi");
        if (ServiceManager.vmkneqpo.cmnpsoju()) {
            return;
        }
        kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().cmnpsoju(), null, null, null, false, null, 63);
    }

    public static final class vmkneqpo extends irayejlu {
        public vmkneqpo() {
        }

        @Override // okhttp3.irayejlu
        public final void onClosed(cmykqsjt ws, int i, String reason) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(reason, "reason");
            L.vrmdykex(WsService.this.ameqpsol, "onClosed webSocket = " + ws + " , code = " + i + " , reason = " + reason);
            if (ws.equals(WsService.this.adhwqgfj)) {
                L.vrmdykex(WsService.this.ameqpsol, "onClosed ws == webSocket");
                WsService.this.ikhwpfjl = WsConnectStatus.vrmdykex;
                WsService.this.adhwqgfj = null;
                WsService.this.rayksgxt();
            }
        }

        @Override // okhttp3.irayejlu
        public final void onFailure(cmykqsjt ws, Throwable t, imykhjxu imykhjxuVar) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(t, "t");
            L.vrmdykex(WsService.this.ameqpsol, "onFailure webSocket = " + ws + " , response = " + imykhjxuVar);
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(WsService.this.adhwqgfj, ws)) {
                WsService.this.ivramyku();
                WsService.this.ikhwpfjl = WsConnectStatus.ikhwpfjl;
                WsService.this.rayksgxt();
            }
        }

        @Override // okhttp3.irayejlu
        public final void onMessage(cmykqsjt webSocket, String text) {
            vrmheofx.vmkneqpo vmkneqpoVar;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(webSocket, "webSocket");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(text, "text");
            L.vrmdykex(WsService.this.ameqpsol, text);
            com.showroom.services.dispatcher.base.cmnpsoju cmnpsojuVarVmkneqpo = CustomAttachParser.vmkneqpo(text);
            if (cmnpsojuVarVmkneqpo == null || (vmkneqpoVar = ServiceManager.cmnpsoju) == null) {
                return;
            }
            vmkneqpoVar.vmkneqpo(cmnpsojuVarVmkneqpo);
        }

        @Override // okhttp3.irayejlu
        public final void onOpen(cmykqsjt ws, imykhjxu response) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(response, "response");
            L.vrmdykex(WsService.this.ameqpsol, "onOpen webSocket = " + ws + " , response = " + response);
            WsService.this.ikhwpfjl = WsConnectStatus.adhwqgfj;
            WsService wsService = WsService.this;
            int iOrdinal = wsService.irdyhqob.ordinal();
            if (iOrdinal == 0) {
                wsService.irdyhqob = VoiceRoomUserHeartBeatStatus.ivramyku;
            } else if (iOrdinal == 2) {
                wsService.irdyhqob = VoiceRoomUserHeartBeatStatus.ikhwpfjl;
            }
            RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack = wsService.rmdnweqx;
            if (rxCallBack != null) {
                rxCallBack.vmkneqpo(wsService.irdyhqob);
            }
        }

        @Override // okhttp3.irayejlu
        public final void onMessage(cmykqsjt webSocket, ByteString bytes) {
            vrmheofx.vmkneqpo vmkneqpoVar;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(webSocket, "webSocket");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bytes, "bytes");
            String strMyweqsfj = bytes.myweqsfj();
            L.vrmdykex(WsService.this.ameqpsol, strMyweqsfj);
            com.showroom.services.dispatcher.base.cmnpsoju cmnpsojuVarVmkneqpo = CustomAttachParser.vmkneqpo(strMyweqsfj);
            if (cmnpsojuVarVmkneqpo == null || (vmkneqpoVar = ServiceManager.cmnpsoju) == null) {
                return;
            }
            vmkneqpoVar.vmkneqpo(cmnpsojuVarVmkneqpo);
        }
    }
}