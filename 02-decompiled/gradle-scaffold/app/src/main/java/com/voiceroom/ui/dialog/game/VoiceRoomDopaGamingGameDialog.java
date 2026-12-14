package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.GameWinGoldAmountView;
import com.example.common.widget.GameWinGoldBubbleView;
import com.just.agentweb.AgentWeb;
import com.voiceroom.ui.viewmodel.game.GameViewModel;
import com.voiceroom.widgets.GameRankEntryView;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import kotlin.text.rcmdsgjl;
import mhneqsgj.imynwpfb;
import mhneqsgj.rcwepsjb;
import rykwsojt.dynepgxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomDopaGamingGameDialog extends BaseDialogFragment<dynepgxu> {
    public final ViewModelLazy adhwqgfj;
    public final cmnpsoju cmdkheqj;
    public mhneqsgj.irdyhqob ikhwpfjl;
    public final vmkneqpo irdyhqob;
    public String ivramyku;
    public final String rayksgxt = "dopa游戏";
    public AgentWeb vrmdykex;

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class cmnpsoju extends com.voiceroom.ui.dialog.game.cmnpsoju {
        public cmnpsoju(VoiceRoomDopaGamingGameDialog$mWebViewClient$2 voiceRoomDopaGamingGameDialog$mWebViewClient$2) {
            super("dopa游戏", voiceRoomDopaGamingGameDialog$mWebViewClient$2);
        }

        @Override // com.voiceroom.ui.dialog.game.cmnpsoju
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (str == null || rcmdsgjl.rcmdsgjl(str, "lobbyUrl", false) || !rachnptu.cmdkheqj(str, "redirect", false)) {
                return;
            }
            VoiceRoomDopaGamingGameDialog voiceRoomDopaGamingGameDialog = VoiceRoomDopaGamingGameDialog.this;
            AgentWeb agentWeb = voiceRoomDopaGamingGameDialog.vrmdykex;
            if (agentWeb != null) {
                agentWeb.vmkneqpo();
            }
            voiceRoomDopaGamingGameDialog.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog$mWebViewClient$2] */
    public VoiceRoomDopaGamingGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new vmkneqpo();
        this.cmdkheqj = new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((dynepgxu) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((dynepgxu) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((dynepgxu) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.ivramyku, ((GameViewModel) fragment.adhwqgfj.getValue()).irdyhqob());
                } else {
                    ((dynepgxu) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomDopaGamingGameDialog voiceRoomDopaGamingGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomDopaGamingGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((dynepgxu) ((BaseDialogFragment) voiceRoomDopaGamingGameDialog).mBinding).rayksgxt;
        ViewGroup.MarginLayoutParams layoutParams = gameRankEntryView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        if (num != null && num.intValue() != 0) {
            marginLayoutParams.rightMargin = dyhnwblt.cmnpsoju.vmkneqpo(num.intValue() * f);
        }
        if (num2 != null && num2.intValue() != 0) {
            marginLayoutParams.topMargin = dyhnwblt.cmnpsoju.vmkneqpo(num2.intValue() * f);
        }
        gameRankEntryView.setLayoutParams(marginLayoutParams);
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((dynepgxu) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 18));
        dynepgxu dynepgxuVar = (dynepgxu) ((BaseDialogFragment) this).mBinding;
        dynepgxuVar.adhwqgfj.rayksgxt(dynepgxuVar.cmnpsoju);
        ((dynepgxu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomDopaGamingGameDialog voiceRoomDopaGamingGameDialog = VoiceRoomDopaGamingGameDialog.this;
                    if (!str.equals(voiceRoomDopaGamingGameDialog.ivramyku)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomDopaGamingGameDialog.isAdded() && !voiceRoomDopaGamingGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomDopaGamingGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomDopaGamingGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((dynepgxu) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.ivramyku);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 1));
        }
        ((GameViewModel) this.adhwqgfj.getValue()).ivramyku(this.ivramyku);
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_dopa_gaming, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, frameLayoutInflate) != null) {
            i = R.id.flWebViewGameV2;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flWebViewGameV2, frameLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.gameContent;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gameContent, frameLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.game_rank_entry;
                    GameRankEntryView gameRankEntryViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.game_rank_entry, frameLayoutInflate);
                    if (gameRankEntryViewIcdkqoxt != null) {
                        i = R.id.gameWinGoldAmount;
                        GameWinGoldAmountView gameWinGoldAmountViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gameWinGoldAmount, frameLayoutInflate);
                        if (gameWinGoldAmountViewIcdkqoxt != null) {
                            i = R.id.gameWinGoldBubble;
                            GameWinGoldBubbleView gameWinGoldBubbleViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gameWinGoldBubble, frameLayoutInflate);
                            if (gameWinGoldBubbleViewIcdkqoxt != null) {
                                return new dynepgxu(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        AgentWeb agentWeb = this.vrmdykex;
        if (agentWeb != null) {
            agentWeb.vmkneqpo();
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        GameViewModel gameViewModel = (GameViewModel) viewModelLazy.getValue();
        gameViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((dynepgxu) ((BaseDialogFragment) VoiceRoomDopaGamingGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel2 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((dynepgxu) ((BaseDialogFragment) VoiceRoomDopaGamingGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel3 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel3.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomDopaGamingGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.vmkneqpo vmkneqpoVar) throws NullPointerException {
                rcwepsjb rcwepsjbVar;
                imynwpfb imynwpfbVar;
                FrameLayout frameLayout;
                mhneqsgj.adhwqgfj adhwqgfjVar;
                mhneqsgj.adhwqgfj adhwqgfjVar2;
                mhneqsgj.adhwqgfj adhwqgfjVar3;
                mhneqsgj.adhwqgfj adhwqgfjVar4;
                mhneqsgj.adhwqgfj adhwqgfjVar5;
                mhneqsgj.adhwqgfj adhwqgfjVar6;
                mhneqsgj.adhwqgfj adhwqgfjVar7;
                mhneqsgj.adhwqgfj adhwqgfjVar8;
                mhneqsgj.adhwqgfj adhwqgfjVar9;
                Integer numIvramyku;
                Integer numRayksgxt;
                GameViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.vmkneqpo.cmnpsoju;
                VoiceRoomDopaGamingGameDialog voiceRoomDopaGamingGameDialog = VoiceRoomDopaGamingGameDialog.this;
                if (z) {
                    voiceRoomDopaGamingGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomDopaGamingGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    VoiceRoomDopaGamingGameDialog.iadhwegf(voiceRoomDopaGamingGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
                    int iAmeqpsol = com.example.common.utils.ikhwpfjl.ameqpsol();
                    int iIntValue = (irdyhqobVar == null || (numRayksgxt = irdyhqobVar.rayksgxt()) == null) ? 1 : numRayksgxt.intValue();
                    int iIntValue2 = (irdyhqobVar == null || (numIvramyku = irdyhqobVar.ivramyku()) == null) ? 1 : numIvramyku.intValue();
                    if (iIntValue == 0) {
                        iIntValue = 1;
                    }
                    if (iIntValue2 == 0) {
                        iIntValue2 = 1;
                    }
                    int i = (iAmeqpsol * iIntValue) / iIntValue2;
                    FrameLayout frameLayout2 = ((dynepgxu) ((BaseDialogFragment) voiceRoomDopaGamingGameDialog).mBinding).cmnpsoju;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = i;
                    frameLayout2.setLayoutParams(layoutParams);
                    ((dynepgxu) ((BaseDialogFragment) voiceRoomDopaGamingGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomDopaGamingGameDialog.getActivity());
                    voiceRoomDopaGamingGameDialog.ikhwpfjl = irdyhqobVar2;
                    irdyhqobVar2.setBackgroundColor(0);
                    mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomDopaGamingGameDialog.ikhwpfjl;
                    if (irdyhqobVar3 != null) {
                        irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                    }
                    AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomDopaGamingGameDialog).vmkneqpo(((dynepgxu) ((BaseDialogFragment) voiceRoomDopaGamingGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                    mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomDopaGamingGameDialog.ikhwpfjl;
                    AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                    vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                    vmkneqpoVar2.ivramyku = voiceRoomDopaGamingGameDialog.irdyhqob;
                    cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomDopaGamingGameDialog.getActivity()));
                    vmkneqpoVar2.rayksgxt = voiceRoomDopaGamingGameDialog.cmdkheqj;
                    AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                    voiceRoomDopaGamingGameDialog.vrmdykex = agentWeb;
                    mhneqsgj.adhwqgfj adhwqgfjVar10 = agentWeb.ameqpsol;
                    WebSettings webSettings = adhwqgfjVar10 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo : null;
                    if (webSettings != null) {
                        webSettings.setJavaScriptEnabled(true);
                    }
                    AgentWeb agentWeb2 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar9 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
                    if (webSettings2 != null) {
                        webSettings2.setAllowFileAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb3 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar8 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                    if (webSettings3 != null) {
                        webSettings3.setAllowUniversalAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb4 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar7 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                    if (webSettings4 != null) {
                        webSettings4.setUseWideViewPort(true);
                    }
                    AgentWeb agentWeb5 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar6 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                    if (webSettings5 != null) {
                        webSettings5.setDomStorageEnabled(true);
                    }
                    AgentWeb agentWeb6 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar5 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                    if (webSettings6 != null) {
                        webSettings6.setAllowFileAccess(true);
                    }
                    AgentWeb agentWeb7 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar4 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                    if (webSettings7 != null) {
                        webSettings7.setDefaultTextEncodingName("UTF-8");
                    }
                    AgentWeb agentWeb8 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar3 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                    if (webSettings8 != null) {
                        webSettings8.setMixedContentMode(0);
                    }
                    AgentWeb agentWeb9 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar2 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                    if (webSettings9 != null) {
                        webSettings9.setCacheMode(-1);
                    }
                    AgentWeb agentWeb10 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                    if (webSettings10 != null) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        webSettings10.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
                    }
                    AgentWeb agentWeb11 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    if (agentWeb11 != null) {
                        agentWeb11.cmnpsoju();
                    }
                    AgentWeb agentWeb12 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    if (agentWeb12 != null && (imynwpfbVar = agentWeb12.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                        frameLayout.setBackgroundColor(0);
                    }
                    AgentWeb agentWeb13 = voiceRoomDopaGamingGameDialog.vrmdykex;
                    if (agentWeb13 != null && (rcwepsjbVar = agentWeb13.rmykpgbt) != null) {
                        rcwepsjbVar.vmkneqpo(irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public static final class vmkneqpo extends mhneqsgj.cmhnepox {

        public /* synthetic */ class C٠٠٤٩vmkneqpo {
            public static final /* synthetic */ int[] vmkneqpo;

            static {
                int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
                try {
                    iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                vmkneqpo = iArr;
            }
        }

        public vmkneqpo() {
        }

        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage != null) {
                ConsoleMessage.MessageLevel messageLevel = consoleMessage.messageLevel();
                String strMessage = consoleMessage.message();
                String strSourceId = consoleMessage.sourceId();
                int iLineNumber = consoleMessage.lineNumber();
                StringBuilder sb = new StringBuilder("H5控制台 [");
                sb.append(messageLevel);
                sb.append("] ");
                sb.append(strMessage);
                sb.append("，来源=");
                String strRcmdsgjl = acdywgoj.rayksgxt.rcmdsgjl(sb, strSourceId, ":", iLineNumber);
                ConsoleMessage.MessageLevel messageLevel2 = consoleMessage.messageLevel();
                int i = messageLevel2 == null ? -1 : C٠٠٤٩vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomDopaGamingGameDialog voiceRoomDopaGamingGameDialog = VoiceRoomDopaGamingGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomDopaGamingGameDialog.rayksgxt, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomDopaGamingGameDialog.rayksgxt, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomDopaGamingGameDialog.rayksgxt, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}