package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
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
import com.example.common.widget.GameWinGoldAmountView;
import com.example.common.widget.GameWinGoldBubbleView;
import com.example.module_net.response.UserBean;
import com.voiceroom.ui.viewmodel.game.GameViewModel;
import com.voiceroom.widgets.GameRankEntryView;
import iamdkhob.akwqpsfx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import rykwsojt.rykwepso;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Self / Owner View Signals: settings
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSilaDialog extends BaseDialogFragment<rykwepso> implements rdyhnsfb.ameqpsol {
    public final ViewModelLazy adhwqgfj;
    public final vmkneqpo ikhwpfjl;
    public String ivramyku;
    public final String rayksgxt = "sila游戏";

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

    public static final class vmkneqpo extends com.voiceroom.ui.dialog.game.cmnpsoju {
    }

    public VoiceRoomSilaDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog$special$$inlined$viewModels$default$2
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
        this.ikhwpfjl = new vmkneqpo("sila游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Fragment fragment = this.rayksgxt;
                ((rykwepso) ((BaseDialogFragment) fragment).mBinding).ivramyku.setGameReady(zBooleanValue);
                ((rykwepso) ((BaseDialogFragment) fragment).mBinding).rayksgxt.setGameReady(zBooleanValue);
                if (zBooleanValue) {
                    ((rykwepso) ((BaseDialogFragment) fragment).mBinding).ameqpsol.vmkneqpo(fragment, fragment.ivramyku, ((GameViewModel) fragment.adhwqgfj.getValue()).irdyhqob());
                } else {
                    ((rykwepso) ((BaseDialogFragment) fragment).mBinding).ameqpsol.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void iadhwegf(VoiceRoomSilaDialog voiceRoomSilaDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomSilaDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).ameqpsol;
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
        ((rykwepso) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 25));
        rykwepso rykwepsoVar = (rykwepso) ((BaseDialogFragment) this).mBinding;
        rykwepsoVar.ivramyku.rayksgxt(rykwepsoVar.adhwqgfj);
        ((rykwepso) ((BaseDialogFragment) this).mBinding).ivramyku.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomSilaDialog voiceRoomSilaDialog = VoiceRoomSilaDialog.this;
                    if (!str.equals(voiceRoomSilaDialog.ivramyku)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomSilaDialog.isAdded() && !voiceRoomSilaDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomSilaDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomSilaDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((rykwepso) ((BaseDialogFragment) this).mBinding).rayksgxt.vmkneqpo(this.ivramyku);
        ((GameViewModel) this.adhwqgfj.getValue()).vrmdykex(this.ivramyku);
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_sila, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, frameLayoutInflate) != null) {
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
                            i = R.id.webview;
                            WebView webViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.webview, frameLayoutInflate);
                            if (webViewIcdkqoxt != null) {
                                return new rykwepso(frameLayoutInflate, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt, webViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDestroyView() {
        ((rykwepso) ((BaseDialogFragment) this).mBinding).adhwqgfj.destroy();
        super.onDestroyView();
    }

    @Override // rdyhnsfb.ameqpsol
    public final void rhqgofbl(boolean z) {
        if (z) {
            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_insufficient_balance);
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(parentFragmentManager, "parentFragmentManager", DialogFragment.class);
                if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, DialogFragment.class.getName());
                    return;
                }
                return;
            }
            FragmentManager parentFragmentManager2 = getParentFragmentManager();
            Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(parentFragmentManager2, "parentFragmentManager", DialogFragment.class);
            if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(parentFragmentManager2, DialogFragment.class.getName());
                return;
            }
            return;
        }
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol2 != null && userBeanAmeqpsol2.irdyhqob()) {
            FragmentManager parentFragmentManager3 = getParentFragmentManager();
            Fragment fragmentVmkneqpo3 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(parentFragmentManager3, "parentFragmentManager", DialogFragment.class);
            if (fragmentVmkneqpo3 == null || !fragmentVmkneqpo3.isAdded()) {
                ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(parentFragmentManager3, DialogFragment.class.getName());
                return;
            }
            return;
        }
        FragmentManager parentFragmentManager4 = getParentFragmentManager();
        cdhnwfbx.ivramyku(parentFragmentManager4, "parentFragmentManager");
        String string = getString(R.string.voiceroom_have_you_entered_the_recharge_page);
        Fragment fragmentIvhgbltu = parentFragmentManager4.ivhgbltu(DialogFragment.class.getName());
        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", string, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager4, DialogFragment.class.getName());
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        GameViewModel gameViewModel = (GameViewModel) viewModelLazy.getValue();
        gameViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((rykwepso) ((BaseDialogFragment) VoiceRoomSilaDialog.this).mBinding).rayksgxt.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel2 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((rykwepso) ((BaseDialogFragment) VoiceRoomSilaDialog.this).mBinding).ivramyku.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModel3 = (GameViewModel) viewModelLazy.getValue();
        gameViewModel3.rmykpgbt.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new irckwqgf.rmykpgbt<GameViewModel.ameqpsol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomSilaDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.ameqpsol ameqpsolVar) throws NullPointerException {
                String strAdhwqgfj;
                GameViewModel.ameqpsol it = ameqpsolVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.ameqpsol.cmnpsoju;
                VoiceRoomSilaDialog voiceRoomSilaDialog = VoiceRoomSilaDialog.this;
                if (z || (it instanceof GameViewModel.ameqpsol.vmkneqpo)) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomSilaDialog.dismissAllowingStateLoss();
                } else if (it instanceof GameViewModel.ameqpsol.C٠٠٦٧ameqpsol) {
                    akwqpsfx akwqpsfxVar = ((GameViewModel.ameqpsol.C٠٠٦٧ameqpsol) it).vmkneqpo;
                    VoiceRoomSilaDialog.iadhwegf(voiceRoomSilaDialog, akwqpsfxVar != null ? akwqpsfxVar.rayksgxt() : null, akwqpsfxVar != null ? akwqpsfxVar.ivramyku() : null);
                    int iAmeqpsol = com.example.common.utils.ikhwpfjl.ameqpsol();
                    Integer numVmkneqpo = akwqpsfxVar != null ? akwqpsfxVar.vmkneqpo() : null;
                    Integer numCmnpsoju = akwqpsfxVar != null ? akwqpsfxVar.cmnpsoju() : null;
                    if (numVmkneqpo == null || numVmkneqpo.intValue() <= 0 || numCmnpsoju == null || numCmnpsoju.intValue() <= 0) {
                        numVmkneqpo = 1;
                        numCmnpsoju = 1;
                    }
                    int iIntValue = (numVmkneqpo.intValue() * iAmeqpsol) / numCmnpsoju.intValue();
                    WebView webView = ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj;
                    ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = iIntValue;
                    webView.setLayoutParams(layoutParams);
                    ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).cmnpsoju.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj.setWebViewClient(voiceRoomSilaDialog.ikhwpfjl);
                    ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj.setWebChromeClient(new irdyhqob(voiceRoomSilaDialog));
                    ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj.setBackgroundColor(0);
                    WebSettings settings = ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj.getSettings();
                    settings.setJavaScriptEnabled(true);
                    settings.setAllowFileAccessFromFileURLs(true);
                    settings.setAllowUniversalAccessFromFileURLs(true);
                    settings.setUseWideViewPort(true);
                    settings.setDomStorageEnabled(true);
                    settings.setAllowFileAccess(true);
                    settings.setDefaultTextEncodingName("UTF-8");
                    settings.setMixedContentMode(0);
                    settings.setCacheMode(-1);
                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                    settings.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
                    rdyhnsfb.cmnpsoju.vmkneqpo vmkneqpoVar = rdyhnsfb.cmnpsoju.rayksgxt;
                    WebView webView2 = ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj;
                    vmkneqpoVar.getClass();
                    new rdyhnsfb.cmnpsoju(webView2, voiceRoomSilaDialog, null);
                    WebView webView3 = ((rykwepso) ((BaseDialogFragment) voiceRoomSilaDialog).mBinding).adhwqgfj;
                    if (akwqpsfxVar == null || (strAdhwqgfj = akwqpsfxVar.adhwqgfj()) == null) {
                        strAdhwqgfj = "";
                    }
                    webView3.loadUrl(strAdhwqgfj);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}