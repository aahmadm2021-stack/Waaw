package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.SystemClock;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.BarrageTextAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import java.util.HashMap;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.ui.widget.DanmakuView;
import rykwsojt.vacwqgox;
import vrkhpjbx.rmdnweqx.ameqpsol;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBarrageFragment extends BaseFragment<vacwqgox> {
    public final ivramyku ikhwpfjl = new ivramyku(this);
    public cmnpsoju irdyhqob;
    public DanmakuContext vrmdykex;

    public static final class ameqpsol extends master.flame.danmaku.danmaku.model.android.cmnpsoju.vmkneqpo {
    }

    public static final class cmnpsoju extends ramdwqfl.vmkneqpo {
    }

    public static final class ivramyku implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.chat.vmkneqpo> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.chat.vmkneqpo rayksgxt;

        public ivramyku(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.chat.vmkneqpo, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.chat.vmkneqpo getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.chat.vmkneqpo vmkneqpoVar = this.rayksgxt;
            if (vmkneqpoVar != null) {
                return vmkneqpoVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.chat.vmkneqpo.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBarrageFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar2 = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar2.vrmdykex();
                    } else {
                        vmkneqpoVar2.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class rayksgxt implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public rayksgxt(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo implements vrkhpjbx.rmdnweqx.cmnpsoju {
        public vmkneqpo() {
        }

        @Override // vrkhpjbx.rmdnweqx.cmnpsoju
        public final void vmkneqpo() {
            VoiceRoomBarrageFragment.this.vrahqpbl().cmnpsoju.adhwqgfj();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_barrage, (ViewGroup) null, false);
        DanmakuView danmakuView = (DanmakuView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.dv_voice_room_barrage, constraintLayoutInflate);
        if (danmakuView != null) {
            return new vacwqgox(constraintLayoutInflate, danmakuView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.dv_voice_room_barrage)));
    }

    public final void onDestroy() {
        super.onDestroy();
        DanmakuView danmakuView = vrahqpbl().cmnpsoju;
        danmakuView.ikhwpfjl();
        synchronized (danmakuView.cdhnwfbx) {
        }
    }

    public void onPause() {
        super.onPause();
        DanmakuView danmakuView = vrahqpbl().cmnpsoju;
        if (danmakuView.adhwqgfj == null || !danmakuView.adhwqgfj.adhwqgfj) {
            return;
        }
        DanmakuView danmakuView2 = vrahqpbl().cmnpsoju;
        if (danmakuView2.adhwqgfj != null) {
            danmakuView2.adhwqgfj.removeCallbacks(danmakuView2.rcmdsgjl);
            vrkhpjbx.rmdnweqx rmdnweqxVar = danmakuView2.adhwqgfj;
            rmdnweqxVar.removeMessages(3);
            if (rmdnweqxVar.ivhgbltu) {
                rmdnweqxVar.rayksgxt(SystemClock.elapsedRealtime());
            }
            rmdnweqxVar.sendEmptyMessage(7);
        }
    }

    public void onResume() {
        super.onResume();
        DanmakuView danmakuView = vrahqpbl().cmnpsoju;
        if (danmakuView.adhwqgfj == null || !danmakuView.adhwqgfj.adhwqgfj) {
            return;
        }
        DanmakuView danmakuView2 = vrahqpbl().cmnpsoju;
        if (danmakuView2.adhwqgfj != null ? danmakuView2.adhwqgfj.rayksgxt : false) {
            DanmakuView danmakuView3 = vrahqpbl().cmnpsoju;
            if (danmakuView3.adhwqgfj != null && danmakuView3.adhwqgfj.adhwqgfj) {
                danmakuView3.ircmdwst = 0;
                danmakuView3.adhwqgfj.post(danmakuView3.rcmdsgjl);
            } else if (danmakuView3.adhwqgfj == null) {
                danmakuView3.ikhwpfjl();
                danmakuView3.adhwqgfj();
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((com.voiceroom.ui.viewmodel.chat.vmkneqpo) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new rayksgxt(new irckwqgf.rmykpgbt<BarrageTextAttachment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBarrageFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BarrageTextAttachment barrageTextAttachment) {
                vrkhpjbx.rmdnweqx rmdnweqxVar;
                vrkhpjbx.vrdkhpbx vrdkhpbxVar;
                icmykqjt.cmnpsoju cmnpsojuVar;
                BarrageTextAttachment barrageTextAttachment2 = barrageTextAttachment;
                DanmakuView danmakuView = VoiceRoomBarrageFragment.this.vrahqpbl().cmnpsoju;
                if (danmakuView.adhwqgfj != null && danmakuView.adhwqgfj.adhwqgfj) {
                    DanmakuContext danmakuContext = VoiceRoomBarrageFragment.this.vrmdykex;
                    acmkesxu.cmnpsoju cmnpsojuVarVmkneqpo = (danmakuContext == null || (cmnpsojuVar = danmakuContext.vrdkhpbx) == null) ? null : cmnpsojuVar.vmkneqpo(cmnpsojuVar.irdyhqob);
                    if (cmnpsojuVarVmkneqpo != null) {
                        com.voiceroom.bean.ameqpsol data = barrageTextAttachment2.getData();
                        cmnpsojuVarVmkneqpo.ameqpsol = rweobxtu.ameqpsol.irdyhqob("  ", data != null ? data.ameqpsol() : null, "   ");
                        cmnpsojuVarVmkneqpo.vrmdykex = 10;
                        cmnpsojuVarVmkneqpo.ikhwpfjl = 30.0f;
                        cmnpsojuVarVmkneqpo.rcmdsgjl = true;
                        cmnpsojuVarVmkneqpo.vmkneqpo = danmakuView.getCurrentTime();
                        cmnpsojuVarVmkneqpo.cmnpsoju = 0L;
                        cmnpsojuVarVmkneqpo.adhwqgfj = -1;
                        if (danmakuView.adhwqgfj != null && (vrdkhpbxVar = (rmdnweqxVar = danmakuView.adhwqgfj).cmdkheqj) != null) {
                            cmnpsojuVarVmkneqpo.ivhgbltu = rmdnweqxVar.vmkneqpo.rmykpgbt;
                            cmnpsojuVarVmkneqpo.myweqsfj = rmdnweqxVar.vrmdykex;
                            vrdkhpbxVar.cmnpsoju(cmnpsojuVarVmkneqpo);
                            rmdnweqxVar.obtainMessage(11).sendToTarget();
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vacwqgox vacwqgoxVarVrahqpbl = vrahqpbl();
        vacwqgoxVarVrahqpbl.cmnpsoju.setCallback(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        HashMap map = new HashMap();
        map.put(1, 4);
        HashMap map2 = new HashMap();
        Boolean bool = Boolean.TRUE;
        map2.put(1, bool);
        map2.put(5, bool);
        this.vrmdykex = new DanmakuContext();
        this.irdyhqob = new cmnpsoju();
        Display defaultDisplay = requireActivity().getWindowManager().getDefaultDisplay();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(defaultDisplay, "requireActivity().windowManager.defaultDisplay");
        int refreshRate = (int) (1000 / defaultDisplay.getRefreshRate());
        DanmakuContext danmakuContext = this.vrmdykex;
        if (danmakuContext != null) {
            danmakuContext.rayksgxt = refreshRate;
            if (danmakuContext.ikhwpfjl != 1.4f) {
                danmakuContext.ikhwpfjl = 1.4f;
                icmykqjt.cmnpsoju cmnpsojuVar = danmakuContext.vrdkhpbx;
                acmkesxu.ivramyku ivramykuVar = cmnpsojuVar.ikhwpfjl;
                if (ivramykuVar != null && cmnpsojuVar.vrmdykex != null) {
                    if (ivramykuVar.ivramyku != 1.4f) {
                        ivramykuVar.ivramyku = 1.4f;
                        ivramykuVar.adhwqgfj = (long) (ivramykuVar.rayksgxt * 1.4f);
                    }
                    cmnpsojuVar.cmnpsoju();
                }
                acmkesxu.adhwqgfj adhwqgfjVar = danmakuContext.rmykpgbt;
                adhwqgfjVar.vmkneqpo++;
                adhwqgfjVar.vmkneqpo();
                danmakuContext.vmkneqpo(DanmakuContext.DanmakuConfigTag.vryhnwqf, Float.valueOf(1.4f));
            }
            if (danmakuContext.ivramyku != 1.2f) {
                danmakuContext.ivramyku = 1.2f;
                master.flame.danmaku.danmaku.model.android.vmkneqpo vmkneqpoVar = danmakuContext.rmdnweqx;
                vmkneqpoVar.cmnpsoju.cmnpsoju();
                vmkneqpoVar.vmkneqpo.cmnpsoju.clear();
                master.flame.danmaku.danmaku.model.android.vmkneqpo.C٠١١٩vmkneqpo r4 = vmkneqpoVar.vmkneqpo;
                r4.getClass();
                r4.rmdnweqx = true;
                r4.cmdkheqj = 1.2f;
                acmkesxu.adhwqgfj adhwqgfjVar2 = danmakuContext.rmykpgbt;
                adhwqgfjVar2.vmkneqpo++;
                adhwqgfjVar2.vmkneqpo();
                danmakuContext.vmkneqpo(DanmakuContext.DanmakuConfigTag.cmdkheqj, Float.valueOf(1.2f));
            }
            danmakuContext.irdyhqob = true;
            danmakuContext.cmnpsoju("1018_Filter", map);
            danmakuContext.rmykpgbt.ameqpsol++;
            danmakuContext.vmkneqpo(DanmakuContext.DanmakuConfigTag.rachnptu, map);
            danmakuContext.cmdkheqj = true;
            danmakuContext.cmnpsoju("1019_Filter", map2);
            danmakuContext.rmykpgbt.ameqpsol++;
            danmakuContext.vmkneqpo(DanmakuContext.DanmakuConfigTag.ircmdwst, map2);
            ramyqsol.vmkneqpo vmkneqpoVar2 = new ramyqsol.vmkneqpo();
            new ameqpsol();
            master.flame.danmaku.danmaku.model.android.vmkneqpo vmkneqpoVar3 = danmakuContext.rmdnweqx;
            if (vmkneqpoVar2 != vmkneqpoVar3.cmnpsoju) {
                vmkneqpoVar3.cmnpsoju = vmkneqpoVar2;
            }
            if (danmakuContext.adhwqgfj != 40) {
                danmakuContext.adhwqgfj = 40;
                vmkneqpoVar3.vmkneqpo.rmykpgbt = 40;
                acmkesxu.adhwqgfj adhwqgfjVar3 = danmakuContext.rmykpgbt;
                adhwqgfjVar3.ameqpsol++;
                adhwqgfjVar3.vmkneqpo();
                danmakuContext.vmkneqpo(DanmakuContext.DanmakuConfigTag.myweqsfj, 40);
            }
        }
        DanmakuView danmakuView = vrahqpbl().cmnpsoju;
        cmnpsoju cmnpsojuVar2 = this.irdyhqob;
        DanmakuContext danmakuContext2 = this.vrmdykex;
        danmakuView.ivramyku();
        danmakuView.adhwqgfj.vmkneqpo = danmakuContext2;
        vrkhpjbx.rmdnweqx rmdnweqxVar = danmakuView.adhwqgfj;
        rmdnweqxVar.irdyhqob = cmnpsojuVar2;
        acmkesxu.rayksgxt rayksgxtVar = cmnpsojuVar2.vmkneqpo;
        if (rayksgxtVar != null) {
            rmdnweqxVar.vrmdykex = rayksgxtVar;
        }
        danmakuView.adhwqgfj.ikhwpfjl = danmakuView.rayksgxt;
        vrkhpjbx.rmdnweqx rmdnweqxVar2 = danmakuView.adhwqgfj;
        rmdnweqxVar2.adhwqgfj = false;
        rmdnweqxVar2.vmkneqpo.getClass();
        rmdnweqxVar2.cmnpsoju = rmdnweqxVar2.new ameqpsol();
        rmdnweqxVar2.cdhnwfbx = false;
        rmdnweqxVar2.sendEmptyMessage(5);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}