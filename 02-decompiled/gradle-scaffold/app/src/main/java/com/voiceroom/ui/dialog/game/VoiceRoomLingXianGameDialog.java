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
import rykwsojt.mynwsgxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomLingXianGameDialog extends BaseDialogFragment<mynwsgxu> {
    public final ViewModelLazy adhwqgfj;
    public final cmnpsoju cmdkheqj;
    public mhneqsgj.irdyhqob ikhwpfjl;
    public final vmkneqpo irdyhqob;
    public String ivramyku;
    public final String rayksgxt = "lingxian游戏";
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

    public VoiceRoomLingXianGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog$special$$inlined$viewModels$default$2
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
        this.cmdkheqj = new cmnpsoju("lingxian游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((mynwsgxu) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((mynwsgxu) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((mynwsgxu) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.ivramyku, ((GameViewModel) fragment.adhwqgfj.getValue()).irdyhqob());
                } else {
                    ((mynwsgxu) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomLingXianGameDialog voiceRoomLingXianGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomLingXianGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((mynwsgxu) ((BaseDialogFragment) voiceRoomLingXianGameDialog).mBinding).rayksgxt;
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
        ((mynwsgxu) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 23));
        mynwsgxu mynwsgxuVar = (mynwsgxu) ((BaseDialogFragment) this).mBinding;
        mynwsgxuVar.adhwqgfj.rayksgxt(mynwsgxuVar.cmnpsoju);
        ((mynwsgxu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomLingXianGameDialog voiceRoomLingXianGameDialog = VoiceRoomLingXianGameDialog.this;
                    if (!str.equals(voiceRoomLingXianGameDialog.ivramyku)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomLingXianGameDialog.isAdded() && !voiceRoomLingXianGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomLingXianGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomLingXianGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((mynwsgxu) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.ivramyku);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 6));
        }
        ((GameViewModel) this.adhwqgfj.getValue()).ivramyku(this.ivramyku);
    }

    @JavascriptInterface
    public final void closeGame() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new vrmdykex(this, 0));
        }
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_lingxian, viewGroup, false);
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
                                return new mynwsgxu(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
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
    public final void pay() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new vrmdykex(this, 1));
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        mhneqsgj.irdyhqob irdyhqobVar = this.ikhwpfjl;
        if (irdyhqobVar != null) {
            irdyhqobVar.post(new vrmdykex(this, 2));
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        GameViewModel gameViewModel = (GameViewModel) viewModelLazy.getValue();
        gameViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((mynwsgxu) ((BaseDialogFragment) VoiceRoomLingXianGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel2 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((mynwsgxu) ((BaseDialogFragment) VoiceRoomLingXianGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel3 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel3.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomLingXianGameDialog.setLiveDataObserve.3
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
                mhneqsgj.adhwqgfj adhwqgfjVar10;
                Integer numIvramyku;
                Integer numRayksgxt;
                GameViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.vmkneqpo.cmnpsoju;
                VoiceRoomLingXianGameDialog voiceRoomLingXianGameDialog = VoiceRoomLingXianGameDialog.this;
                if (z) {
                    voiceRoomLingXianGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomLingXianGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    VoiceRoomLingXianGameDialog.iadhwegf(voiceRoomLingXianGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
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
                    FrameLayout frameLayout2 = ((mynwsgxu) ((BaseDialogFragment) voiceRoomLingXianGameDialog).mBinding).cmnpsoju;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = i;
                    frameLayout2.setLayoutParams(layoutParams);
                    ((mynwsgxu) ((BaseDialogFragment) voiceRoomLingXianGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomLingXianGameDialog.getActivity());
                    voiceRoomLingXianGameDialog.ikhwpfjl = irdyhqobVar2;
                    irdyhqobVar2.setBackgroundColor(0);
                    mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomLingXianGameDialog.ikhwpfjl;
                    if (irdyhqobVar3 != null) {
                        irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                    }
                    AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomLingXianGameDialog).vmkneqpo(((mynwsgxu) ((BaseDialogFragment) voiceRoomLingXianGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                    mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomLingXianGameDialog.ikhwpfjl;
                    AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                    vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                    vmkneqpoVar2.ivramyku = voiceRoomLingXianGameDialog.irdyhqob;
                    cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomLingXianGameDialog.getActivity()));
                    vmkneqpoVar2.rayksgxt = voiceRoomLingXianGameDialog.cmdkheqj;
                    AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                    voiceRoomLingXianGameDialog.vrmdykex = agentWeb;
                    mhneqsgj.adhwqgfj adhwqgfjVar11 = agentWeb.ameqpsol;
                    WebSettings webSettings = adhwqgfjVar11 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar11).vmkneqpo : null;
                    if (webSettings != null) {
                        webSettings.setJavaScriptEnabled(true);
                    }
                    AgentWeb agentWeb2 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar10 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo;
                    if (webSettings2 != null) {
                        webSettings2.setAllowFileAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb3 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar9 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
                    if (webSettings3 != null) {
                        webSettings3.setAllowUniversalAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb4 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar8 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                    if (webSettings4 != null) {
                        webSettings4.setUseWideViewPort(true);
                    }
                    AgentWeb agentWeb5 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar7 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                    if (webSettings5 != null) {
                        webSettings5.setDomStorageEnabled(true);
                    }
                    AgentWeb agentWeb6 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar6 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                    if (webSettings6 != null) {
                        webSettings6.setAllowFileAccess(true);
                    }
                    AgentWeb agentWeb7 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar5 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                    if (webSettings7 != null) {
                        webSettings7.setDefaultTextEncodingName("UTF-8");
                    }
                    AgentWeb agentWeb8 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar4 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                    if (webSettings8 != null) {
                        webSettings8.setMixedContentMode(0);
                    }
                    AgentWeb agentWeb9 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar3 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                    if (webSettings9 != null) {
                        webSettings9.setCacheMode(-1);
                    }
                    AgentWeb agentWeb10 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar2 = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                    if (webSettings10 != null) {
                        webSettings10.setDatabaseEnabled(true);
                    }
                    AgentWeb agentWeb11 = voiceRoomLingXianGameDialog.vrmdykex;
                    WebSettings webSettings11 = (agentWeb11 == null || (adhwqgfjVar = agentWeb11.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                    if (webSettings11 != null) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        webSettings11.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
                    }
                    AgentWeb agentWeb12 = voiceRoomLingXianGameDialog.vrmdykex;
                    if (agentWeb12 != null) {
                        agentWeb12.cmnpsoju();
                    }
                    AgentWeb agentWeb13 = voiceRoomLingXianGameDialog.vrmdykex;
                    if (agentWeb13 != null && (ikhwpfjlVar = agentWeb13.rcmdsgjl) != null) {
                        ikhwpfjlVar.cmnpsoju(voiceRoomLingXianGameDialog, "LingxianAndroid");
                    }
                    AgentWeb agentWeb14 = voiceRoomLingXianGameDialog.vrmdykex;
                    if (agentWeb14 != null && (imynwpfbVar = agentWeb14.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                        frameLayout.setBackgroundColor(0);
                    }
                    AgentWeb agentWeb15 = voiceRoomLingXianGameDialog.vrmdykex;
                    if (agentWeb15 != null && (rcwepsjbVar = agentWeb15.rmykpgbt) != null) {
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

    public final Boolean useEventBus() {
        return Boolean.TRUE;
    }

    public static final class vmkneqpo extends mhneqsgj.cmhnepox {

        public /* synthetic */ class C٠٠٥٣vmkneqpo {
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
                int i = messageLevel2 == null ? -1 : C٠٠٥٣vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomLingXianGameDialog voiceRoomLingXianGameDialog = VoiceRoomLingXianGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomLingXianGameDialog.rayksgxt, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomLingXianGameDialog.rayksgxt, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomLingXianGameDialog.rayksgxt, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}