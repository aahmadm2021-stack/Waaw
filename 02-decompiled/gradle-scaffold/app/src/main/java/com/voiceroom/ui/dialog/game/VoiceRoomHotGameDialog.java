package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.event.eventData.PayStateEven;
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
import mhneqsgj.imynwpfb;
import mhneqsgj.rcwepsjb;
import org.greenrobot.eventbus.ThreadMode;
import rykwsojt.vdykwoxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomHotGameDialog extends BaseDialogFragment<vdykwoxt> {
    public final ViewModelLazy adhwqgfj;
    public final cmnpsoju cmdkheqj;
    public mhneqsgj.irdyhqob ikhwpfjl;
    public final vmkneqpo irdyhqob;
    public String ivramyku;
    public final String rayksgxt = "hotgame游戏";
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
    }

    public VoiceRoomHotGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog$special$$inlined$viewModels$default$2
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
        this.cmdkheqj = new cmnpsoju("hotgame游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((vdykwoxt) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((vdykwoxt) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((vdykwoxt) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.ivramyku, ((GameViewModel) fragment.adhwqgfj.getValue()).irdyhqob());
                } else {
                    ((vdykwoxt) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomHotGameDialog voiceRoomHotGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomHotGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((vdykwoxt) ((BaseDialogFragment) voiceRoomHotGameDialog).mBinding).rayksgxt;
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
        ((vdykwoxt) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 21));
        vdykwoxt vdykwoxtVar = (vdykwoxt) ((BaseDialogFragment) this).mBinding;
        vdykwoxtVar.adhwqgfj.rayksgxt(vdykwoxtVar.cmnpsoju);
        ((vdykwoxt) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomHotGameDialog voiceRoomHotGameDialog = VoiceRoomHotGameDialog.this;
                    if (!str.equals(voiceRoomHotGameDialog.ivramyku)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomHotGameDialog.isAdded() && !voiceRoomHotGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomHotGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomHotGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vdykwoxt) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.ivramyku);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 4));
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
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_hot_game, viewGroup, false);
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
                                return new vdykwoxt(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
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
        mhneqsgj.irdyhqob irdyhqobVar = this.ikhwpfjl;
        if (irdyhqobVar != null) {
            irdyhqobVar.destroy();
        }
    }

    @JavascriptInterface
    public final void quit() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new adhwqgfj(this, 1));
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        mhneqsgj.irdyhqob irdyhqobVar = this.ikhwpfjl;
        if (irdyhqobVar != null) {
            irdyhqobVar.post(new adhwqgfj(this, 2));
        }
    }

    @JavascriptInterface
    public final void recharge() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new adhwqgfj(this, 0));
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        GameViewModel gameViewModel = (GameViewModel) viewModelLazy.getValue();
        gameViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((vdykwoxt) ((BaseDialogFragment) VoiceRoomHotGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel2 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((vdykwoxt) ((BaseDialogFragment) VoiceRoomHotGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel3 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel3.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomHotGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.vmkneqpo vmkneqpoVar) throws NullPointerException {
                rcwepsjb rcwepsjbVar;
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
                mhneqsgj.adhwqgfj adhwqgfjVar8;
                mhneqsgj.adhwqgfj adhwqgfjVar9;
                Integer numIvramyku;
                Integer numRayksgxt;
                GameViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.vmkneqpo.cmnpsoju;
                VoiceRoomHotGameDialog voiceRoomHotGameDialog = VoiceRoomHotGameDialog.this;
                if (z) {
                    voiceRoomHotGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomHotGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    VoiceRoomHotGameDialog.iadhwegf(voiceRoomHotGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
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
                    FrameLayout frameLayout2 = ((vdykwoxt) ((BaseDialogFragment) voiceRoomHotGameDialog).mBinding).cmnpsoju;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = i;
                    frameLayout2.setLayoutParams(layoutParams);
                    ((vdykwoxt) ((BaseDialogFragment) voiceRoomHotGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomHotGameDialog.getActivity());
                    voiceRoomHotGameDialog.ikhwpfjl = irdyhqobVar2;
                    irdyhqobVar2.setBackgroundColor(0);
                    mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomHotGameDialog.ikhwpfjl;
                    if (irdyhqobVar3 != null) {
                        irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                    }
                    AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomHotGameDialog).vmkneqpo(((vdykwoxt) ((BaseDialogFragment) voiceRoomHotGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                    mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomHotGameDialog.ikhwpfjl;
                    AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                    vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                    vmkneqpoVar2.ivramyku = voiceRoomHotGameDialog.irdyhqob;
                    cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomHotGameDialog.getActivity()));
                    vmkneqpoVar2.rayksgxt = voiceRoomHotGameDialog.cmdkheqj;
                    AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                    voiceRoomHotGameDialog.vrmdykex = agentWeb;
                    mhneqsgj.adhwqgfj adhwqgfjVar10 = agentWeb.ameqpsol;
                    WebSettings webSettings = adhwqgfjVar10 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo : null;
                    if (webSettings != null) {
                        webSettings.setJavaScriptEnabled(true);
                    }
                    AgentWeb agentWeb2 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar9 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
                    if (webSettings2 != null) {
                        webSettings2.setAllowFileAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb3 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar8 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                    if (webSettings3 != null) {
                        webSettings3.setAllowUniversalAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb4 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar7 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                    if (webSettings4 != null) {
                        webSettings4.setUseWideViewPort(true);
                    }
                    AgentWeb agentWeb5 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar6 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                    if (webSettings5 != null) {
                        webSettings5.setDomStorageEnabled(true);
                    }
                    AgentWeb agentWeb6 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar5 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                    if (webSettings6 != null) {
                        webSettings6.setAllowFileAccess(true);
                    }
                    AgentWeb agentWeb7 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar4 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                    if (webSettings7 != null) {
                        webSettings7.setDefaultTextEncodingName("UTF-8");
                    }
                    AgentWeb agentWeb8 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar3 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                    if (webSettings8 != null) {
                        webSettings8.setMixedContentMode(0);
                    }
                    AgentWeb agentWeb9 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar2 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                    if (webSettings9 != null) {
                        webSettings9.setCacheMode(-1);
                    }
                    AgentWeb agentWeb10 = voiceRoomHotGameDialog.vrmdykex;
                    WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                    if (webSettings10 != null) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        webSettings10.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
                    }
                    AgentWeb agentWeb11 = voiceRoomHotGameDialog.vrmdykex;
                    if (agentWeb11 != null) {
                        agentWeb11.cmnpsoju();
                    }
                    AgentWeb agentWeb12 = voiceRoomHotGameDialog.vrmdykex;
                    if (agentWeb12 != null && (ikhwpfjlVar = agentWeb12.rcmdsgjl) != null) {
                        ikhwpfjlVar.cmnpsoju(voiceRoomHotGameDialog, "JsBridge");
                    }
                    AgentWeb agentWeb13 = voiceRoomHotGameDialog.vrmdykex;
                    if (agentWeb13 != null && (imynwpfbVar = agentWeb13.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                        frameLayout.setBackgroundColor(0);
                    }
                    AgentWeb agentWeb14 = voiceRoomHotGameDialog.vrmdykex;
                    if (agentWeb14 != null && (rcwepsjbVar = agentWeb14.rmykpgbt) != null) {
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

        public /* synthetic */ class C٠٠٥١vmkneqpo {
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
                int i = messageLevel2 == null ? -1 : C٠٠٥١vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomHotGameDialog voiceRoomHotGameDialog = VoiceRoomHotGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomHotGameDialog.rayksgxt, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomHotGameDialog.rayksgxt, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomHotGameDialog.rayksgxt, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}