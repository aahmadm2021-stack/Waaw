package com.voiceroom.ui.fragment.voiceroomTopBar;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.ikhwpfjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.RoomRankingChangeAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment;
import com.youth.banner.Banner;
import dkwegfbl.vmkneqpo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rdynqpgu.vrmdykex;
import rykwsojt.amdkgftu;
import rykwsojt.vryhnwqf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTopBarOrdinaryFragment extends BaseFragment<vryhnwqf> {
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final int irdyhqob;
    public final TextPaint vrmdykex;

    public static final class ameqpsol implements rayksgxt<vamwegfx.cmnpsoju> {
        public final /* synthetic */ Fragment ivramyku;
        public vamwegfx.cmnpsoju rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [dkwegfbl.vmkneqpo, vamwegfx.cmnpsoju] */
        @Override // kotlin.rayksgxt
        public final vamwegfx.cmnpsoju getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            vamwegfx.cmnpsoju cmnpsojuVar = this.rayksgxt;
            if (cmnpsojuVar != null) {
                return cmnpsojuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(vamwegfx.cmnpsoju.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarOrdinaryFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                    vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar3 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar3);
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

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends rdynqpgu.vmkneqpo<String, amdkgftu> {
        public final vrmdykex ameqpsol(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_view_room_rank_data, viewGroup, false);
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_rank, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new vrmdykex(new amdkgftu(constraintLayoutInflate, textViewIcdkqoxt));
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.tv_rank)));
        }

        public final void onBindView(Object obj, Object obj2, int i, int i2) {
            amdkgftu amdkgftuVar;
            vrmdykex vrmdykexVar = (vrmdykex) obj;
            String str = (String) obj2;
            TextView textView = (vrmdykexVar == null || (amdkgftuVar = (amdkgftu) vrmdykexVar.vmkneqpo) == null) ? null : amdkgftuVar.cmnpsoju;
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }
    }

    public VoiceRoomTopBarOrdinaryFragment() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ikhwpfjl.vmkneqpo(12.0f));
        this.vrmdykex = textPaint;
        this.irdyhqob = ikhwpfjl.vmkneqpo(8.0f);
    }

    public static final void ircdkpjt(VoiceRoomTopBarOrdinaryFragment voiceRoomTopBarOrdinaryFragment, int i, String str) {
        ArrayList arrayList = new ArrayList();
        if (1 <= i && i < 51) {
            arrayList.add("No." + i);
        }
        arrayList.add(str);
        int iVmkneqpo = ikhwpfjl.vmkneqpo(39.0f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iVmkneqpo = Math.max(iVmkneqpo, (int) voiceRoomTopBarOrdinaryFragment.vrmdykex.measureText((String) it.next()));
        }
        Banner banner = voiceRoomTopBarOrdinaryFragment.vrahqpbl().cmnpsoju;
        banner.getLayoutParams().width = iVmkneqpo + voiceRoomTopBarOrdinaryFragment.irdyhqob;
        banner.setLayoutParams(banner.getLayoutParams());
        voiceRoomTopBarOrdinaryFragment.vrahqpbl().cmnpsoju.setDatas(arrayList);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voice_room_fragment_top_bar_ordinarl, (ViewGroup) null, false);
        int i = R.id.banner_ranking;
        Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.banner_ranking, constraintLayoutInflate);
        if (bannerIcdkqoxt != null) {
            i = R.id.iv_ranking_list;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_list, constraintLayoutInflate) != null) {
                i = R.id.iv_ranking_list_fg;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_list_fg, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    return new vryhnwqf(constraintLayoutInflate, bannerIcdkqoxt, viewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ameqpsol ameqpsolVar = this.ikhwpfjl;
        ((vamwegfx.cmnpsoju) ameqpsolVar.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<RoomRankingChangeAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarOrdinaryFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(RoomRankingChangeAttachment.vmkneqpo vmkneqpoVar) {
                RoomRankingChangeAttachment.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null) {
                    Integer numCmnpsoju = vmkneqpoVar2.cmnpsoju();
                    int iIntValue = numCmnpsoju != null ? numCmnpsoju.intValue() : Integer.MAX_VALUE;
                    String strVmkneqpo = vmkneqpoVar2.vmkneqpo();
                    if (strVmkneqpo == null) {
                        strVmkneqpo = "0";
                    }
                    VoiceRoomTopBarOrdinaryFragment.ircdkpjt(this.rayksgxt, iIntValue, strVmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vamwegfx.cmnpsoju) ameqpsolVar.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarOrdinaryFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                if (voiceRoomInfoBean2 != null) {
                    Integer numRkepsjbu = voiceRoomInfoBean2.rkepsjbu();
                    int iIntValue = numRkepsjbu != null ? numRkepsjbu.intValue() : Integer.MAX_VALUE;
                    String strIhpsofjb = voiceRoomInfoBean2.ihpsofjb();
                    if (strIhpsofjb == null) {
                        strIhpsofjb = "0";
                    }
                    VoiceRoomTopBarOrdinaryFragment.ircdkpjt(this.rayksgxt, iIntValue, strIhpsofjb);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarOrdinaryFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomTopBarOrdinaryFragment voiceRoomTopBarOrdinaryFragment = this.rayksgxt;
                voiceRoomTopBarOrdinaryFragment.getClass();
                new VoiceRoomRankingDialogFragment().show(voiceRoomTopBarOrdinaryFragment.getParentFragmentManager(), "VoiceRoomRankingDialogFragment");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vryhnwqf vryhnwqfVarVrahqpbl = vrahqpbl();
        vryhnwqfVarVrahqpbl.cmnpsoju.setAdapter(new vmkneqpo()).setOrientation(1).addBannerLifecycleObserver(this);
    }
}