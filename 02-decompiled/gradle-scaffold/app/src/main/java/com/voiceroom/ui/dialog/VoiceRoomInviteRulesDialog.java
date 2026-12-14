package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.rweobxtu;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.google.gson.Gson;
import com.just.agentweb.AgentWeb;
import com.voiceroom.ui.viewmodel.VoiceRoomInviteViewModel;
import mhneqsgj.imykhjxu;
import mhneqsgj.imynwpfb;
import mhneqsgj.ivcywqou;
import mhneqsgj.rcwepsjb;
import rcmqpgjt.rhneqgoj;
import rcmqpgjt.vknwsglu;
import rykwsojt.ivdykwfb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public class VoiceRoomInviteRulesDialog extends BaseDialogFragment<ivdykwfb> {
    public AgentWeb adhwqgfj;
    public imykhjxu ikhwpfjl;
    public mhneqsgj.irdyhqob ivramyku;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomInviteViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomInviteRulesDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomInviteRulesDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final String vrmdykex = "android";
    public final String irdyhqob = "VoiceRoomInviteRulesDialog";
    public final vmkneqpo cmdkheqj = new vmkneqpo();
    public final cmnpsoju rmdnweqx = new cmnpsoju();

    public final void bindData() {
        rcwepsjb rcwepsjbVar;
        rhneqgoj rhneqgojVar;
        imynwpfb imynwpfbVar;
        FrameLayout frameLayout;
        com.just.agentweb.ikhwpfjl ikhwpfjlVar;
        mhneqsgj.adhwqgfj adhwqgfjVar;
        mhneqsgj.adhwqgfj adhwqgfjVar2;
        mhneqsgj.adhwqgfj adhwqgfjVar3;
        mhneqsgj.adhwqgfj adhwqgfjVar4;
        mhneqsgj.adhwqgfj adhwqgfjVar5;
        mhneqsgj.adhwqgfj adhwqgfjVar6;
        mhneqsgj.adhwqgfj adhwqgfjVar7;
        mhneqsgj.irdyhqob irdyhqobVar = new mhneqsgj.irdyhqob(getActivity());
        this.ivramyku = irdyhqobVar;
        irdyhqobVar.setBackgroundColor(0);
        mhneqsgj.irdyhqob irdyhqobVar2 = this.ivramyku;
        if (irdyhqobVar2 != null) {
            irdyhqobVar2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(this).vmkneqpo(((ivdykwfb) ((BaseDialogFragment) this).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, -1)).vmkneqpo();
        mhneqsgj.irdyhqob irdyhqobVar3 = this.ivramyku;
        AgentWeb.vmkneqpo vmkneqpoVar = cmnpsojuVarVmkneqpo.vmkneqpo;
        vmkneqpoVar.adhwqgfj = irdyhqobVar3;
        vmkneqpoVar.ivramyku = this.cmdkheqj;
        vmkneqpoVar.rayksgxt = this.rmdnweqx;
        AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
        this.adhwqgfj = agentWeb;
        mhneqsgj.adhwqgfj adhwqgfjVar8 = agentWeb.ameqpsol;
        String strAdhwqgfj = null;
        WebSettings webSettings = adhwqgfjVar8 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo : null;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(true);
        }
        AgentWeb agentWeb2 = this.adhwqgfj;
        WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar7 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
        if (webSettings2 != null) {
            webSettings2.setAllowFileAccessFromFileURLs(true);
        }
        AgentWeb agentWeb3 = this.adhwqgfj;
        WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar6 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
        if (webSettings3 != null) {
            webSettings3.setAllowUniversalAccessFromFileURLs(true);
        }
        AgentWeb agentWeb4 = this.adhwqgfj;
        WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar5 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
        if (webSettings4 != null) {
            webSettings4.setUseWideViewPort(true);
        }
        AgentWeb agentWeb5 = this.adhwqgfj;
        WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar4 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
        if (webSettings5 != null) {
            webSettings5.setDomStorageEnabled(true);
        }
        AgentWeb agentWeb6 = this.adhwqgfj;
        WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar3 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
        if (webSettings6 != null) {
            webSettings6.setAllowFileAccess(true);
        }
        AgentWeb agentWeb7 = this.adhwqgfj;
        WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar2 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
        if (webSettings7 != null) {
            webSettings7.setDefaultTextEncodingName("UTF-8");
        }
        AgentWeb agentWeb8 = this.adhwqgfj;
        WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
        if (webSettings8 != null) {
            webSettings8.setMixedContentMode(0);
        }
        AgentWeb agentWeb9 = this.adhwqgfj;
        this.ikhwpfjl = agentWeb9 != null ? agentWeb9.cmnpsoju() : null;
        AgentWeb agentWeb10 = this.adhwqgfj;
        if (agentWeb10 != null && (ikhwpfjlVar = agentWeb10.rcmdsgjl) != null) {
            ikhwpfjlVar.cmnpsoju(this, this.vrmdykex);
        }
        AgentWeb agentWeb11 = this.adhwqgfj;
        if (agentWeb11 != null && (imynwpfbVar = agentWeb11.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
            frameLayout.setBackgroundColor(0);
        }
        AgentWeb agentWeb12 = this.adhwqgfj;
        if (agentWeb12 != null && (rcwepsjbVar = agentWeb12.rmykpgbt) != null) {
            rweobxtu<rhneqgoj> rweobxtuVar = ((VoiceRoomInviteViewModel) this.rayksgxt.getValue()).ivramyku;
            if (rweobxtuVar != null && (rhneqgojVar = (rhneqgoj) rweobxtuVar.rayksgxt()) != null) {
                strAdhwqgfj = rhneqgojVar.adhwqgfj();
            }
            rcwepsjbVar.vmkneqpo(strAdhwqgfj);
        }
        ((ivdykwfb) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new vrmdykex(this, 4));
    }

    public final int getGravity() {
        return 80;
    }

    @JavascriptInterface
    public final void getLangCode() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.voiceroom.ui.dialog.vryhnwqf
            public final void run() {
                VoiceRoomInviteRulesDialog voiceRoomInviteRulesDialog = this.rayksgxt;
                mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
                String string = new Gson().toJson(new vknwsglu(mdhnqpfx.cmnpsoju.vmkneqpo.ivramyku())).toString();
                com.blankj.utilcode.util.vrmdykex.ikhwpfjl(new Object[]{voiceRoomInviteRulesDialog.irdyhqob, acdywgoj.rayksgxt.rmykpgbt("callJsmethod=getLangCode  pairs=", string)});
                mhneqsgj.ihpsofjb ihpsofjbVar = voiceRoomInviteRulesDialog.ikhwpfjl;
                if (ihpsofjbVar != null) {
                    ihpsofjbVar.cmnpsoju("getLangCode", new String[]{string});
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_invite_rules_dialog, viewGroup, false);
        int i = R.id.fl_voice_room_invite_rules;
        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_invite_rules, constraintLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            i = R.id.tv_voice_room_invite_rules;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_rules, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new ivdykwfb(constraintLayoutInflate, frameLayoutIcdkqoxt, textViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public static final class vmkneqpo extends mhneqsgj.cmhnepox {
        public final void onProgressChanged(WebView webView, int i) {
        }
    }

    public static final class cmnpsoju extends ivcywqou {
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        }
    }
}