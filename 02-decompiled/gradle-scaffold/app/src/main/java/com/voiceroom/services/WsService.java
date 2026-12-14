package com.voiceroom.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.example.common.utils.RxCallBack;
import com.example.common.utils.log.L;
import com.example.module_net.http.RetrofitManager;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.VoiceRoomUserHeartBeatStatus;
import com.voiceroom.bean.msgattachments.parser.VoiceRoomCustomAttachParser;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import okhttp3.cmykqsjt;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.irayejlu;
import okio.ByteString;

public final class WsService extends com.voiceroom.base.vmkneqpo {
    public final Random cdhnwfbx;
    public volatile RealWebSocket cmdkheqj;
    public volatile VoiceRoomUserHeartBeatStatus ihpsofjb;
    public final vmkneqpo ircmdwst;
    public final WsConnectStatus[] rachnptu;
    public volatile WsConnectStatus rmdnweqx;
    public volatile boolean rmykpgbt;
    public final String vrdkhpbx;
    public long vryhnwqf;
    public final String ikhwpfjl = "日志-socket";
    public final long vrmdykex = 5;
    public final okhttp3.neqsfblt irdyhqob = new okhttp3.neqsfblt(new okhttp3.neqsfblt.vmkneqpo());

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
        this.rmdnweqx = wsConnectStatus;
        this.ihpsofjb = VoiceRoomUserHeartBeatStatus.rayksgxt;
        this.vrdkhpbx = "{\"command\":\"PING\",\"payload\":{}}";
        this.cdhnwfbx = new Random();
        this.rachnptu = new WsConnectStatus[]{wsConnectStatus, WsConnectStatus.ikhwpfjl, WsConnectStatus.vrmdykex};
        this.ircmdwst = new vmkneqpo();
    }

    public final void adhwqgfj() {
        String strVmnepjlt;
        String strIvramyku = RetrofitManager.ivramyku();
        if (strIvramyku.length() != 0 && kotlin.collections.rmykpgbt.irdyhqob(this.rachnptu, this.rmdnweqx)) {
            this.rmdnweqx = WsConnectStatus.ivramyku;
            okhttp3.akwqpsfx.vmkneqpo vmkneqpoVar = new okhttp3.akwqpsfx.vmkneqpo();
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
            VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
            if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
                strVmnepjlt = "";
            }
            vmkneqpoVar.vmkneqpo("audioSpaceId", strVmnepjlt);
            vmkneqpoVar.vmkneqpo("parcelId", "206");
            vmkneqpoVar.vmkneqpo("parentParcelId", "9");
            vmkneqpoVar.vmkneqpo("traceId", Build.BRAND + Build.MODEL + System.currentTimeMillis() + new Random().nextLong());
            vmkneqpoVar.vmkneqpo("spaceType", "voice");
            okhttp3.akwqpsfx akwqpsfxVarCmnpsoju = vmkneqpoVar.cmnpsoju();
            L.vrmdykex(this.ikhwpfjl, "connectWebSocket headers = " + akwqpsfxVarCmnpsoju.ameqpsol);
            RealWebSocket realWebSocketVrmdykex = com.example.common.utils.rcmdsgjl.vrmdykex(this.irdyhqob, akwqpsfxVarCmnpsoju, this.ircmdwst);
            this.cmdkheqj = realWebSocketVrmdykex;
            realWebSocketVrmdykex.connect(this.irdyhqob);
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack;
        adhwqgfj();
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = ivrknqgj.rmdnweqx.interval(1L, TimeUnit.SECONDS).observeOn(iamqpgoj.vmkneqpo.cmnpsoju).subscribe(new rmykpgbt(9, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.WsService$startTimer$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                RealWebSocket realWebSocket;
                Long l2 = l;
                WsService wsService = this.rayksgxt;
                if (!wsService.rmykpgbt && kotlin.collections.rmykpgbt.irdyhqob(wsService.rachnptu, wsService.rmdnweqx)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jNextInt = ((long) wsService.cdhnwfbx.nextInt(2001)) + 1000;
                    if (jCurrentTimeMillis - wsService.vryhnwqf < jNextInt) {
                        L.ameqpsol(wsService.ikhwpfjl, "间隔时间不够，跳过重连,间隔" + jNextInt + "ms\"");
                    } else {
                        wsService.vryhnwqf = jCurrentTimeMillis;
                        L.vmkneqpo(wsService.ikhwpfjl, "准备重连，间隔" + jNextInt + "ms");
                        wsService.adhwqgfj();
                    }
                }
                long jLongValue = l2.longValue();
                WsService wsService2 = this.rayksgxt;
                if (jLongValue % wsService2.vrmdykex == 0 && wsService2.rmdnweqx == WsService.WsConnectStatus.adhwqgfj && (realWebSocket = wsService2.cmdkheqj) != null) {
                    realWebSocket.send(wsService2.vrdkhpbx);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "private fun startTimer()…RoomExitDisposable)\n    }");
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, vmkneqpoVar);
        idynwqps idynwqpsVar = this.rayksgxt;
        if (idynwqpsVar == null || (rxCallBack = idynwqpsVar.rmykpgbt) == null) {
            return;
        }
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new imykhjxu(this, 0)), vmkneqpoVar);
    }

    public final void ivramyku() {
        RealWebSocket realWebSocket = this.cmdkheqj;
        if (realWebSocket != null) {
            realWebSocket.close(1000, "客户端关闭，退出语聊房。");
        }
        this.cmdkheqj = null;
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
        this.rmykpgbt = true;
        ivramyku();
    }

    public static final class vmkneqpo extends irayejlu {
        public vmkneqpo() {
        }

        @Override // okhttp3.irayejlu
        public final void onClosed(cmykqsjt ws, int i, String reason) {
            RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(reason, "reason");
            L.vrmdykex(WsService.this.ikhwpfjl, "onClosed webSocket = " + ws + " , code = " + i + " , reason = " + reason);
            if (ws.equals(WsService.this.cmdkheqj)) {
                WsService.this.rmdnweqx = WsConnectStatus.vrmdykex;
                WsService.this.cmdkheqj = null;
                WsService wsService = WsService.this;
                VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus = wsService.ihpsofjb;
                VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus2 = VoiceRoomUserHeartBeatStatus.adhwqgfj;
                if (voiceRoomUserHeartBeatStatus != voiceRoomUserHeartBeatStatus2) {
                    wsService.ihpsofjb = voiceRoomUserHeartBeatStatus2;
                    idynwqps idynwqpsVar = wsService.rayksgxt;
                    if (idynwqpsVar == null || (rxCallBack = idynwqpsVar.rmykpgbt) == null) {
                        return;
                    }
                    rxCallBack.vmkneqpo(wsService.ihpsofjb);
                }
            }
        }

        @Override // okhttp3.irayejlu
        public final void onFailure(cmykqsjt ws, Throwable t, okhttp3.imykhjxu imykhjxuVar) {
            RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(t, "t");
            L.vrmdykex(WsService.this.ikhwpfjl, "onFailure webSocket = " + ws + " , response = " + imykhjxuVar);
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(WsService.this.cmdkheqj, ws)) {
                WsService.this.ivramyku();
                WsService.this.rmdnweqx = WsConnectStatus.ikhwpfjl;
                WsService wsService = WsService.this;
                VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus = wsService.ihpsofjb;
                VoiceRoomUserHeartBeatStatus voiceRoomUserHeartBeatStatus2 = VoiceRoomUserHeartBeatStatus.adhwqgfj;
                if (voiceRoomUserHeartBeatStatus != voiceRoomUserHeartBeatStatus2) {
                    wsService.ihpsofjb = voiceRoomUserHeartBeatStatus2;
                    idynwqps idynwqpsVar = wsService.rayksgxt;
                    if (idynwqpsVar == null || (rxCallBack = idynwqpsVar.rmykpgbt) == null) {
                        return;
                    }
                    rxCallBack.vmkneqpo(wsService.ihpsofjb);
                }
            }
        }

        @Override // okhttp3.irayejlu
        public final void onMessage(cmykqsjt webSocket, String text) {
            idynwqps idynwqpsVar;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(webSocket, "webSocket");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(text, "text");
            WsService wsService = WsService.this;
            L.vrmdykex(wsService.ikhwpfjl, "onMessage text = ".concat(text));
            vhwegflt.vrdkhpbx vrdkhpbxVarVmkneqpo = VoiceRoomCustomAttachParser.vmkneqpo(text);
            if (vrdkhpbxVarVmkneqpo == null || (idynwqpsVar = wsService.rayksgxt) == null) {
                return;
            }
            idynwqpsVar.vmkneqpo(vrdkhpbxVarVmkneqpo);
        }

        @Override // okhttp3.irayejlu
        public final void onOpen(cmykqsjt ws, okhttp3.imykhjxu response) {
            RxCallBack<VoiceRoomUserHeartBeatStatus> rxCallBack;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ws, "ws");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(response, "response");
            L.vrmdykex(WsService.this.ikhwpfjl, "onOpen webSocket = " + ws + " , response = " + response);
            WsService.this.rmdnweqx = WsConnectStatus.adhwqgfj;
            WsService wsService = WsService.this;
            int iOrdinal = wsService.ihpsofjb.ordinal();
            if (iOrdinal == 0) {
                wsService.ihpsofjb = VoiceRoomUserHeartBeatStatus.ivramyku;
            } else if (iOrdinal == 2) {
                wsService.ihpsofjb = VoiceRoomUserHeartBeatStatus.ikhwpfjl;
            }
            idynwqps idynwqpsVar = wsService.rayksgxt;
            if (idynwqpsVar == null || (rxCallBack = idynwqpsVar.rmykpgbt) == null) {
                return;
            }
            rxCallBack.vmkneqpo(wsService.ihpsofjb);
        }

        @Override // okhttp3.irayejlu
        public final void onMessage(cmykqsjt webSocket, ByteString bytes) {
            idynwqps idynwqpsVar;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(webSocket, "webSocket");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bytes, "bytes");
            String strMyweqsfj = bytes.myweqsfj();
            WsService wsService = WsService.this;
            L.vrmdykex(wsService.ikhwpfjl, "onMessage bytes = ".concat(strMyweqsfj));
            vhwegflt.vrdkhpbx vrdkhpbxVarVmkneqpo = VoiceRoomCustomAttachParser.vmkneqpo(strMyweqsfj);
            if (vrdkhpbxVarVmkneqpo == null || (idynwqpsVar = wsService.rayksgxt) == null) {
                return;
            }
            idynwqpsVar.vmkneqpo(vrdkhpbxVarVmkneqpo);
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
    }
}