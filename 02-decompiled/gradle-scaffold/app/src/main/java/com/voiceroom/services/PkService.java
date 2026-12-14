package com.voiceroom.services;

import com.example.common.utils.RxCallBack;
import com.net.retrofit.bean.PKUserBean;
import com.net.retrofit.bean.PkProgressBean;
import com.net.retrofit.bean.PkResultResponse;
import com.net.retrofit.bean.RoomPkStateBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomPkInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: PK Leader vs Competitor
 * Detected Roles: PK Team Leader vs Challenger
 * Domain Role Signals: PKUserBean, pKUserBean, pKUserBean2, voiceroom
 * Key Role Branches:
 *   - L242 [PK Role]: if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, da
 *   - L260 [PK Role]: if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, 
 *   - L372 [PK Role]: if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, da
 *   - L390 [PK Role]: if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, 
 *   - L502 [PK Role]: if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, da
 */

public final class PkService extends com.voiceroom.base.vmkneqpo {
    public long cmdkheqj;
    public long irdyhqob;
    public io.reactivex.disposables.cmnpsoju ivhgbltu;
    public io.reactivex.disposables.cmnpsoju rkepsjbu;
    public PKUserBean rmdnweqx;
    public PKUserBean rmykpgbt;
    public long rweobxtu;
    public long vrmdykex;
    public final long ikhwpfjl = 1500;
    public final RxCallBack<PKUserBean> ihpsofjb = new RxCallBack<>();
    public final RxCallBack<PKUserBean> vrdkhpbx = new RxCallBack<>();
    public final RxCallBack<PKUserBean> vryhnwqf = new RxCallBack<>();
    public final RxCallBack<PKUserBean> cdhnwfbx = new RxCallBack<>();
    public final RxCallBack<vhwegflt.icdkqoxt.vmkneqpo> rachnptu = new RxCallBack<>();
    public final RxCallBack<List<PKUserBean>> ircmdwst = new RxCallBack<>();
    public final RxCallBack<List<PKUserBean>> rcmdsgjl = new RxCallBack<>();
    public final RxCallBack<PkProgressBean> myweqsfj = new RxCallBack<>();
    public final RxCallBack<Long> icdkqoxt = new RxCallBack<>();
    public final RxCallBack<PkResultResponse> rmkwqpsb = new RxCallBack<>();
    public final long neqsfblt = 1000;

    public static final void ivramyku(PkService pkService, String str, Long l, long j, boolean z) {
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps;
        VoiceRoomInfoBean voiceRoomInfoBean = pkService.vmkneqpo;
        String strRayksgxt = (voiceRoomInfoBean == null || (voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean.idynwqps()) == null) ? null : voiceRoomPkInfoBeanIdynwqps.rayksgxt();
        VoiceRoomInfoBean voiceRoomInfoBean2 = pkService.vmkneqpo;
        if ((voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.idynwqps() : null) == null) {
            VoiceRoomInfoBean voiceRoomInfoBean3 = pkService.vmkneqpo;
            if (voiceRoomInfoBean3 != null) {
                voiceRoomInfoBean3.adynwesg(new VoiceRoomPkInfoBean((List) null, (PKUserBean) null, (PKUserBean) null, str, (PkProgressBean) null, (List) null, (Long) null, (Long) null));
            }
        } else {
            VoiceRoomInfoBean voiceRoomInfoBean4 = pkService.vmkneqpo;
            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps2 = voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.idynwqps() : null;
            if (voiceRoomPkInfoBeanIdynwqps2 != null) {
                voiceRoomPkInfoBeanIdynwqps2.rmdnweqx(str);
            }
        }
        VoiceRoomInfoBean voiceRoomInfoBean5 = pkService.vmkneqpo;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps3 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
        if (voiceRoomPkInfoBeanIdynwqps3 != null) {
            voiceRoomPkInfoBeanIdynwqps3.vryhnwqf(l);
        }
        VoiceRoomInfoBean voiceRoomInfoBean6 = pkService.vmkneqpo;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
        if (voiceRoomPkInfoBeanIdynwqps4 != null) {
            voiceRoomPkInfoBeanIdynwqps4.vrdkhpbx(Long.valueOf(j));
        }
        pkService.cmdkheqj = j;
        if (z || !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRayksgxt, str)) {
            pkService.rachnptu.vmkneqpo(new vhwegflt.icdkqoxt.vmkneqpo(str, Long.valueOf(pkService.vrmdykex), Long.valueOf(j), l));
        }
        pkService.vrmdykex(str);
    }

    public final void adhwqgfj(final irckwqgf.cdhnwfbx<? super Boolean, ? super RoomPkStateBean, kotlin.cdhnwfbx> cdhnwfbxVar) {
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            cdhnwfbxVar.invoke(Boolean.FALSE, null);
        } else {
            rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().ayhpflxt(strVmnepjlt, System.currentTimeMillis()), new irckwqgf.rmykpgbt<rcmqpgjt.akwqpsfx<RoomPkStateBean>, kotlin.cdhnwfbx>(cdhnwfbxVar) { // from class: com.voiceroom.services.PkService$apiRoomPkState$1
                public final /* synthetic */ Lambda rayksgxt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                    this.rayksgxt = (Lambda) cdhnwfbxVar;
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(rcmqpgjt.akwqpsfx<RoomPkStateBean> akwqpsfxVar) {
                    rcmqpgjt.akwqpsfx<RoomPkStateBean> akwqpsfxVar2 = akwqpsfxVar;
                    this.rayksgxt.invoke(Boolean.TRUE, akwqpsfxVar2 != null ? (RoomPkStateBean) akwqpsfxVar2.cmnpsoju() : null);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>(cdhnwfbxVar) { // from class: com.voiceroom.services.PkService$apiRoomPkState$2
                public final /* synthetic */ Lambda rayksgxt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                    this.rayksgxt = (Lambda) cdhnwfbxVar;
                }

                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                    ((Number) num).intValue();
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, "<anonymous parameter 1>");
                    this.rayksgxt.invoke(Boolean.FALSE, null);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, null, false, null, 60), this.ivramyku);
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        PkService pkService;
        RxCallBack<vhwegflt.myweqsfj> rxCallBack;
        RxCallBack<vhwegflt.vryhnwqf> rxCallBack2;
        RxCallBack<vhwegflt.rcmdsgjl> rxCallBack3;
        RxCallBack<vhwegflt.ircmdwst> rxCallBack4;
        RxCallBack<vhwegflt.icdkqoxt> rxCallBack5;
        RxCallBack<vhwegflt.rachnptu> rxCallBack6;
        RxCallBack<vhwegflt.cdhnwfbx> rxCallBack7;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps2;
        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps3;
        Long lIrayejlu;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        this.vrmdykex = (voiceRoomInfoBean == null || (lIrayejlu = voiceRoomInfoBean.irayejlu()) == null) ? 0L : lIrayejlu.longValue();
        this.cmdkheqj = 0L;
        VoiceRoomInfoBean voiceRoomInfoBean2 = this.vmkneqpo;
        Long lIkhwpfjl = null;
        String strRayksgxt = (voiceRoomInfoBean2 == null || (voiceRoomPkInfoBeanIdynwqps3 = voiceRoomInfoBean2.idynwqps()) == null) ? null : voiceRoomPkInfoBeanIdynwqps3.rayksgxt();
        com.net.retrofit.bean.vmkneqpo.vmkneqpo.getClass();
        String str = com.net.retrofit.bean.vmkneqpo.ameqpsol;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRayksgxt, str)) {
            long j = this.vrmdykex;
            VoiceRoomInfoBean voiceRoomInfoBean3 = this.vmkneqpo;
            if (voiceRoomInfoBean3 != null && (voiceRoomPkInfoBeanIdynwqps2 = voiceRoomInfoBean3.idynwqps()) != null) {
                lIkhwpfjl = voiceRoomPkInfoBeanIdynwqps2.ikhwpfjl();
            }
            long j2 = this.irdyhqob + 1;
            this.irdyhqob = j2;
            pkService = this;
            adhwqgfj(new PkService$requestRoomPkState$1(j, pkService, j2, strRayksgxt, null, lIkhwpfjl, false));
        } else {
            pkService = this;
            vrmdykex(strRayksgxt);
        }
        VoiceRoomInfoBean voiceRoomInfoBean4 = pkService.vmkneqpo;
        if (voiceRoomInfoBean4 != null && (voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean4.idynwqps()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomPkInfoBeanIdynwqps.rayksgxt(), str)) {
            pkService.rmdnweqx = voiceRoomPkInfoBeanIdynwqps.cmnpsoju();
            pkService.rmykpgbt = voiceRoomPkInfoBeanIdynwqps.ameqpsol();
        }
        idynwqps idynwqpsVar = pkService.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = pkService.ivramyku;
        if (idynwqpsVar != null && (rxCallBack7 = idynwqpsVar.rmkwqpsb) != null) {
            final int i = 4;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack7.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = pkService.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack6 = idynwqpsVar2.ivhgbltu) != null) {
            final int i2 = 5;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack6.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i2) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = pkService.rayksgxt;
        if (idynwqpsVar3 != null && (rxCallBack5 = idynwqpsVar3.rweobxtu) != null) {
            final int i3 = 0;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack5.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i3) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar4 = pkService.rayksgxt;
        if (idynwqpsVar4 != null && (rxCallBack4 = idynwqpsVar4.neqsfblt) != null) {
            final int i4 = 6;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack4.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i4) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar5 = pkService.rayksgxt;
        if (idynwqpsVar5 != null && (rxCallBack3 = idynwqpsVar5.akwqpsfx) != null) {
            final int i5 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i5) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar6 = pkService.rayksgxt;
        if (idynwqpsVar6 != null && (rxCallBack2 = idynwqpsVar6.imynwpfb) != null) {
            final int i6 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
                public final /* synthetic */ PkService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Long lAmeqpsol;
                    Iterable iterableVmkneqpo;
                    Iterable iterableVmkneqpo2;
                    switch (i6) {
                        case 0:
                            vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                            PkService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                            long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                            vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                            if (jLongValue >= this$0.vrmdykex && data2 != null) {
                                this$0.vrmdykex = jLongValue;
                                this$0.rmdnweqx = null;
                                this$0.rmykpgbt = null;
                                String strCmnpsoju = data2.cmnpsoju();
                                Long lRayksgxt = data2.rayksgxt();
                                long j3 = this$0.irdyhqob + 1;
                                this$0.irdyhqob = j3;
                                this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                                break;
                            }
                            break;
                        case 1:
                            vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                            PkService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                                vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                                voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                            }
                            vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                            if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                                this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                                break;
                            }
                            break;
                        case 2:
                            vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                            PkService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                                voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                            }
                            PkProgressBean data5 = vryhnwqfVar.getData();
                            if (data5 != null) {
                                this$2.myweqsfj.vmkneqpo(data5);
                            }
                            break;
                        case 3:
                            PkService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            this$3.ikhwpfjl();
                            PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                            if (data6 != null) {
                                this$3.rmkwqpsb.vmkneqpo(data6);
                            }
                            break;
                        case 4:
                            PkService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                            if (data7 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                    voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                                }
                                this$4.ihpsofjb.vmkneqpo(data7);
                                PKUserBean pKUserBean = this$4.rmdnweqx;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                    this$4.rmdnweqx = data7;
                                    this$4.vryhnwqf.vmkneqpo(data7);
                                }
                            }
                            break;
                        case 5:
                            PkService this$5 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                            PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                            if (data8 != null) {
                                VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                                if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                    voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                                }
                                this$5.vrdkhpbx.vmkneqpo(data8);
                                PKUserBean pKUserBean2 = this$5.rmykpgbt;
                                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                    this$5.rmykpgbt = data8;
                                    this$5.cdhnwfbx.vmkneqpo(data8);
                                }
                            }
                            break;
                        default:
                            vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                            PkService this$6 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                            VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                                vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                                voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                            }
                            vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                            if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                                this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar7 = pkService.rayksgxt;
        if (idynwqpsVar7 == null || (rxCallBack = idynwqpsVar7.vmnepjlt) == null) {
            return;
        }
        final int i7 = 3;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ivhgbltu
            public final /* synthetic */ PkService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                Long lAmeqpsol;
                Iterable iterableVmkneqpo;
                Iterable iterableVmkneqpo2;
                switch (i7) {
                    case 0:
                        vhwegflt.icdkqoxt icdkqoxtVar = (vhwegflt.icdkqoxt) obj;
                        PkService this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        vhwegflt.icdkqoxt.vmkneqpo data = icdkqoxtVar.getData();
                        long jLongValue = (data == null || (lAmeqpsol = data.ameqpsol()) == null) ? this$0.vrmdykex : lAmeqpsol.longValue();
                        vhwegflt.icdkqoxt.vmkneqpo data2 = icdkqoxtVar.getData();
                        if (jLongValue >= this$0.vrmdykex && data2 != null) {
                            this$0.vrmdykex = jLongValue;
                            this$0.rmdnweqx = null;
                            this$0.rmykpgbt = null;
                            String strCmnpsoju = data2.cmnpsoju();
                            Long lRayksgxt = data2.rayksgxt();
                            long j3 = this$0.irdyhqob + 1;
                            this$0.irdyhqob = j3;
                            this$0.adhwqgfj(new PkService$requestRoomPkState$1(jLongValue, this$0, j3, strCmnpsoju, data2, lRayksgxt, true));
                            break;
                        }
                        break;
                    case 1:
                        vhwegflt.rcmdsgjl rcmdsgjlVar = (vhwegflt.rcmdsgjl) obj;
                        PkService this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        VoiceRoomInfoBean voiceRoomInfoBean5 = this$1.vmkneqpo;
                        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps4 = voiceRoomInfoBean5 != null ? voiceRoomInfoBean5.idynwqps() : null;
                        if (voiceRoomPkInfoBeanIdynwqps4 != null) {
                            vhwegflt.rcmdsgjl.vmkneqpo data3 = rcmdsgjlVar.getData();
                            voiceRoomPkInfoBeanIdynwqps4.ihpsofjb(data3 != null ? data3.vmkneqpo() : null);
                        }
                        vhwegflt.rcmdsgjl.vmkneqpo data4 = rcmdsgjlVar.getData();
                        if (data4 != null && (iterableVmkneqpo = data4.vmkneqpo()) != null) {
                            this$1.rcmdsgjl.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo));
                            break;
                        }
                        break;
                    case 2:
                        vhwegflt.vryhnwqf vryhnwqfVar = (vhwegflt.vryhnwqf) obj;
                        PkService this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        VoiceRoomInfoBean voiceRoomInfoBean6 = this$2.vmkneqpo;
                        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps5 = voiceRoomInfoBean6 != null ? voiceRoomInfoBean6.idynwqps() : null;
                        if (voiceRoomPkInfoBeanIdynwqps5 != null) {
                            voiceRoomPkInfoBeanIdynwqps5.rmykpgbt(vryhnwqfVar != null ? vryhnwqfVar.getData() : null);
                        }
                        PkProgressBean data5 = vryhnwqfVar.getData();
                        if (data5 != null) {
                            this$2.myweqsfj.vmkneqpo(data5);
                        }
                        break;
                    case 3:
                        PkService this$3 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ikhwpfjl();
                        PkResultResponse data6 = ((vhwegflt.myweqsfj) obj).getData();
                        if (data6 != null) {
                            this$3.rmkwqpsb.vmkneqpo(data6);
                        }
                        break;
                    case 4:
                        PkService this$4 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                        PKUserBean data7 = ((vhwegflt.cdhnwfbx) obj).getData();
                        if (data7 != null) {
                            VoiceRoomInfoBean voiceRoomInfoBean7 = this$4.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps6 = voiceRoomInfoBean7 != null ? voiceRoomInfoBean7.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps6 != null) {
                                voiceRoomPkInfoBeanIdynwqps6.irdyhqob(data7);
                            }
                            this$4.ihpsofjb.vmkneqpo(data7);
                            PKUserBean pKUserBean = this$4.rmdnweqx;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean != null ? pKUserBean.cmnpsoju() : null, data7.cmnpsoju())) { // [ROLE: PK Role]
                                this$4.rmdnweqx = data7;
                                this$4.vryhnwqf.vmkneqpo(data7);
                            }
                        }
                        break;
                    case 5:
                        PkService this$5 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$5, "this$0");
                        PKUserBean data8 = ((vhwegflt.rachnptu) obj).getData();
                        if (data8 != null) {
                            VoiceRoomInfoBean voiceRoomInfoBean8 = this$5.vmkneqpo;
                            VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps7 = voiceRoomInfoBean8 != null ? voiceRoomInfoBean8.idynwqps() : null;
                            if (voiceRoomPkInfoBeanIdynwqps7 != null) {
                                voiceRoomPkInfoBeanIdynwqps7.cmdkheqj(data8);
                            }
                            this$5.vrdkhpbx.vmkneqpo(data8);
                            PKUserBean pKUserBean2 = this$5.rmykpgbt;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pKUserBean2 != null ? pKUserBean2.cmnpsoju() : null, data8.cmnpsoju())) { // [ROLE: PK Role]
                                this$5.rmykpgbt = data8;
                                this$5.cdhnwfbx.vmkneqpo(data8);
                            }
                        }
                        break;
                    default:
                        vhwegflt.ircmdwst ircmdwstVar = (vhwegflt.ircmdwst) obj;
                        PkService this$6 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$6, "this$0");
                        VoiceRoomInfoBean voiceRoomInfoBean9 = this$6.vmkneqpo;
                        VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps8 = voiceRoomInfoBean9 != null ? voiceRoomInfoBean9.idynwqps() : null;
                        if (voiceRoomPkInfoBeanIdynwqps8 != null) {
                            vhwegflt.ircmdwst.vmkneqpo data9 = ircmdwstVar.getData();
                            voiceRoomPkInfoBeanIdynwqps8.vrmdykex(data9 != null ? data9.vmkneqpo() : null);
                        }
                        vhwegflt.ircmdwst.vmkneqpo data10 = ircmdwstVar.getData();
                        if (data10 != null && (iterableVmkneqpo2 = data10.vmkneqpo()) != null) {
                            this$6.ircmdwst.vmkneqpo(kotlin.collections.neqsfblt.myweqsfj(iterableVmkneqpo2));
                            break;
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
    }

    public final void ikhwpfjl() {
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.rkepsjbu;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.rkepsjbu = null;
        this.rweobxtu++;
    }

    public final void irdyhqob() {
        ikhwpfjl();
        final long j = this.rweobxtu + 1;
        this.rweobxtu = j;
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = ivrknqgj.rmdnweqx.timer(this.ikhwpfjl, TimeUnit.MILLISECONDS).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).subscribe(new rmykpgbt(5, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.PkService$startPkFinishStateCheck$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps;
                final PkService pkService = this;
                String strRayksgxt = null;
                pkService.rkepsjbu = null;
                long j2 = pkService.rweobxtu;
                final long j3 = j;
                if (j3 == j2) {
                    VoiceRoomInfoBean voiceRoomInfoBean = pkService.vmkneqpo;
                    if (voiceRoomInfoBean != null && (voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean.idynwqps()) != null) {
                        strRayksgxt = voiceRoomPkInfoBeanIdynwqps.rayksgxt();
                    }
                    com.net.retrofit.bean.vmkneqpo.vmkneqpo.getClass();
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRayksgxt, com.net.retrofit.bean.vmkneqpo.ameqpsol)) {
                        pkService.adhwqgfj(new irckwqgf.cdhnwfbx<Boolean, RoomPkStateBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.PkService$startPkFinishStateCheck$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // irckwqgf.cdhnwfbx
                            public final kotlin.cdhnwfbx invoke(Boolean bool, RoomPkStateBean roomPkStateBean) {
                                String strCmnpsoju;
                                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps2;
                                boolean zBooleanValue = bool.booleanValue();
                                RoomPkStateBean roomPkStateBean2 = roomPkStateBean;
                                PkService pkService2 = pkService;
                                if (j3 == pkService2.rweobxtu && zBooleanValue && roomPkStateBean2 != null && (strCmnpsoju = roomPkStateBean2.cmnpsoju()) != null) {
                                    com.net.retrofit.bean.vmkneqpo.vmkneqpo.getClass();
                                    if (!strCmnpsoju.equals(com.net.retrofit.bean.vmkneqpo.ameqpsol)) {
                                        VoiceRoomInfoBean voiceRoomInfoBean2 = pkService2.vmkneqpo;
                                        PkService.ivramyku(pkService2, strCmnpsoju, (voiceRoomInfoBean2 == null || (voiceRoomPkInfoBeanIdynwqps2 = voiceRoomInfoBean2.idynwqps()) == null) ? null : voiceRoomPkInfoBeanIdynwqps2.ikhwpfjl(), 0L, true);
                                    }
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new rmykpgbt(6, new irckwqgf.rmykpgbt<Throwable, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.PkService$startPkFinishStateCheck$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Throwable th) {
                this.rayksgxt.rkepsjbu = null;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        this.rkepsjbu = cmnpsojuVarSubscribe;
        if (cmnpsojuVarSubscribe != null) {
            rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, this.ivramyku);
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ivhgbltu;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.ivhgbltu = null;
        ikhwpfjl();
    }

    public final void vrmdykex(String str) {
        com.net.retrofit.bean.vmkneqpo.vmkneqpo.getClass();
        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, com.net.retrofit.bean.vmkneqpo.ameqpsol)) {
            io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ivhgbltu;
            if (cmnpsojuVar != null) {
                cmnpsojuVar.dispose();
            }
            this.ivhgbltu = null;
            ikhwpfjl();
            return;
        }
        ikhwpfjl();
        long j = this.cmdkheqj;
        if (j <= 0) {
            io.reactivex.disposables.cmnpsoju cmnpsojuVar2 = this.ivhgbltu;
            if (cmnpsojuVar2 != null) {
                cmnpsojuVar2.dispose();
            }
            this.ivhgbltu = null;
            irdyhqob();
            return;
        }
        long j2 = this.neqsfblt;
        long j3 = j % j2;
        final long j4 = j - j3;
        this.cmdkheqj = j4;
        long j5 = (j4 / j2) + 1;
        io.reactivex.disposables.cmnpsoju cmnpsojuVar3 = this.ivhgbltu;
        if (cmnpsojuVar3 != null) {
            cmnpsojuVar3.dispose();
        }
        this.ivhgbltu = ivrknqgj.rmdnweqx.interval(j3, j2, TimeUnit.MILLISECONDS).take(j5).map(new rmykpgbt(2, new irckwqgf.rmykpgbt<Long, Long>() { // from class: com.voiceroom.services.PkService$startPkTimeDown$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final Long invoke(Long l) {
                Long it = l;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                return Long.valueOf(j4 - (it.longValue() * this.neqsfblt));
            }
        })).subscribe(new rmykpgbt(3, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.PkService$startPkTimeDown$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                Long it = l;
                PkService pkService = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = pkService.vmkneqpo;
                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean != null ? voiceRoomInfoBean.idynwqps() : null;
                if (voiceRoomPkInfoBeanIdynwqps != null) {
                    voiceRoomPkInfoBeanIdynwqps.vrdkhpbx(it);
                }
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                pkService.cmdkheqj = it.longValue();
                pkService.icdkqoxt.vmkneqpo(it);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new rmykpgbt(4, new irckwqgf.rmykpgbt<Throwable, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.PkService$startPkTimeDown$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Throwable th) {
                PkService pkService = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = pkService.vmkneqpo;
                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean != null ? voiceRoomInfoBean.idynwqps() : null;
                if (voiceRoomPkInfoBeanIdynwqps != null) {
                    voiceRoomPkInfoBeanIdynwqps.vrdkhpbx(0L);
                }
                pkService.cmdkheqj = 0L;
                pkService.icdkqoxt.vmkneqpo(0L);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new amdyhsgb.vmkneqpo() { // from class: com.voiceroom.services.rmkwqpsb
            @Override // amdyhsgb.vmkneqpo
            public final void run() {
                PkService this$0 = this.rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                VoiceRoomInfoBean voiceRoomInfoBean = this$0.vmkneqpo;
                VoiceRoomPkInfoBean voiceRoomPkInfoBeanIdynwqps = voiceRoomInfoBean != null ? voiceRoomInfoBean.idynwqps() : null;
                if (voiceRoomPkInfoBeanIdynwqps != null) {
                    voiceRoomPkInfoBeanIdynwqps.vrdkhpbx(0L);
                }
                this$0.cmdkheqj = 0L;
                this$0.icdkqoxt.vmkneqpo(0L);
                this$0.irdyhqob();
            }
        });
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
    }
}