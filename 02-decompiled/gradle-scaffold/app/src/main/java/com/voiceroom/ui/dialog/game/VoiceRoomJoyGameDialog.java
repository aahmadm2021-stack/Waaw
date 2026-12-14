package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.event.eventData.PayStateEven;
import com.example.common.utils.iramdesf;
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
import mhneqsgj.cmhnepox;
import mhneqsgj.imynwpfb;
import mhneqsgj.rcwepsjb;
import org.greenrobot.eventbus.ThreadMode;
import rykwsojt.irhwpgfj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Self / Owner View Signals: settings
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomJoyGameDialog extends BaseDialogFragment<irhwpgfj> {
    public mhneqsgj.irdyhqob adhwqgfj;
    public final vmkneqpo cmdkheqj;
    public AgentWeb ikhwpfjl;
    public final String irdyhqob;
    public final ViewModelLazy ivramyku;
    public String rayksgxt;
    public final cmnpsoju rmdnweqx;
    public final String vrmdykex;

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

    public static final class vmkneqpo extends cmhnepox {

        public /* synthetic */ class C٠٠٥٢vmkneqpo {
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
                int i = messageLevel2 == null ? -1 : C٠٠٥٢vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomJoyGameDialog voiceRoomJoyGameDialog = VoiceRoomJoyGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomJoyGameDialog.irdyhqob, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomJoyGameDialog.irdyhqob, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomJoyGameDialog.irdyhqob, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
            Log.d(VoiceRoomJoyGameDialog.this.irdyhqob, "加载进度=" + i + ", url=" + (webView != null ? webView.getUrl() : null));
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog$mWebViewClient$2] */
    public VoiceRoomJoyGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final androidx.lifecycle.cmhnepox invoke() {
                androidx.lifecycle.cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.vrmdykex = "JSBridgeService";
        this.irdyhqob = "joyplay游戏";
        this.cmdkheqj = new vmkneqpo();
        this.rmdnweqx = new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((irhwpgfj) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((irhwpgfj) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((irhwpgfj) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.rayksgxt, ((GameViewModel) fragment.ivramyku.getValue()).irdyhqob());
                } else {
                    ((irhwpgfj) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomJoyGameDialog voiceRoomJoyGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        GameRankEntryView gameRankEntryView = ((irhwpgfj) ((BaseDialogFragment) voiceRoomJoyGameDialog).mBinding).rayksgxt;
        ViewGroup.MarginLayoutParams layoutParams = gameRankEntryView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        if (num != null && num.intValue() != 0) {
            marginLayoutParams.rightMargin = iramdesf.vmkneqpo(num.intValue());
        }
        if (num2 != null && num2.intValue() != 0) {
            marginLayoutParams.topMargin = iramdesf.vmkneqpo(num2.intValue());
        }
        gameRankEntryView.setLayoutParams(marginLayoutParams);
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((irhwpgfj) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 22));
        irhwpgfj irhwpgfjVar = (irhwpgfj) ((BaseDialogFragment) this).mBinding;
        irhwpgfjVar.adhwqgfj.rayksgxt(irhwpgfjVar.cmnpsoju);
        ((irhwpgfj) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomJoyGameDialog voiceRoomJoyGameDialog = VoiceRoomJoyGameDialog.this;
                    if (!str.equals(voiceRoomJoyGameDialog.rayksgxt)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomJoyGameDialog.isAdded() && !voiceRoomJoyGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomJoyGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomJoyGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((irhwpgfj) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.rayksgxt);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 5));
        }
        ((GameViewModel) this.ivramyku.getValue()).ivramyku(this.rayksgxt);
    }

    @JavascriptInterface
    public final void clickRecharge() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new ikhwpfjl(this, 2));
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
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_joy, viewGroup, false);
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
                                return new irhwpgfj(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    @JavascriptInterface
    public final void newTppClose() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new ikhwpfjl(this, 3));
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        AgentWeb agentWeb = this.ikhwpfjl;
        if (agentWeb != null) {
            agentWeb.vmkneqpo();
        }
        mhneqsgj.irdyhqob irdyhqobVar = this.adhwqgfj;
        if (irdyhqobVar != null) {
            irdyhqobVar.destroy();
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        mhneqsgj.irdyhqob irdyhqobVar = this.adhwqgfj;
        if (irdyhqobVar != null) {
            irdyhqobVar.post(new ikhwpfjl(this, 1));
        }
    }

    @JavascriptInterface
    public final void recharge() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new ikhwpfjl(this, 0));
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.ivramyku;
        GameViewModel gameViewModel = (GameViewModel) viewModelLazy.getValue();
        gameViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((irhwpgfj) ((BaseDialogFragment) VoiceRoomJoyGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel2 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((irhwpgfj) ((BaseDialogFragment) VoiceRoomJoyGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel3 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel3.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomJoyGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.vmkneqpo vmkneqpoVar) throws NullPointerException {
                rcwepsjb rcwepsjbVar;
                WebSettings settings;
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
                VoiceRoomJoyGameDialog voiceRoomJoyGameDialog = VoiceRoomJoyGameDialog.this;
                String str = voiceRoomJoyGameDialog.irdyhqob;
                if (z) {
                    Log.e(str, "游戏参数为空，关闭弹窗, gameId=" + voiceRoomJoyGameDialog.rayksgxt);
                    voiceRoomJoyGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    Log.e(str, "获取游戏信息失败，尚未加载 WebView, gameId=" + voiceRoomJoyGameDialog.rayksgxt);
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomJoyGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    VoiceRoomJoyGameDialog.iadhwegf(voiceRoomJoyGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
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
                    FrameLayout frameLayout2 = ((irhwpgfj) ((BaseDialogFragment) voiceRoomJoyGameDialog).mBinding).cmnpsoju;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = i;
                    frameLayout2.setLayoutParams(layoutParams);
                    ((irhwpgfj) ((BaseDialogFragment) voiceRoomJoyGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomJoyGameDialog.getActivity());
                    voiceRoomJoyGameDialog.adhwqgfj = irdyhqobVar2;
                    irdyhqobVar2.setBackgroundColor(0);
                    mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomJoyGameDialog.adhwqgfj;
                    if (irdyhqobVar3 != null) {
                        irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                    }
                    AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomJoyGameDialog).vmkneqpo(((irhwpgfj) ((BaseDialogFragment) voiceRoomJoyGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                    mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomJoyGameDialog.adhwqgfj;
                    AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                    vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                    vmkneqpoVar2.ivramyku = voiceRoomJoyGameDialog.cmdkheqj;
                    cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomJoyGameDialog.getActivity()));
                    vmkneqpoVar2.rayksgxt = voiceRoomJoyGameDialog.rmdnweqx;
                    AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                    voiceRoomJoyGameDialog.ikhwpfjl = agentWeb;
                    mhneqsgj.adhwqgfj adhwqgfjVar10 = agentWeb.ameqpsol;
                    WebSettings webSettings = adhwqgfjVar10 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo : null;
                    if (webSettings != null) {
                        webSettings.setJavaScriptEnabled(true);
                    }
                    AgentWeb agentWeb2 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar9 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
                    if (webSettings2 != null) {
                        webSettings2.setAllowFileAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb3 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar8 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                    if (webSettings3 != null) {
                        webSettings3.setAllowUniversalAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb4 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar7 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                    if (webSettings4 != null) {
                        webSettings4.setUseWideViewPort(true);
                    }
                    AgentWeb agentWeb5 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar6 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                    if (webSettings5 != null) {
                        webSettings5.setDomStorageEnabled(true);
                    }
                    AgentWeb agentWeb6 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar5 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                    if (webSettings6 != null) {
                        webSettings6.setAllowFileAccess(true);
                    }
                    AgentWeb agentWeb7 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar4 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                    if (webSettings7 != null) {
                        webSettings7.setDefaultTextEncodingName("UTF-8");
                    }
                    AgentWeb agentWeb8 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar3 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                    if (webSettings8 != null) {
                        webSettings8.setMixedContentMode(0);
                    }
                    AgentWeb agentWeb9 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar2 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                    if (webSettings9 != null) {
                        webSettings9.setCacheMode(-1);
                    }
                    AgentWeb agentWeb10 = voiceRoomJoyGameDialog.ikhwpfjl;
                    WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                    if (webSettings10 != null) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        webSettings10.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
                    }
                    AgentWeb agentWeb11 = voiceRoomJoyGameDialog.ikhwpfjl;
                    if (agentWeb11 != null) {
                        agentWeb11.cmnpsoju();
                    }
                    AgentWeb agentWeb12 = voiceRoomJoyGameDialog.ikhwpfjl;
                    if (agentWeb12 != null && (ikhwpfjlVar = agentWeb12.rcmdsgjl) != null) {
                        ikhwpfjlVar.cmnpsoju(voiceRoomJoyGameDialog, voiceRoomJoyGameDialog.vrmdykex);
                    }
                    AgentWeb agentWeb13 = voiceRoomJoyGameDialog.ikhwpfjl;
                    if (agentWeb13 != null && (imynwpfbVar = agentWeb13.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                        frameLayout.setBackgroundColor(0);
                    }
                    String str2 = voiceRoomJoyGameDialog.rayksgxt;
                    String strIhpsofjb = irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null;
                    mhneqsgj.irdyhqob irdyhqobVar5 = voiceRoomJoyGameDialog.adhwqgfj;
                    String userAgentString = (irdyhqobVar5 == null || (settings = irdyhqobVar5.getSettings()) == null) ? null : settings.getUserAgentString();
                    StringBuilder sbVrdkhpbx = com.voiceroom.ui.dialog.cmnpsoju.vrdkhpbx("加载游戏入口, gameId=", str2, ", url=", strIhpsofjb, ", userAgent=");
                    sbVrdkhpbx.append(userAgentString);
                    Log.d(str, sbVrdkhpbx.toString());
                    AgentWeb agentWeb14 = voiceRoomJoyGameDialog.ikhwpfjl;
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

    public final Boolean useEventBus() {
        return Boolean.TRUE;
    }

    public static final class cmnpsoju extends com.voiceroom.ui.dialog.game.cmnpsoju {
        public cmnpsoju(VoiceRoomJoyGameDialog$mWebViewClient$2 voiceRoomJoyGameDialog$mWebViewClient$2) {
            super("joyplay游戏", voiceRoomJoyGameDialog$mWebViewClient$2);
        }

        public final boolean cmnpsoju(WebView webView, String str) {
            if (str.length() <= 0 || !rcmdsgjl.rcmdsgjl(str, "cloudfront", false)) {
                return false;
            }
            VoiceRoomJoyGameDialog voiceRoomJoyGameDialog = VoiceRoomJoyGameDialog.this;
            Log.d(voiceRoomJoyGameDialog.irdyhqob, "CloudFront 地址由 WebView 重新加载, url=".concat(str));
            webView.loadUrl(str);
            return true;
        }

        @Override // com.voiceroom.ui.dialog.game.cmnpsoju
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            Log.d(VoiceRoomJoyGameDialog.this.irdyhqob, "页面加载结束, url=" + str + ", progress=" + (webView != null ? Integer.valueOf(webView.getProgress()) : null));
        }

        @Override // com.voiceroom.ui.dialog.game.cmnpsoju
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            VoiceRoomJoyGameDialog voiceRoomJoyGameDialog = VoiceRoomJoyGameDialog.this;
            Log.d(voiceRoomJoyGameDialog.irdyhqob, "页面开始加载, gameId=" + voiceRoomJoyGameDialog.rayksgxt + ", url=" + str);
            super.onPageStarted(webView, str, bitmap);
        }

        public final boolean shouldOverrideUrlLoading(WebView webView, String str) throws NullPointerException {
            Log.d(VoiceRoomJoyGameDialog.this.irdyhqob, "页面跳转（旧回调）, url=" + str);
            cdhnwfbx.ameqpsol(webView);
            cdhnwfbx.ameqpsol(str);
            if (cmnpsoju(webView, str)) {
                return true;
            }
            return super/*mhneqsgj.cmykqsjt*/.shouldOverrideUrlLoading(webView, str);
        }

        public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest webResourceRequest) {
            cdhnwfbx.adhwqgfj(view, "view");
            String string = (webResourceRequest == null || webResourceRequest.getUrl() == null) ? "" : webResourceRequest.getUrl().toString();
            cdhnwfbx.ivramyku(string, "if (request != null && r…st.url.toString() else \"\"");
            Log.d(VoiceRoomJoyGameDialog.this.irdyhqob, "页面跳转, mainFrame=" + (webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null) + ", method=" + (webResourceRequest != null ? webResourceRequest.getMethod() : null) + ", url=" + string);
            if (cmnpsoju(view, string)) {
                return true;
            }
            return super/*mhneqsgj.cmykqsjt*/.shouldOverrideUrlLoading(view, webResourceRequest);
        }
    }
}