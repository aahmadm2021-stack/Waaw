package com.voiceroom.ui.dialog.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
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
import com.example.module_net.response.UserBean;
import com.google.gson.Gson;
import com.just.agentweb.AgentWeb;
import com.voiceroom.ui.viewmodel.game.GameViewModel;
import com.voiceroom.widgets.GameRankEntryView;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import mhneqsgj.imykhjxu;
import mhneqsgj.imynwpfb;
import mhneqsgj.rcwepsjb;
import org.greenrobot.eventbus.ThreadMode;
import rykwsojt.iamywgbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Self / Owner View Signals: walletUpdate
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGameDialog extends BaseDialogFragment<iamywgbx> {
    public String adhwqgfj;
    public final cmnpsoju cmdkheqj;
    public mhneqsgj.irdyhqob ikhwpfjl;
    public imykhjxu irdyhqob;
    public final ViewModelLazy ivramyku;
    public final String rayksgxt = "百顺游戏";
    public final ameqpsol rmdnweqx;
    public AgentWeb vrmdykex;

    public static final class ameqpsol extends com.voiceroom.ui.dialog.game.cmnpsoju {
    }

    public static final class rayksgxt implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public rayksgxt(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
    }

    public VoiceRoomGameDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog$special$$inlined$viewModels$default$2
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
        this.cmdkheqj = new cmnpsoju();
        this.rmdnweqx = new ameqpsol("百顺游戏", new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog$mWebViewClient$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    VoiceRoomGameDialog voiceRoomGameDialog = this.rayksgxt;
                    ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).rayksgxt.setVisibility(8);
                    ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).adhwqgfj.setGameReady(false);
                    ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).ivramyku.setGameReady(false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final void mdkepoxu(VoiceRoomGameDialog voiceRoomGameDialog, Integer num, Integer num2) throws NullPointerException {
        if ((num == null || num.intValue() == 0) && (num2 == null || num2.intValue() == 0)) {
            return;
        }
        float f = voiceRoomGameDialog.getResources().getDisplayMetrics().density;
        GameRankEntryView gameRankEntryView = ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).rayksgxt;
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

    public static void vrahqpbl(VoiceRoomGameDialog voiceRoomGameDialog) {
        if (voiceRoomGameDialog.getView() != null) {
            ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).adhwqgfj.setGameReady(true);
            ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).ivramyku.setGameReady(true);
            ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).rayksgxt.vmkneqpo(voiceRoomGameDialog, voiceRoomGameDialog.adhwqgfj, voiceRoomGameDialog.vknwsglu().irdyhqob());
        }
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((iamywgbx) ((BaseDialogFragment) this).mBinding).vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 20));
        iamywgbx iamywgbxVar = (iamywgbx) ((BaseDialogFragment) this).mBinding;
        iamywgbxVar.adhwqgfj.rayksgxt(iamywgbxVar.cmnpsoju);
        ((iamywgbx) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnNoticeClickListener(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                String str = data.ikhwpfjl;
                if (str != null && !rachnptu.rmykpgbt(str)) {
                    VoiceRoomGameDialog voiceRoomGameDialog = VoiceRoomGameDialog.this;
                    if (!str.equals(voiceRoomGameDialog.adhwqgfj)) {
                        iamdkhob.cmdkheqj.vmkneqpo.getClass();
                        String str2 = data.vrmdykex;
                        if (iamdkhob.cmdkheqj.vmkneqpo.vmkneqpo(str2) && voiceRoomGameDialog.isAdded() && !voiceRoomGameDialog.getParentFragmentManager().imykhjxu()) {
                            voiceRoomGameDialog.dismissAllowingStateLoss();
                            FragmentManager parentFragmentManager = voiceRoomGameDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(str, str2, parentFragmentManager);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((iamywgbx) ((BaseDialogFragment) this).mBinding).ivramyku.vmkneqpo(this.adhwqgfj);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new com.voiceroom.ui.dialog.game.ameqpsol(this, 3));
        }
        String str = this.adhwqgfj;
        if (str == null || str.length() == 0) {
            dismissAllowingStateLoss();
        }
        vknwsglu().adhwqgfj(this.adhwqgfj);
    }

    @JavascriptInterface
    public final void destroy(String str) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @JavascriptInterface
    public final void gameLoaded(String txt) {
        cdhnwfbx.adhwqgfj(txt, "txt");
        Log.v(this.rayksgxt, "game===gameLoaded");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 29));
        }
    }

    @JavascriptInterface
    public final void gameRecharge(String txt) {
        cdhnwfbx.adhwqgfj(txt, "txt");
        vknwsglu().rmykpgbt(txt);
    }

    @JavascriptInterface
    public final void getConfig(String str) {
        int i;
        String strAmeqpsol;
        String str2 = str;
        String strRmykpgbt = acdywgoj.rayksgxt.rmykpgbt("game===getConfig", str2);
        String str3 = this.rayksgxt;
        Log.v(str3, strRmykpgbt);
        try {
            Gson gson = new Gson();
            if (str2 == null) {
                str2 = "";
            }
            Object objFromJson = gson.fromJson(str2, iamdkhob.ivramyku.class);
            cdhnwfbx.ivramyku(objFromJson, "Gson().fromJson(json ?: …nterfaceData::class.java)");
            iamdkhob.ivramyku ivramykuVar = (iamdkhob.ivramyku) objFromJson;
            String strAmeqpsol2 = mdhnqpfx.ameqpsol.ameqpsol("login_user_token", "");
            cdhnwfbx.ivramyku(strAmeqpsol2, "getString(SpKey.LOGIN_USER_TOKEN, \"\")");
            Integer numVmkneqpo = mdhnqpfx.ameqpsol.vmkneqpo(-2, "LANGUAFE");
            if (numVmkneqpo.intValue() == 0) {
                i = 0;
            } else if (numVmkneqpo.intValue() == 1) {
                i = 2;
            } else if (numVmkneqpo.intValue() == 2) {
                i = 3;
            } else if (numVmkneqpo.intValue() == 3) {
                i = 4;
            } else if (numVmkneqpo.intValue() == 5) {
                i = 7;
            } else if (numVmkneqpo.intValue() == 6) {
                i = 9;
            } else if (numVmkneqpo.intValue() == 10) {
                i = 10;
            } else if (numVmkneqpo.intValue() == 7) {
                i = 14;
            } else {
                i = numVmkneqpo.intValue() == 4 ? 38 : 2;
            }
            vmkneqpo vmkneqpoVar = new vmkneqpo();
            iamdkhob.irdyhqob irdyhqobVarIkhwpfjl = vknwsglu().ikhwpfjl();
            if (irdyhqobVarIkhwpfjl != null && (strAmeqpsol = irdyhqobVarIkhwpfjl.ameqpsol()) != null) {
                strAmeqpsol.length();
            }
            iamdkhob.irdyhqob irdyhqobVarIkhwpfjl2 = vknwsglu().ikhwpfjl();
            Long lValueOf = irdyhqobVarIkhwpfjl2 != null ? Long.valueOf(irdyhqobVarIkhwpfjl2.cmnpsoju()) : null;
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            Log.d(str3, lValueOf + (userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null) + strAmeqpsol2 + i + "2" + vmkneqpoVar + (irdyhqobVarIkhwpfjl2 != null ? irdyhqobVarIkhwpfjl2.vmkneqpo() : null));
            String strVmkneqpo = ivramykuVar.vmkneqpo();
            Pair pair = new Pair("appId", irdyhqobVarIkhwpfjl2 != null ? Long.valueOf(irdyhqobVarIkhwpfjl2.cmnpsoju()) : null);
            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
            vcdkgjlt(strVmkneqpo, pair, new Pair("userId", userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null), new Pair("code", strAmeqpsol2), new Pair("roomId", ""), new Pair("language", String.valueOf(i)), new Pair("gameMode", "2"), new Pair("gameConfig", vmkneqpoVar), new Pair("appChannel", irdyhqobVarIkhwpfjl2 != null ? irdyhqobVarIkhwpfjl2.vmkneqpo() : null), new Pair("gsp", irdyhqobVarIkhwpfjl2 != null ? irdyhqobVarIkhwpfjl2.irdyhqob() : null));
        } catch (Exception e) {
            e.printStackTrace();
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
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, frameLayoutInflate) != null) {
            i = R.id.flWebViewGame;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flWebViewGame, frameLayoutInflate);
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
                                return new iamywgbx(frameLayoutInflate, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt, gameRankEntryViewIcdkqoxt, gameWinGoldAmountViewIcdkqoxt, gameWinGoldBubbleViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        rcwepsjb rcwepsjbVar;
        AgentWeb agentWeb = this.vrmdykex;
        if (agentWeb != null && (rcwepsjbVar = agentWeb.rmykpgbt) != null) {
            rcwepsjbVar.vmkneqpo("about:blank");
        }
        AgentWeb agentWeb2 = this.vrmdykex;
        if (agentWeb2 != null) {
            agentWeb2.vmkneqpo();
        }
        super.onDestroy();
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven event) {
        cdhnwfbx.adhwqgfj(event, "event");
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        vcdkgjlt("walletUpdate", new Pair("userId", String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        GameViewModel gameViewModelVknwsglu = vknwsglu();
        gameViewModelVknwsglu.ivramyku.adhwqgfj(viewLifecycleOwner, new rayksgxt(new irckwqgf.rmykpgbt<irahqgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.vmkneqpo vmkneqpoVar) {
                irahqgxt.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((iamywgbx) ((BaseDialogFragment) VoiceRoomGameDialog.this).mBinding).ivramyku.cmnpsoju(data.ameqpsol, data.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelVknwsglu2 = vknwsglu();
        gameViewModelVknwsglu2.adhwqgfj.adhwqgfj(viewLifecycleOwner, new rayksgxt(new irckwqgf.rmykpgbt<irahqgxt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.cmnpsoju cmnpsojuVar) {
                irahqgxt.cmnpsoju data = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(data, "data");
                ((iamywgbx) ((BaseDialogFragment) VoiceRoomGameDialog.this).mBinding).adhwqgfj.ivramyku(data);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelVknwsglu3 = vknwsglu();
        gameViewModelVknwsglu3.irdyhqob.adhwqgfj(viewLifecycleOwner, new rayksgxt(new irckwqgf.rmykpgbt<GameViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameViewModel.cmnpsoju cmnpsojuVar) {
                GameViewModel.cmnpsoju it = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof GameViewModel.cmnpsoju.rayksgxt;
                VoiceRoomGameDialog voiceRoomGameDialog = VoiceRoomGameDialog.this;
                if (z) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_insufficient_balance);
                    if (((GameViewModel.cmnpsoju.rayksgxt) it).vmkneqpo) {
                        FragmentManager childFragmentManager = voiceRoomGameDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = voiceRoomGameDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                } else if (it instanceof GameViewModel.cmnpsoju.vmkneqpo) {
                    if (((GameViewModel.cmnpsoju.vmkneqpo) it).vmkneqpo) {
                        FragmentManager childFragmentManager3 = voiceRoomGameDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo3 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager3, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo3 == null || !fragmentVmkneqpo3.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager3, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager4 = voiceRoomGameDialog.getChildFragmentManager();
                        cdhnwfbx.ivramyku(childFragmentManager4, "childFragmentManager");
                        String string = voiceRoomGameDialog.getString(R.string.voiceroom_have_you_entered_the_recharge_page);
                        Fragment fragmentIvhgbltu = childFragmentManager4.ivhgbltu(DialogFragment.class.getName());
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", string, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager4, DialogFragment.class.getName());
                        }
                    }
                } else if (it.equals(GameViewModel.cmnpsoju.C٠٠٦٨cmnpsoju.vmkneqpo)) {
                    voiceRoomGameDialog.dismissAllowingStateLoss();
                } else if (!it.equals(GameViewModel.cmnpsoju.ameqpsol.vmkneqpo)) {
                    boolean z2 = it instanceof GameViewModel.cmnpsoju.ivramyku;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        GameViewModel gameViewModelVknwsglu4 = vknwsglu();
        gameViewModelVknwsglu4.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new rayksgxt(new irckwqgf.rmykpgbt<GameViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.game.VoiceRoomGameDialog.setLiveDataObserve.4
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
                String strRmykpgbt;
                GameViewModel.vmkneqpo data = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(data, "data");
                boolean z = data instanceof GameViewModel.vmkneqpo.cmnpsoju;
                VoiceRoomGameDialog voiceRoomGameDialog = VoiceRoomGameDialog.this;
                if (z) {
                    voiceRoomGameDialog.dismissAllowingStateLoss();
                } else if (data instanceof GameViewModel.vmkneqpo.C٠٠٦٩vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_game_error);
                    voiceRoomGameDialog.dismissAllowingStateLoss();
                } else if (data instanceof GameViewModel.vmkneqpo.ameqpsol) {
                    GameViewModel.vmkneqpo.ameqpsol ameqpsolVar = (GameViewModel.vmkneqpo.ameqpsol) data;
                    iamdkhob.irdyhqob irdyhqobVar = ameqpsolVar.vmkneqpo;
                    VoiceRoomGameDialog.mdkepoxu(voiceRoomGameDialog, irdyhqobVar != null ? irdyhqobVar.cmdkheqj() : null, irdyhqobVar != null ? irdyhqobVar.rmdnweqx() : null);
                    int iCmnpsoju = com.example.common.utils.ikhwpfjl.cmnpsoju();
                    if (irdyhqobVar != null && (strRmykpgbt = irdyhqobVar.rmykpgbt()) != null) {
                        iCmnpsoju = (int) (com.example.common.utils.ikhwpfjl.ameqpsol() / (750.0f / Float.parseFloat(strRmykpgbt)));
                    }
                    FrameLayout frameLayout2 = ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).cmnpsoju;
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.height = iCmnpsoju;
                    frameLayout2.setLayoutParams(layoutParams);
                    ((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).ameqpsol.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    mhneqsgj.irdyhqob irdyhqobVar2 = new mhneqsgj.irdyhqob(voiceRoomGameDialog.getActivity());
                    voiceRoomGameDialog.ikhwpfjl = irdyhqobVar2;
                    irdyhqobVar2.setBackgroundColor(0);
                    mhneqsgj.irdyhqob irdyhqobVar3 = voiceRoomGameDialog.ikhwpfjl;
                    if (irdyhqobVar3 != null) {
                        irdyhqobVar3.setLayoutParams(new FrameLayout.LayoutParams(-1, com.example.common.utils.ikhwpfjl.cmnpsoju()));
                    }
                    AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(voiceRoomGameDialog).vmkneqpo(((iamywgbx) ((BaseDialogFragment) voiceRoomGameDialog).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, iCmnpsoju)).vmkneqpo();
                    mhneqsgj.irdyhqob irdyhqobVar4 = voiceRoomGameDialog.ikhwpfjl;
                    AgentWeb.vmkneqpo vmkneqpoVar2 = cmnpsojuVarVmkneqpo.vmkneqpo;
                    vmkneqpoVar2.adhwqgfj = irdyhqobVar4;
                    vmkneqpoVar2.ivramyku = voiceRoomGameDialog.cmdkheqj;
                    cmnpsojuVarVmkneqpo.cmnpsoju(new com.voiceroom.ui.dialog.game.vmkneqpo(voiceRoomGameDialog.getActivity()));
                    vmkneqpoVar2.rayksgxt = voiceRoomGameDialog.rmdnweqx;
                    AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    rayksgxtVarVmkneqpo.vmkneqpo();
                    AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
                    voiceRoomGameDialog.vrmdykex = agentWeb;
                    mhneqsgj.adhwqgfj adhwqgfjVar8 = agentWeb.ameqpsol;
                    WebSettings webSettings = adhwqgfjVar8 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo : null;
                    if (webSettings != null) {
                        webSettings.setJavaScriptEnabled(true);
                    }
                    AgentWeb agentWeb2 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar7 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
                    if (webSettings2 != null) {
                        webSettings2.setAllowFileAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb3 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar6 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
                    if (webSettings3 != null) {
                        webSettings3.setAllowUniversalAccessFromFileURLs(true);
                    }
                    AgentWeb agentWeb4 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar5 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
                    if (webSettings4 != null) {
                        webSettings4.setUseWideViewPort(true);
                    }
                    AgentWeb agentWeb5 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar4 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
                    if (webSettings5 != null) {
                        webSettings5.setDomStorageEnabled(true);
                    }
                    AgentWeb agentWeb6 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar3 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
                    if (webSettings6 != null) {
                        webSettings6.setAllowFileAccess(true);
                    }
                    AgentWeb agentWeb7 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar2 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
                    if (webSettings7 != null) {
                        webSettings7.setDefaultTextEncodingName("UTF-8");
                    }
                    AgentWeb agentWeb8 = voiceRoomGameDialog.vrmdykex;
                    WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
                    if (webSettings8 != null) {
                        webSettings8.setMixedContentMode(0);
                    }
                    AgentWeb agentWeb9 = voiceRoomGameDialog.vrmdykex;
                    voiceRoomGameDialog.irdyhqob = agentWeb9 != null ? agentWeb9.cmnpsoju() : null;
                    AgentWeb agentWeb10 = voiceRoomGameDialog.vrmdykex;
                    if (agentWeb10 != null && (ikhwpfjlVar = agentWeb10.rcmdsgjl) != null) {
                        ikhwpfjlVar.cmnpsoju(voiceRoomGameDialog, "NativeBridge");
                    }
                    AgentWeb agentWeb11 = voiceRoomGameDialog.vrmdykex;
                    if (agentWeb11 != null && (imynwpfbVar = agentWeb11.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
                        frameLayout.setBackgroundColor(0);
                    }
                    AgentWeb agentWeb12 = voiceRoomGameDialog.vrmdykex;
                    if (agentWeb12 != null && (rcwepsjbVar = agentWeb12.rmykpgbt) != null) {
                        rcwepsjbVar.vmkneqpo("file://" + ameqpsolVar.cmnpsoju);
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

    @SafeVarargs
    public final void vcdkgjlt(String str, Pair<String, Object>... pairArr) {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Pair<String, Object> pair : pairArr) {
            weakHashMap.put(pair.first, pair.second);
        }
        String json = new Gson().toJson(weakHashMap);
        Log.v(this.rayksgxt, com.voiceroom.ui.dialog.cmnpsoju.rmdnweqx("callJsmethod=", str, "  pairs=", json));
        mhneqsgj.ihpsofjb ihpsofjbVar = this.irdyhqob;
        if (ihpsofjbVar != null) {
            ihpsofjbVar.cmnpsoju(str, new String[]{json});
        }
    }

    public final GameViewModel vknwsglu() {
        return (GameViewModel) this.ivramyku.getValue();
    }

    public static final class cmnpsoju extends mhneqsgj.cmhnepox {

        public /* synthetic */ class vmkneqpo {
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

        public cmnpsoju() {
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
                int i = messageLevel2 == null ? -1 : vmkneqpo.vmkneqpo[messageLevel2.ordinal()];
                VoiceRoomGameDialog voiceRoomGameDialog = VoiceRoomGameDialog.this;
                if (i == 1) {
                    Log.e(voiceRoomGameDialog.rayksgxt, strRcmdsgjl);
                } else if (i != 2) {
                    Log.d(voiceRoomGameDialog.rayksgxt, strRcmdsgjl);
                } else {
                    Log.w(voiceRoomGameDialog.rayksgxt, strRcmdsgjl);
                }
            }
            return true;
        }

        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}