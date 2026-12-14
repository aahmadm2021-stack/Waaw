package com.voiceroom.services;

import com.bufallobill.pikatburungributmerdu.R;

import com.example.common.utils.RxCallBack;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.log.L;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCVideo;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.ChannelProfile;
import com.voiceroom.bean.msgattachments.AgreeApplyUpMicAttachment;
import com.voiceroom.bean.msgattachments.MicInfoAttachment;
import com.voiceroom.bean.msgattachments.ReconnectVoiceRoomAttachment;
import com.voiceroom.utils.volcano.VolcanoEngineRoomUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptySet;
import kotlin.collections.ivmyhnfx;
import rcmqpgjt.iamdwpsu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Host vs Audience
 * Detected Roles: Host / Room Owner vs Audience
 * Domain Role Signals: downMic, upMic, voiceroom
 */

public final class RTCService extends com.voiceroom.base.vmkneqpo {
    public final PublishSubject<kotlin.cdhnwfbx> cmdkheqj;
    public final String ikhwpfjl = "RTCService";
    public final RxCallBack<HashMap<String, Float>> irdyhqob = new RxCallBack<>();
    public final vmkneqpo rmdnweqx;
    public com.voiceroom.services.rtcimpl.vmkneqpo vrmdykex;

    public static final class vmkneqpo implements com.voiceroom.services.rtcimpl.vmkneqpo.InterfaceC٠٠٤٦vmkneqpo {
        public vmkneqpo() {
        }

        @Override // com.voiceroom.services.rtcimpl.vmkneqpo.InterfaceC٠٠٤٦vmkneqpo
        public final void cmnpsoju() {
            RTCService.this.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
        }

        @Override // com.voiceroom.services.rtcimpl.vmkneqpo.InterfaceC٠٠٤٦vmkneqpo
        public final void vmkneqpo(HashMap<String, Float> map) {
            RTCService.this.irdyhqob.vmkneqpo(map);
        }
    }

    public RTCService() {
        PublishSubject<kotlin.cdhnwfbx> publishSubject = new PublishSubject<>();
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = publishSubject.sample(500L, TimeUnit.MILLISECONDS).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).subscribe(new rmykpgbt(7, new irckwqgf.rmykpgbt<kotlin.cdhnwfbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.RTCService$micSeatStreamChange$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(kotlin.cdhnwfbx cdhnwfbxVar) {
                HashSet<String> hashSet;
                HashSet<String> hashSet2;
                RTCService rTCService = this.rayksgxt;
                com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = rTCService.vrmdykex;
                if (vmkneqpoVar != null && (hashSet = vmkneqpoVar.cmnpsoju) != null && (hashSet2 = vmkneqpoVar.ameqpsol) != null) {
                    Collection collectionVmkneqpo = vmkneqpoVar.vmkneqpo();
                    if (collectionVmkneqpo == null) {
                        collectionVmkneqpo = EmptySet.rayksgxt;
                    }
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(collectionVmkneqpo, "<this>");
                    Set setMdeqsofl = kotlin.collections.neqsfblt.mdeqsofl(collectionVmkneqpo);
                    setMdeqsofl.retainAll(hashSet);
                    Set<String> setIvramyku = ivmyhnfx.ivramyku(setMdeqsofl, hashSet2);
                    Set<String> setIvramyku2 = ivmyhnfx.ivramyku(hashSet2, setMdeqsofl);
                    for (String str : setIvramyku) {
                        hashSet2.add(str);
                        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar2 = rTCService.vrmdykex;
                        if (vmkneqpoVar2 != null) {
                            vmkneqpoVar2.adhwqgfj(str);
                        }
                    }
                    for (String str2 : setIvramyku2) {
                        hashSet2.remove(str2);
                        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar3 = rTCService.vrmdykex;
                        if (vmkneqpoVar3 != null) {
                            vmkneqpoVar3.vrmdykex(str2);
                        }
                    }
                    com.blankj.utilcode.util.vrmdykex.vmkneqpo(new Object[]{rTCService.ikhwpfjl, "micStreamChange", "needStartPlayStream = " + setIvramyku, "needStopPlayStream = " + setIvramyku2});
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new rmykpgbt(8, new irckwqgf.rmykpgbt<Throwable, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.RTCService$micSeatStreamChange$1$2
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Throwable th) {
                th.printStackTrace();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "it.sample(500, TimeUnit.…ackTrace()\n            })");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, this.ivramyku);
        this.cmdkheqj = publishSubject;
        this.rmdnweqx = new vmkneqpo();
    }

    public final void adhwqgfj() {
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().acmyhwqu(voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null), new irckwqgf.rmykpgbt<rcmqpgjt.akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.RTCService$downMic$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.akwqpsfx<Object> akwqpsfxVar) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_successful_operation);
                this.rayksgxt.vrmdykex();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), this.ivramyku);
    }

    public final void cmdkheqj(int i) {
        String strVmnepjlt;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
            return;
        }
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().imynwpfb(String.valueOf(i), strVmnepjlt), new irckwqgf.rmykpgbt<rcmqpgjt.akwqpsfx<iamdwpsu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.RTCService$upMic$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.akwqpsfx<iamdwpsu> akwqpsfxVar) {
                iamdwpsu iamdwpsuVar;
                List listVmkneqpo;
                rcmqpgjt.akwqpsfx<iamdwpsu> akwqpsfxVar2 = akwqpsfxVar;
                if (akwqpsfxVar2 != null && (iamdwpsuVar = (iamdwpsu) akwqpsfxVar2.cmnpsoju()) != null && (listVmkneqpo = iamdwpsuVar.vmkneqpo()) != null) {
                    String strAmeqpsol = StringExtKt.ameqpsol(listVmkneqpo);
                    RTCService rTCService = this.rayksgxt;
                    VoiceRoomInfoBean voiceRoomInfoBean2 = rTCService.vmkneqpo;
                    if (voiceRoomInfoBean2 != null) {
                        voiceRoomInfoBean2.rcdeqgof(strAmeqpsol);
                    }
                    com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = rTCService.vrmdykex;
                    if (vmkneqpoVar != null) {
                        vmkneqpoVar.ameqpsol(strAmeqpsol);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), this.ivramyku);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<vhwegflt.ivhgbltu> rxCallBack;
        RxCallBack<ReconnectVoiceRoomAttachment> rxCallBack2;
        RxCallBack<MicInfoAttachment> rxCallBack3;
        RxCallBack<AgreeApplyUpMicAttachment> rxCallBack4;
        final int i = 0;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        if (voiceRoomInfoBean != null) {
            final com.voiceroom.services.rtcimpl.cmnpsoju cmnpsojuVar = new com.voiceroom.services.rtcimpl.cmnpsoju(voiceRoomInfoBean);
            cmnpsojuVar.rayksgxt = this.rmdnweqx;
            irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx> rmykpgbtVar = new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.RTCService$initRtcImplement$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Boolean bool) {
                    bool.booleanValue();
                    this.rayksgxt.vrmdykex = cmnpsojuVar;
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            };
            String str = cmnpsojuVar.adhwqgfj;
            L.vmkneqpo(str, "onInit");
            kotlinx.coroutines.internal.vrmdykex vrmdykexVar = VolcanoEngineRoomUtils.vmkneqpo;
            VolcanoEngineRoomUtils.rayksgxt(cmnpsojuVar.cmdkheqj);
            RTCVideo rTCVideoVmkneqpo = VolcanoEngineRoomUtils.vmkneqpo();
            VoiceRoomInfoBean voiceRoomInfoBean2 = cmnpsojuVar.vmkneqpo;
            String strImykhjxu = voiceRoomInfoBean2.imykhjxu();
            if (strImykhjxu == null) {
                strImykhjxu = "-1";
            }
            RTCRoom rTCRoomCreateRTCRoom = rTCVideoVmkneqpo.createRTCRoom(strImykhjxu);
            VolcanoEngineRoomUtils.vmkneqpo().setRtcVideoEventHandler(VolcanoEngineRoomUtils.ameqpsol);
            UserInfo userInfo = new UserInfo(voiceRoomInfoBean2.keqpflxu(), null);
            RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(ChannelProfile.CHANNEL_PROFILE_CHAT_ROOM, false, false, false, false);
            rTCRoomCreateRTCRoom.setRTCRoomEventHandler(cmnpsojuVar.irdyhqob);
            rTCRoomCreateRTCRoom.setUserVisibility(false);
            List listIrneqjbt = voiceRoomInfoBean2.irneqjbt();
            String strAmeqpsol = listIrneqjbt != null ? StringExtKt.ameqpsol(listIrneqjbt) : null;
            L.vmkneqpo(str, "joinRoom: " + strAmeqpsol);
            rTCRoomCreateRTCRoom.joinRoom(strAmeqpsol, userInfo, rTCRoomConfig);
            cmnpsojuVar.ikhwpfjl = rTCRoomCreateRTCRoom;
            rmykpgbtVar.invoke(Boolean.TRUE);
        }
        idynwqps idynwqpsVar = this.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        if (idynwqpsVar != null && (rxCallBack4 = idynwqpsVar.cmdkheqj) != null) {
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack4.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rkepsjbu
                public final /* synthetic */ RTCService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    AgreeApplyUpMicAttachment.vmkneqpo data;
                    Integer numVmkneqpo;
                    MicInfoAttachment.vmkneqpo data2;
                    Iterable iterableVmkneqpo;
                    Object obj2;
                    boolean z;
                    List listIrneqjbt2;
                    String str2;
                    List listIrcmdwst;
                    VoiceRoomInfoBean.User userIvramyku;
                    String str3;
                    List<vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo> listVmkneqpo;
                    switch (i) {
                        case 0:
                            AgreeApplyUpMicAttachment agreeApplyUpMicAttachment = (AgreeApplyUpMicAttachment) obj;
                            RTCService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            if (agreeApplyUpMicAttachment != null && (data = agreeApplyUpMicAttachment.getData()) != null && (numVmkneqpo = data.vmkneqpo()) != null) {
                                this$0.cmdkheqj(numVmkneqpo.intValue());
                                break;
                            }
                            break;
                        case 1:
                            MicInfoAttachment micInfoAttachment = (MicInfoAttachment) obj;
                            RTCService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$1.cmnpsoju;
                            if (rmykpgbtVar2 != null && rmykpgbtVar2.cmnpsoju && micInfoAttachment != null && (data2 = micInfoAttachment.getData()) != null && (iterableVmkneqpo = data2.vmkneqpo()) != null) {
                                Iterator it = iterableVmkneqpo.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        VoiceRoomInfoBean.User userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(userIvramyku2 != null ? userIvramyku2.getId() : null, rmykpgbtVar2.vmkneqpo)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj2;
                                if (micInfo != null && (z = !micInfo.ikhwpfjl()) != rmykpgbtVar2.ameqpsol) {
                                    rmykpgbtVar2.ameqpsol = z;
                                    this$1.ikhwpfjl(rmykpgbtVar2.rayksgxt);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ReconnectVoiceRoomAttachment reconnectVoiceRoomAttachment = (ReconnectVoiceRoomAttachment) obj;
                            RTCService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean data3 = reconnectVoiceRoomAttachment.getData();
                            if (data3 != null && (listIrneqjbt2 = data3.irneqjbt()) != null) {
                                String strAmeqpsol2 = StringExtKt.ameqpsol(listIrneqjbt2);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    voiceRoomInfoBean3.rcdeqgof(strAmeqpsol2);
                                }
                                com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar2 = this$2.vrmdykex;
                                if (vmkneqpoVar2 != null) {
                                    vmkneqpoVar2.ameqpsol(strAmeqpsol2);
                                }
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = this$2.cmnpsoju;
                                if (rmykpgbtVar3 != null && (str2 = rmykpgbtVar3.vmkneqpo) != null) {
                                    VoiceRoomInfoBean data4 = reconnectVoiceRoomAttachment.getData();
                                    Integer numValueOf = null;
                                    if (data4 != null && (listIrcmdwst = data4.ircmdwst()) != null) {
                                        Iterator it2 = listIrcmdwst.iterator();
                                        int i2 = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) it2.next();
                                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo2 == null || (userIvramyku = micInfo2.ivramyku()) == null) ? null : userIvramyku.getId(), str2)) {
                                                    i2++;
                                                }
                                            } else {
                                                i2 = -1;
                                            }
                                        }
                                        numValueOf = Integer.valueOf(i2);
                                    }
                                    this$2.ivramyku(numValueOf);
                                }
                                this$2.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                                break;
                            }
                            break;
                        default:
                            vhwegflt.ivhgbltu ivhgbltuVar = (vhwegflt.ivhgbltu) obj;
                            RTCService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = this$3.cmnpsoju;
                            if (rmykpgbtVar4 != null && (str3 = rmykpgbtVar4.vmkneqpo) != null) {
                                vhwegflt.ivhgbltu.vmkneqpo data5 = ivhgbltuVar.getData();
                                Integer numValueOf2 = null;
                                if (data5 != null && (listVmkneqpo = data5.vmkneqpo()) != null) {
                                    Iterator it3 = listVmkneqpo.iterator();
                                    int i3 = 0;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo r4 = (vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo) it3.next();
                                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(r4 != null ? r4.vmkneqpo() : null, str3)) {
                                                i3++;
                                            }
                                        } else {
                                            i3 = -1;
                                        }
                                    }
                                    numValueOf2 = Integer.valueOf(i3);
                                }
                                this$3.ivramyku(numValueOf2);
                            }
                            this$3.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = this.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack3 = idynwqpsVar2.adhwqgfj) != null) {
            final int i2 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rkepsjbu
                public final /* synthetic */ RTCService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    AgreeApplyUpMicAttachment.vmkneqpo data;
                    Integer numVmkneqpo;
                    MicInfoAttachment.vmkneqpo data2;
                    Iterable iterableVmkneqpo;
                    Object obj2;
                    boolean z;
                    List listIrneqjbt2;
                    String str2;
                    List listIrcmdwst;
                    VoiceRoomInfoBean.User userIvramyku;
                    String str3;
                    List<vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo> listVmkneqpo;
                    switch (i2) {
                        case 0:
                            AgreeApplyUpMicAttachment agreeApplyUpMicAttachment = (AgreeApplyUpMicAttachment) obj;
                            RTCService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            if (agreeApplyUpMicAttachment != null && (data = agreeApplyUpMicAttachment.getData()) != null && (numVmkneqpo = data.vmkneqpo()) != null) {
                                this$0.cmdkheqj(numVmkneqpo.intValue());
                                break;
                            }
                            break;
                        case 1:
                            MicInfoAttachment micInfoAttachment = (MicInfoAttachment) obj;
                            RTCService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$1.cmnpsoju;
                            if (rmykpgbtVar2 != null && rmykpgbtVar2.cmnpsoju && micInfoAttachment != null && (data2 = micInfoAttachment.getData()) != null && (iterableVmkneqpo = data2.vmkneqpo()) != null) {
                                Iterator it = iterableVmkneqpo.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        VoiceRoomInfoBean.User userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(userIvramyku2 != null ? userIvramyku2.getId() : null, rmykpgbtVar2.vmkneqpo)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj2;
                                if (micInfo != null && (z = !micInfo.ikhwpfjl()) != rmykpgbtVar2.ameqpsol) {
                                    rmykpgbtVar2.ameqpsol = z;
                                    this$1.ikhwpfjl(rmykpgbtVar2.rayksgxt);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ReconnectVoiceRoomAttachment reconnectVoiceRoomAttachment = (ReconnectVoiceRoomAttachment) obj;
                            RTCService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean data3 = reconnectVoiceRoomAttachment.getData();
                            if (data3 != null && (listIrneqjbt2 = data3.irneqjbt()) != null) {
                                String strAmeqpsol2 = StringExtKt.ameqpsol(listIrneqjbt2);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    voiceRoomInfoBean3.rcdeqgof(strAmeqpsol2);
                                }
                                com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar2 = this$2.vrmdykex;
                                if (vmkneqpoVar2 != null) {
                                    vmkneqpoVar2.ameqpsol(strAmeqpsol2);
                                }
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = this$2.cmnpsoju;
                                if (rmykpgbtVar3 != null && (str2 = rmykpgbtVar3.vmkneqpo) != null) {
                                    VoiceRoomInfoBean data4 = reconnectVoiceRoomAttachment.getData();
                                    Integer numValueOf = null;
                                    if (data4 != null && (listIrcmdwst = data4.ircmdwst()) != null) {
                                        Iterator it2 = listIrcmdwst.iterator();
                                        int i3 = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) it2.next();
                                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo2 == null || (userIvramyku = micInfo2.ivramyku()) == null) ? null : userIvramyku.getId(), str2)) {
                                                    i3++;
                                                }
                                            } else {
                                                i3 = -1;
                                            }
                                        }
                                        numValueOf = Integer.valueOf(i3);
                                    }
                                    this$2.ivramyku(numValueOf);
                                }
                                this$2.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                                break;
                            }
                            break;
                        default:
                            vhwegflt.ivhgbltu ivhgbltuVar = (vhwegflt.ivhgbltu) obj;
                            RTCService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = this$3.cmnpsoju;
                            if (rmykpgbtVar4 != null && (str3 = rmykpgbtVar4.vmkneqpo) != null) {
                                vhwegflt.ivhgbltu.vmkneqpo data5 = ivhgbltuVar.getData();
                                Integer numValueOf2 = null;
                                if (data5 != null && (listVmkneqpo = data5.vmkneqpo()) != null) {
                                    Iterator it3 = listVmkneqpo.iterator();
                                    int i4 = 0;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo r4 = (vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo) it3.next();
                                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(r4 != null ? r4.vmkneqpo() : null, str3)) {
                                                i4++;
                                            }
                                        } else {
                                            i4 = -1;
                                        }
                                    }
                                    numValueOf2 = Integer.valueOf(i4);
                                }
                                this$3.ivramyku(numValueOf2);
                            }
                            this$3.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = this.rayksgxt;
        if (idynwqpsVar3 != null && (rxCallBack2 = idynwqpsVar3.cdhnwfbx) != null) {
            final int i3 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rkepsjbu
                public final /* synthetic */ RTCService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    AgreeApplyUpMicAttachment.vmkneqpo data;
                    Integer numVmkneqpo;
                    MicInfoAttachment.vmkneqpo data2;
                    Iterable iterableVmkneqpo;
                    Object obj2;
                    boolean z;
                    List listIrneqjbt2;
                    String str2;
                    List listIrcmdwst;
                    VoiceRoomInfoBean.User userIvramyku;
                    String str3;
                    List<vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo> listVmkneqpo;
                    switch (i3) {
                        case 0:
                            AgreeApplyUpMicAttachment agreeApplyUpMicAttachment = (AgreeApplyUpMicAttachment) obj;
                            RTCService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            if (agreeApplyUpMicAttachment != null && (data = agreeApplyUpMicAttachment.getData()) != null && (numVmkneqpo = data.vmkneqpo()) != null) {
                                this$0.cmdkheqj(numVmkneqpo.intValue());
                                break;
                            }
                            break;
                        case 1:
                            MicInfoAttachment micInfoAttachment = (MicInfoAttachment) obj;
                            RTCService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$1.cmnpsoju;
                            if (rmykpgbtVar2 != null && rmykpgbtVar2.cmnpsoju && micInfoAttachment != null && (data2 = micInfoAttachment.getData()) != null && (iterableVmkneqpo = data2.vmkneqpo()) != null) {
                                Iterator it = iterableVmkneqpo.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        VoiceRoomInfoBean.User userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(userIvramyku2 != null ? userIvramyku2.getId() : null, rmykpgbtVar2.vmkneqpo)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj2;
                                if (micInfo != null && (z = !micInfo.ikhwpfjl()) != rmykpgbtVar2.ameqpsol) {
                                    rmykpgbtVar2.ameqpsol = z;
                                    this$1.ikhwpfjl(rmykpgbtVar2.rayksgxt);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ReconnectVoiceRoomAttachment reconnectVoiceRoomAttachment = (ReconnectVoiceRoomAttachment) obj;
                            RTCService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean data3 = reconnectVoiceRoomAttachment.getData();
                            if (data3 != null && (listIrneqjbt2 = data3.irneqjbt()) != null) {
                                String strAmeqpsol2 = StringExtKt.ameqpsol(listIrneqjbt2);
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean3 != null) {
                                    voiceRoomInfoBean3.rcdeqgof(strAmeqpsol2);
                                }
                                com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar2 = this$2.vrmdykex;
                                if (vmkneqpoVar2 != null) {
                                    vmkneqpoVar2.ameqpsol(strAmeqpsol2);
                                }
                                com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = this$2.cmnpsoju;
                                if (rmykpgbtVar3 != null && (str2 = rmykpgbtVar3.vmkneqpo) != null) {
                                    VoiceRoomInfoBean data4 = reconnectVoiceRoomAttachment.getData();
                                    Integer numValueOf = null;
                                    if (data4 != null && (listIrcmdwst = data4.ircmdwst()) != null) {
                                        Iterator it2 = listIrcmdwst.iterator();
                                        int i4 = 0;
                                        while (true) {
                                            if (it2.hasNext()) {
                                                VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) it2.next();
                                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo2 == null || (userIvramyku = micInfo2.ivramyku()) == null) ? null : userIvramyku.getId(), str2)) {
                                                    i4++;
                                                }
                                            } else {
                                                i4 = -1;
                                            }
                                        }
                                        numValueOf = Integer.valueOf(i4);
                                    }
                                    this$2.ivramyku(numValueOf);
                                }
                                this$2.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                                break;
                            }
                            break;
                        default:
                            vhwegflt.ivhgbltu ivhgbltuVar = (vhwegflt.ivhgbltu) obj;
                            RTCService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = this$3.cmnpsoju;
                            if (rmykpgbtVar4 != null && (str3 = rmykpgbtVar4.vmkneqpo) != null) {
                                vhwegflt.ivhgbltu.vmkneqpo data5 = ivhgbltuVar.getData();
                                Integer numValueOf2 = null;
                                if (data5 != null && (listVmkneqpo = data5.vmkneqpo()) != null) {
                                    Iterator it3 = listVmkneqpo.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (it3.hasNext()) {
                                            vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo r4 = (vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo) it3.next();
                                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(r4 != null ? r4.vmkneqpo() : null, str3)) {
                                                i5++;
                                            }
                                        } else {
                                            i5 = -1;
                                        }
                                    }
                                    numValueOf2 = Integer.valueOf(i5);
                                }
                                this$3.ivramyku(numValueOf2);
                            }
                            this$3.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar4 = this.rayksgxt;
        if (idynwqpsVar4 == null || (rxCallBack = idynwqpsVar4.acyesfbt) == null) {
            return;
        }
        final int i4 = 3;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.rkepsjbu
            public final /* synthetic */ RTCService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                AgreeApplyUpMicAttachment.vmkneqpo data;
                Integer numVmkneqpo;
                MicInfoAttachment.vmkneqpo data2;
                Iterable iterableVmkneqpo;
                Object obj2;
                boolean z;
                List listIrneqjbt2;
                String str2;
                List listIrcmdwst;
                VoiceRoomInfoBean.User userIvramyku;
                String str3;
                List<vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo> listVmkneqpo;
                switch (i4) {
                    case 0:
                        AgreeApplyUpMicAttachment agreeApplyUpMicAttachment = (AgreeApplyUpMicAttachment) obj;
                        RTCService this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (agreeApplyUpMicAttachment != null && (data = agreeApplyUpMicAttachment.getData()) != null && (numVmkneqpo = data.vmkneqpo()) != null) {
                            this$0.cmdkheqj(numVmkneqpo.intValue());
                            break;
                        }
                        break;
                    case 1:
                        MicInfoAttachment micInfoAttachment = (MicInfoAttachment) obj;
                        RTCService this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this$1.cmnpsoju;
                        if (rmykpgbtVar2 != null && rmykpgbtVar2.cmnpsoju && micInfoAttachment != null && (data2 = micInfoAttachment.getData()) != null && (iterableVmkneqpo = data2.vmkneqpo()) != null) {
                            Iterator it = iterableVmkneqpo.iterator();
                            while (true) {
                                obj2 = null;
                                if (it.hasNext()) {
                                    Object next = it.next();
                                    VoiceRoomInfoBean.User userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(userIvramyku2 != null ? userIvramyku2.getId() : null, rmykpgbtVar2.vmkneqpo)) {
                                        obj2 = next;
                                    }
                                }
                            }
                            VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj2;
                            if (micInfo != null && (z = !micInfo.ikhwpfjl()) != rmykpgbtVar2.ameqpsol) {
                                rmykpgbtVar2.ameqpsol = z;
                                this$1.ikhwpfjl(rmykpgbtVar2.rayksgxt);
                                break;
                            }
                        }
                        break;
                    case 2:
                        ReconnectVoiceRoomAttachment reconnectVoiceRoomAttachment = (ReconnectVoiceRoomAttachment) obj;
                        RTCService this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        VoiceRoomInfoBean data3 = reconnectVoiceRoomAttachment.getData();
                        if (data3 != null && (listIrneqjbt2 = data3.irneqjbt()) != null) {
                            String strAmeqpsol2 = StringExtKt.ameqpsol(listIrneqjbt2);
                            VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                            if (voiceRoomInfoBean3 != null) {
                                voiceRoomInfoBean3.rcdeqgof(strAmeqpsol2);
                            }
                            com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar2 = this$2.vrmdykex;
                            if (vmkneqpoVar2 != null) {
                                vmkneqpoVar2.ameqpsol(strAmeqpsol2);
                            }
                            com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = this$2.cmnpsoju;
                            if (rmykpgbtVar3 != null && (str2 = rmykpgbtVar3.vmkneqpo) != null) {
                                VoiceRoomInfoBean data4 = reconnectVoiceRoomAttachment.getData();
                                Integer numValueOf = null;
                                if (data4 != null && (listIrcmdwst = data4.ircmdwst()) != null) {
                                    Iterator it2 = listIrcmdwst.iterator();
                                    int i5 = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) it2.next();
                                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo2 == null || (userIvramyku = micInfo2.ivramyku()) == null) ? null : userIvramyku.getId(), str2)) {
                                                i5++;
                                            }
                                        } else {
                                            i5 = -1;
                                        }
                                    }
                                    numValueOf = Integer.valueOf(i5);
                                }
                                this$2.ivramyku(numValueOf);
                            }
                            this$2.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                            break;
                        }
                        break;
                    default:
                        vhwegflt.ivhgbltu ivhgbltuVar = (vhwegflt.ivhgbltu) obj;
                        RTCService this$3 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = this$3.cmnpsoju;
                        if (rmykpgbtVar4 != null && (str3 = rmykpgbtVar4.vmkneqpo) != null) {
                            vhwegflt.ivhgbltu.vmkneqpo data5 = ivhgbltuVar.getData();
                            Integer numValueOf2 = null;
                            if (data5 != null && (listVmkneqpo = data5.vmkneqpo()) != null) {
                                Iterator it3 = listVmkneqpo.iterator();
                                int i6 = 0;
                                while (true) {
                                    if (it3.hasNext()) {
                                        vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo r4 = (vhwegflt.ivhgbltu.vmkneqpo.C٠١٤٠vmkneqpo) it3.next();
                                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(r4 != null ? r4.vmkneqpo() : null, str3)) {
                                            i6++;
                                        }
                                    } else {
                                        i6 = -1;
                                    }
                                }
                                numValueOf2 = Integer.valueOf(i6);
                            }
                            this$3.ivramyku(numValueOf2);
                        }
                        this$3.cmdkheqj.onNext(kotlin.cdhnwfbx.vmkneqpo);
                        break;
                }
            }
        }), vmkneqpoVar);
    }

    public final void ikhwpfjl(boolean z) {
        com.voiceroom.bean.rmykpgbt rmykpgbtVar = this.cmnpsoju;
        boolean z2 = true;
        if ((rmykpgbtVar == null || !rmykpgbtVar.ameqpsol) && !z) {
            z2 = false;
        }
        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = this.vrmdykex;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.rayksgxt(z2);
        }
        com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this.cmnpsoju;
        if (rmykpgbtVar2 != null) {
            if (!rmykpgbtVar2.ameqpsol) {
                rmykpgbtVar2.rayksgxt = z;
            }
            rmykpgbtVar2.ivramyku = z2;
        }
        VoiceRoomService.cmnpsoju cmnpsojuVar = this.ameqpsol;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.ivramyku();
        }
    }

    public final void irdyhqob(int i) {
        String strVmnepjlt;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
            return;
        }
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().mknwqslu(String.valueOf(i), strVmnepjlt), null, null, null, true, null, 55), this.ivramyku);
    }

    public final void ivramyku(Integer num) {
        List listIrcmdwst;
        VoiceRoomInfoBean.MicInfo micInfo;
        RxCallBack<Boolean> rxCallBack;
        int iIntValue = num != null ? num.intValue() : -1;
        com.voiceroom.bean.rmykpgbt rmykpgbtVar = this.cmnpsoju;
        if (rmykpgbtVar == null || rmykpgbtVar.cmnpsoju || iIntValue < 0) {
            if (rmykpgbtVar == null || !rmykpgbtVar.cmnpsoju || iIntValue >= 0) {
                return;
            }
            vrmdykex();
            return;
        }
        rmykpgbtVar.cmnpsoju = true;
        idynwqps idynwqpsVar = this.rayksgxt;
        if (idynwqpsVar != null && (rxCallBack = idynwqpsVar.rmdnweqx) != null) {
            rxCallBack.vmkneqpo(Boolean.TRUE);
        }
        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = this.vrmdykex;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.ikhwpfjl();
        }
        com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = this.cmnpsoju;
        if (rmykpgbtVar2 != null) {
            VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
            rmykpgbtVar2.ameqpsol = (voiceRoomInfoBean == null || (listIrcmdwst = voiceRoomInfoBean.ircmdwst()) == null || (micInfo = (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.ivhgbltu(listIrcmdwst, iIntValue)) == null || micInfo.ikhwpfjl()) ? false : true;
        }
        com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = this.cmnpsoju;
        ikhwpfjl(rmykpgbtVar3 != null && rmykpgbtVar3.rayksgxt);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = this.vrmdykex;
        if (vmkneqpoVar != null) {
            if (!vmkneqpoVar.ivramyku.ivramyku) {
                vmkneqpoVar.ivramyku.dispose();
            }
            vmkneqpoVar.rayksgxt = null;
            vmkneqpoVar.cmnpsoju();
        }
        this.vrmdykex = null;
    }

    public final void vrmdykex() {
        RxCallBack<Boolean> rxCallBack;
        com.voiceroom.bean.rmykpgbt rmykpgbtVar = this.cmnpsoju;
        if (rmykpgbtVar != null) {
            rmykpgbtVar.cmnpsoju = false;
        }
        idynwqps idynwqpsVar = this.rayksgxt;
        if (idynwqpsVar != null && (rxCallBack = idynwqpsVar.rmdnweqx) != null) {
            rxCallBack.vmkneqpo(Boolean.FALSE);
        }
        com.voiceroom.services.rtcimpl.vmkneqpo vmkneqpoVar = this.vrmdykex;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.irdyhqob();
        }
        VoiceRoomService.cmnpsoju cmnpsojuVar = this.ameqpsol;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.ivramyku();
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
    }
}