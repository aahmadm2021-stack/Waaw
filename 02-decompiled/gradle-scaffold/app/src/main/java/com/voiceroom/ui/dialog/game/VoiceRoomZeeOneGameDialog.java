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
import androidx.fragment.app.DialogFragment;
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
import org.json.JSONObject;
import rykwsojt.vacysoft;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomZeeOneGameDialog extends BaseDialogFragment<vacysoft> {
    public String adhwqgfj;
    public final vmkneqpo cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public AgentWeb irdyhqob;
    public final cmnpsoju rmdnweqx;
    public mhneqsgj.irdyhqob vrmdykex;
    public final String rayksgxt = "ZeeOneDataChannel";
    public final String ivramyku = "ZeeOne游戏";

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

    public VoiceRoomZeeOneGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog$special$$inlined$viewModels$default$2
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
        this.rmdnweqx = new cmnpsoju("ZeeOne游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((vacysoft) ((BaseDialogFragment) fragment).mBinding).adhwqgfj.setGameReady(zBooleanValue);
                ((vacysoft) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((vacysoft) ((BaseDialogFragment) fragment).mBinding).rayksgxt.vmkneqpo(fragment, fragment.adhwqgfj, fragment.mdkepoxu().irdyhqob());
                } else {
                    ((vacysoft) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomZeeOneGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((vacysoft) ((BaseDialogFragment) voiceRoomZeeOneGameDialog).mBinding).rayksgxt;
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

    public static boolean vcdkgjlt(String str) {
        String host;
        if (str == null || rachnptu.rmykpgbt(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return rachnptu.rmdnweqx(uri.getScheme(), "https", true) && (host = uri.getHost()) != null && !rachnptu.rmykpgbt(host) && uri.getUserInfo() == null;
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((vacysoft) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 27));
        vacysoft vacysoftVar = (vacysoft) ((BaseDialogFragment) this).mBinding;
        vacysoftVar.adhwqgfj.rayksgxt(vacysoftVar.cmnpsoju);
        ((vacysoft) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog = VoiceRoomZeeOneGameDialog.this;
                    if (!str.equals(voiceRoomZeeOneGameDialog.adhwqgfj)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomZeeOneGameDialog.isAdded() && !voiceRoomZeeOneGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomZeeOneGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomZeeOneGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vacysoft) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.adhwqgfj);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 9));
        }
        mdkepoxu().ivramyku(this.adhwqgfj);
    }

    public final void dkqsgfxu(Object obj, String str) {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar != null && vknwsglu(irdyhqobVar.getUrl())) {
            String string = new JSONObject().put("Function", str).put("Param", obj).toString();
            cdhnwfbx.ivramyku(string, "JSONObject().put(\"Functi…Param\", param).toString()");
            irdyhqobVar.evaluateJavascript("window.NativeBridgeChannel(" + JSONObject.quote(string) + ");", (ValueCallback) null);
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
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_zee_one, viewGroup, false);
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
                                return new vacysoft(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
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
        ((vacysoft) ((BaseDialogFragment) this).mBinding).cmnpsoju.removeAllViews();
        this.vrmdykex = null;
        this.irdyhqob = null;
        super.onDestroyView();
    }

    public void onPause() {
        dkqsgfxu(Boolean.FALSE, "setSoundEnable");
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
        dkqsgfxu(Boolean.TRUE, "setSoundEnable");
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        mhneqsgj.irdyhqob irdyhqobVar = this.vrmdykex;
        if (irdyhqobVar == null) {
            return;
        }
        irdyhqobVar.post(new rmykpgbt(this, 0, irdyhqobVar, str));
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        mdkepoxu().rmdnweqx(this.adhwqgfj);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        GameViewModel gameViewModelMdkepoxu = mdkepoxu();
        gameViewModelMdkepoxu.cmdkheqj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                VoiceRoomZeeOneGameDialog.this.showLoading(Boolean.valueOf(bool.booleanValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu2 = mdkepoxu();
        gameViewModelMdkepoxu2.irdyhqob.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.cmnpsoju cmnpsojuVar) {
                GameViewModel.cmnpsoju action = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(action, "action");
                VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog = VoiceRoomZeeOneGameDialog.this;
                if (voiceRoomZeeOneGameDialog.isAdded() && !voiceRoomZeeOneGameDialog.isRemoving()) {
                    mhneqsgj.irdyhqob irdyhqobVar = voiceRoomZeeOneGameDialog.vrmdykex;
                    if (voiceRoomZeeOneGameDialog.vknwsglu(irdyhqobVar != null ? irdyhqobVar.getUrl() : null)) {
                        if (action instanceof GameViewModel.cmnpsoju.rayksgxt) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_insufficient_balance);
                            if (((GameViewModel.cmnpsoju.rayksgxt) action).vmkneqpo) {
                                FragmentManager childFragmentManager = voiceRoomZeeOneGameDialog.getChildFragmentManager();
                                Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                                if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                    ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                                }
                            } else {
                                FragmentManager childFragmentManager2 = voiceRoomZeeOneGameDialog.getChildFragmentManager();
                                Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                                if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager2, DialogFragment.class.getName());
                                }
                            }
                        } else if (action.equals(GameViewModel.cmnpsoju.C٠٠٦٨cmnpsoju.vmkneqpo)) {
                            voiceRoomZeeOneGameDialog.dismissAllowingStateLoss();
                        } else if (action.equals(GameViewModel.cmnpsoju.ameqpsol.vmkneqpo)) {
                            voiceRoomZeeOneGameDialog.dkqsgfxu(Boolean.valueOf(voiceRoomZeeOneGameDialog.isResumed()), "setSoundEnable");
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu3 = mdkepoxu();
        gameViewModelMdkepoxu3.vrmdykex.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.vmkneqpo vmkneqpoVar) {
                iamdkhob.irdyhqob irdyhqobVar;
                GameViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog = VoiceRoomZeeOneGameDialog.this;
                if (voiceRoomZeeOneGameDialog.vrmdykex != null) {
                    GameViewModel.vmkneqpo.ameqpsol ameqpsolVar = vmkneqpoVar2 instanceof GameViewModel.vmkneqpo.ameqpsol ? (GameViewModel.vmkneqpo.ameqpsol) vmkneqpoVar2 : null;
                    String strIhpsofjb = (ameqpsolVar == null || (irdyhqobVar = ameqpsolVar.vmkneqpo) == null) ? null : irdyhqobVar.ihpsofjb();
                    String queryParameter = voiceRoomZeeOneGameDialog.vknwsglu(strIhpsofjb) ? Uri.parse(strIhpsofjb).getQueryParameter("sessionId") : null;
                    if (queryParameter == null || rachnptu.rmykpgbt(queryParameter)) {
                        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    } else {
                        voiceRoomZeeOneGameDialog.dkqsgfxu(queryParameter, "onBalanceUpdate");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu4 = mdkepoxu();
        gameViewModelMdkepoxu4.ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((vacysoft) ((BaseDialogFragment) VoiceRoomZeeOneGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu5 = mdkepoxu();
        gameViewModelMdkepoxu5.adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((vacysoft) ((BaseDialogFragment) VoiceRoomZeeOneGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelMdkepoxu6 = mdkepoxu();
        gameViewModelMdkepoxu6.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new ameqpsol(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomZeeOneGameDialog.setLiveDataObserve.6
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
                VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog = VoiceRoomZeeOneGameDialog.this;
                if (z) {
                    voiceRoomZeeOneGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomZeeOneGameDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    iamdkhob.irdyhqob irdyhqobVar = ((GameViewModel.vmkneqpo.ameqpsol) it).vmkneqpo;
                    if (VoiceRoomZeeOneGameDialog.vcdkgjlt(irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null)) {
                        VoiceRoomZeeOneGameDialog.iadhwegf(voiceRoomZeeOneGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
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
                        FrameLayout frameLayout2 = ((vacysoft) ((BaseDialogFragment) voiceRoomZeeOneGameDialog).mBinding).cmnpsoju;
                        ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams.height = i;
                        frameLayout2.setLayoutParams(layoutParams);
                        ((vacysoft) ((BaseDialogFragment) voiceRoomZeeOneGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                        mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomZeeOneGameDialog.getActivity());
                        voiceRoomZeeOneGameDialog.vrmdykex = irdyhqobVar2;
                        irdyhqobVar2.setBackgroundColor(0);
                        mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomZeeOneGameDialog.vrmdykex;
                        if (irdyhqobVar3 != null) {
                            irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
                        }
                        AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomZeeOneGameDialog).vmkneqpo(((vacysoft) ((BaseDialogFragment) voiceRoomZeeOneGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, i)).vmkneqpo();
                        mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomZeeOneGameDialog.vrmdykex;
                        AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                        vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                        vmkneqpoVar2.ivramyku = voiceRoomZeeOneGameDialog.cmdkheqj;
                        cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomZeeOneGameDialog.getActivity()));
                        vmkneqpoVar2.rayksgxt = voiceRoomZeeOneGameDialog.rmdnweqx;
                        AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                        rayksgxtVarVmkneqpo.vmkneqpo();
                        rayksgxtVarVmkneqpo.vmkneqpo();
                        AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                        voiceRoomZeeOneGameDialog.irdyhqob = agentWeb;
                        mhneqsgj.adhwqgfj adhwqgfjVar10 = agentWeb.ameqpsol;
                        WebSettings webSettings = adhwqgfjVar10 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo : null;
                        if (webSettings != null) {
                            webSettings.setJavaScriptEnabled(true);
                        }
                        AgentWeb agentWeb2 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar9 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
                        if (webSettings2 != null) {
                            webSettings2.setAllowFileAccessFromFileURLs(false);
                        }
                        AgentWeb agentWeb3 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar8 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
                        if (webSettings3 != null) {
                            webSettings3.setAllowUniversalAccessFromFileURLs(false);
                        }
                        AgentWeb agentWeb4 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar7 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                        if (webSettings4 != null) {
                            webSettings4.setUseWideViewPort(true);
                        }
                        AgentWeb agentWeb5 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar6 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                        if (webSettings5 != null) {
                            webSettings5.setDomStorageEnabled(true);
                        }
                        AgentWeb agentWeb6 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar5 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                        if (webSettings6 != null) {
                            webSettings6.setAllowFileAccess(false);
                        }
                        AgentWeb agentWeb7 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar4 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                        if (webSettings7 != null) {
                            webSettings7.setDefaultTextEncodingName("UTF-8");
                        }
                        AgentWeb agentWeb8 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar3 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                        if (webSettings8 != null) {
                            webSettings8.setMixedContentMode(1);
                        }
                        AgentWeb agentWeb9 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar2 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                        if (webSettings9 != null) {
                            webSettings9.setCacheMode(-1);
                        }
                        AgentWeb agentWeb10 = voiceRoomZeeOneGameDialog.irdyhqob;
                        WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                        if (webSettings10 != null) {
                            webSettings10.setDatabaseEnabled(true);
                        }
                        AgentWeb agentWeb11 = voiceRoomZeeOneGameDialog.irdyhqob;
                        if (agentWeb11 != null && (ikhwpfjlVar = agentWeb11.rcmdsgjl) != null) {
                            ikhwpfjlVar.cmnpsoju(voiceRoomZeeOneGameDialog, voiceRoomZeeOneGameDialog.rayksgxt);
                        }
                        AgentWeb agentWeb12 = voiceRoomZeeOneGameDialog.irdyhqob;
                        if (agentWeb12 != null && (imynwpfbVar = agentWeb12.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                            frameLayout.setBackgroundColor(0);
                        }
                        AgentWeb agentWeb13 = voiceRoomZeeOneGameDialog.irdyhqob;
                        if (agentWeb13 != null && (rcwepsjbVar = agentWeb13.rmykpgbt) != null) {
                            rcwepsjbVar.vmkneqpo(irdyhqobVar != null ? irdyhqobVar.ihpsofjb() : null);
                        }
                    } else {
                        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                        voiceRoomZeeOneGameDialog.dismissAllowingStateLoss();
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

    public final boolean vknwsglu(String str) {
        iamdkhob.irdyhqob irdyhqobVarIkhwpfjl = mdkepoxu().ikhwpfjl();
        String strIhpsofjb = irdyhqobVarIkhwpfjl != null ? irdyhqobVarIkhwpfjl.ihpsofjb() : null;
        if (!vcdkgjlt(str) || !vcdkgjlt(strIhpsofjb)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(strIhpsofjb);
        if (rachnptu.rmdnweqx(uri.getHost(), uri2.getHost(), true)) {
            return (uri.getPort() == -1 ? 443 : uri.getPort()) == (uri2.getPort() != -1 ? uri2.getPort() : 443);
        }
        return false;
    }

    public static final class vmkneqpo extends mhneqsgj.cmhnepox {

        public /* synthetic */ class C٠٠٥٦vmkneqpo {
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
                int i = messageLevel2 == null ? -1 : C٠٠٥٦vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomZeeOneGameDialog voiceRoomZeeOneGameDialog = VoiceRoomZeeOneGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomZeeOneGameDialog.ivramyku, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomZeeOneGameDialog.ivramyku, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomZeeOneGameDialog.ivramyku, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}