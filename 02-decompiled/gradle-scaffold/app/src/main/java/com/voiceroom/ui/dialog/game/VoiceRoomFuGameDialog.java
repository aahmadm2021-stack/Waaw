package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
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
import rykwsojt.rmwqpsgb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomFuGameDialog extends BaseDialogFragment<rmwqpsgb> {
    public String adhwqgfj;
    public final vmkneqpo cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public AgentWeb irdyhqob;
    public final cmnpsoju rmdnweqx;
    public mhneqsgj.irdyhqob vrmdykex;
    public final String rayksgxt = "android";
    public final String ivramyku = "Fu游戏";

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

    public VoiceRoomFuGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog$special$$inlined$viewModels$default$2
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
        this.cmdkheqj = new vmkneqpo();
        this.rmdnweqx = new cmnpsoju("Fu游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((rmwqpsgb) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((rmwqpsgb) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((rmwqpsgb) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.adhwqgfj, fragment.mdkepoxu().irdyhqob());
                } else {
                    ((rmwqpsgb) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomFuGameDialog voiceRoomFuGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomFuGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((rmwqpsgb) ((BaseDialogFragment) voiceRoomFuGameDialog).mBinding).rayksgxt;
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
        ((rmwqpsgb) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 19));
        rmwqpsgb rmwqpsgbVar = (rmwqpsgb) ((BaseDialogFragment) this).mBinding;
        rmwqpsgbVar.adhwqgfj.rayksgxt(rmwqpsgbVar.cmnpsoju);
        ((rmwqpsgb) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomFuGameDialog voiceRoomFuGameDialog = VoiceRoomFuGameDialog.this;
                    if (!str.equals(voiceRoomFuGameDialog.adhwqgfj)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomFuGameDialog.isAdded() && !voiceRoomFuGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomFuGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomFuGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((rmwqpsgb) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.adhwqgfj);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 2));
        }
        mdkepoxu().ivramyku(this.adhwqgfj);
    }

    @JavascriptInterface
    public final void closeGame() {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar == null) {
            return;
        }
        irdyhqobVar.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 28));
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_fu, viewGroup, false);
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
                                return new rmwqpsgb(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    @JavascriptInterface
    public final void insufficient() {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar == null) {
            return;
        }
        irdyhqobVar.post(new ivramyku(this, irdyhqobVar, 1));
    }

    public final GameViewModel mdkepoxu() {
        return (GameViewModel) this.ikhwpfjl.getValue();
    }

    public final void onDestroyView() {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar != null) {
            irdyhqobVar.removeJavascriptInterface(this.rayksgxt);
        }
        mhneqsgj.irdyhqob irdyhqobVar2 = this.vrmdykex;
        if (irdyhqobVar2 != null) {
            irdyhqobVar2.stopLoading();
        }
        AgentWeb agentWeb = this.irdyhqob;
        if (agentWeb != null) {
            agentWeb.vmkneqpo();
        }
        ((rmwqpsgb) ((BaseDialogFragment) this).mBinding).cmnpsoju.removeAllViews();
        this.vrmdykex = null;
        this.irdyhqob = null;
        super.onDestroyView();
    }

    public void onPause() {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar != null) {
            irdyhqobVar.onPause();
        }
        super.onPause();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar != null) {
            irdyhqobVar.onResume();
        }
    }

    @JavascriptInterface
    public final void openWallet() {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar == null) {
            return;
        }
        irdyhqobVar.post(new ivramyku(this, irdyhqobVar, 0));
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar == null) {
            return;
        }
        irdyhqobVar.evaluateJavascript("window.FuGameHost?.refreshBalance?.();", (ValueCallback) null);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        GameViewModel gameViewModelMdkepoxu = mdkepoxu();
        gameViewModelMdkepoxu.cmdkheqj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                VoiceRoomFuGameDialog.this.showLoading(Boolean.valueOf(bool.booleanValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu2 = mdkepoxu();
        gameViewModelMdkepoxu2.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((rmwqpsgb) ((BaseDialogFragment) VoiceRoomFuGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu3 = mdkepoxu();
        gameViewModelMdkepoxu3.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((rmwqpsgb) ((BaseDialogFragment) VoiceRoomFuGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu4 = mdkepoxu();
        gameViewModelMdkepoxu4.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomFuGameDialog.setLiveDataObserve.4
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:154:0x01f6  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.vmkneqpo vmkneqpoVar) throws NullPointerException {
                String host;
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
                Integer numIvramyku;
                Integer numRayksgxt;
                GameViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.vmkneqpo.cmnpsoju;
                VoiceRoomFuGameDialog voiceRoomFuGameDialog = VoiceRoomFuGameDialog.this;
                if (z) {
                    voiceRoomFuGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomFuGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    String strIhpsofjb = irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null;
                    if (strIhpsofjb == null || rachnptu.rmykpgbt(strIhpsofjb)) {
                        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                        voiceRoomFuGameDialog.dismissAllowingStateLoss();
                    } else {
                        Uri uri = Uri.parse(strIhpsofjb);
                        if (!rachnptu.rmdnweqx(uri.getScheme(), "https", true) || (host = uri.getHost()) == null || rachnptu.rmykpgbt(host) || uri.getUserInfo() != null) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                            voiceRoomFuGameDialog.dismissAllowingStateLoss();
                        } else {
                            VoiceRoomFuGameDialog.iadhwegf(voiceRoomFuGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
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
                            FrameLayout frameLayout2 = ((rmwqpsgb) ((BaseDialogFragment) voiceRoomFuGameDialog).mBinding).cmnpsoju;
                            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            layoutParams.height = i;
                            frameLayout2.setLayoutParams(layoutParams);
                            ((rmwqpsgb) ((BaseDialogFragment) voiceRoomFuGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                            mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomFuGameDialog.getActivity());
                            voiceRoomFuGameDialog.vrmdykex = irdyhqobVar2;
                            irdyhqobVar2.setBackgroundColor(0);
                            mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomFuGameDialog.vrmdykex;
                            if (irdyhqobVar3 != null) {
                                irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                            }
                            AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomFuGameDialog).vmkneqpo(((rmwqpsgb) ((BaseDialogFragment) voiceRoomFuGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                            mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomFuGameDialog.vrmdykex;
                            AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                            vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                            vmkneqpoVar2.ivramyku = voiceRoomFuGameDialog.cmdkheqj;
                            cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomFuGameDialog.getActivity()));
                            vmkneqpoVar2.rayksgxt = voiceRoomFuGameDialog.rmdnweqx;
                            AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                            rayksgxtVarVmkneqpo.vmkneqpo();
                            rayksgxtVarVmkneqpo.vmkneqpo();
                            AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                            voiceRoomFuGameDialog.irdyhqob = agentWeb;
                            mhneqsgj.adhwqgfj adhwqgfjVar9 = agentWeb.ameqpsol;
                            WebSettings webSettings = adhwqgfjVar9 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo : null;
                            if (webSettings != null) {
                                webSettings.setJavaScriptEnabled(true);
                            }
                            AgentWeb agentWeb2 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar8 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                            if (webSettings2 != null) {
                                webSettings2.setAllowFileAccessFromFileURLs(false);
                            }
                            AgentWeb agentWeb3 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar7 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                            if (webSettings3 != null) {
                                webSettings3.setAllowUniversalAccessFromFileURLs(false);
                            }
                            AgentWeb agentWeb4 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar6 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                            if (webSettings4 != null) {
                                webSettings4.setUseWideViewPort(true);
                            }
                            AgentWeb agentWeb5 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar5 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                            if (webSettings5 != null) {
                                webSettings5.setDomStorageEnabled(true);
                            }
                            AgentWeb agentWeb6 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar4 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                            if (webSettings6 != null) {
                                webSettings6.setAllowFileAccess(false);
                            }
                            AgentWeb agentWeb7 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar3 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                            if (webSettings7 != null) {
                                webSettings7.setDefaultTextEncodingName("UTF-8");
                            }
                            AgentWeb agentWeb8 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar2 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                            if (webSettings8 != null) {
                                webSettings8.setMixedContentMode(1);
                            }
                            AgentWeb agentWeb9 = voiceRoomFuGameDialog.irdyhqob;
                            WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                            if (webSettings9 != null) {
                                webSettings9.setCacheMode(-1);
                            }
                            AgentWeb agentWeb10 = voiceRoomFuGameDialog.irdyhqob;
                            if (agentWeb10 != null && (ikhwpfjlVar = agentWeb10.rcmdsgjl) != null) {
                                ikhwpfjlVar.cmnpsoju(voiceRoomFuGameDialog, voiceRoomFuGameDialog.rayksgxt);
                            }
                            AgentWeb agentWeb11 = voiceRoomFuGameDialog.irdyhqob;
                            if (agentWeb11 != null && (imynwpfbVar = agentWeb11.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                                frameLayout.setBackgroundColor(0);
                            }
                            AgentWeb agentWeb12 = voiceRoomFuGameDialog.irdyhqob;
                            if (agentWeb12 != null && (rcwepsjbVar = agentWeb12.rmykpgbt) != null) {
                                rcwepsjbVar.vmkneqpo(irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null);
                            }
                        }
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

        public /* synthetic */ class C٠٠٥٠vmkneqpo {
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
                int i = messageLevel2 == null ? -1 : C٠٠٥٠vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomFuGameDialog voiceRoomFuGameDialog = VoiceRoomFuGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomFuGameDialog.ivramyku, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomFuGameDialog.ivramyku, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomFuGameDialog.ivramyku, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}