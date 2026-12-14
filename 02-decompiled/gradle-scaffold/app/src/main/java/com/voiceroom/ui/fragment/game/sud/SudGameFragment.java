package com.voiceroom.ui.fragment.game.sud;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.blankj.utilcode.util.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.GamePlayStatusChangeAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.game.sud.SudGameViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.cmdhsobu;
import tech.sud.gip.core.ISudFSTAPP;
import tech.sud.gip.core.SudInitSDKParamModel;
import tech.sud.mgp.core.SudMGP;

public final class SudGameFragment extends BaseFragment<cmdhsobu> {
    public boolean irdyhqob;
    public boolean vrmdykex;
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public Integer cmdkheqj = -1;

    public static final class cmnpsoju implements rayksgxt<SudGameViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SudGameViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.sud.SudGameViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SudGameViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            SudGameViewModel sudGameViewModel = this.rayksgxt;
            if (sudGameViewModel != null) {
                return sudGameViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SudGameViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudGameFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_sud_game, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.bottom_space;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_space, constraintLayoutInflate) != null) {
                ConstraintLayout constraintLayout = constraintLayoutInflate;
                int i2 = R.id.fl_sud_container;
                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_sud_container, constraintLayoutInflate);
                if (frameLayoutIcdkqoxt != null) {
                    i2 = R.id.sud_status_bar;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sud_status_bar, constraintLayoutInflate) != null) {
                        i2 = R.id.top_space;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.top_space, constraintLayoutInflate) != null) {
                            return new cmdhsobu(constraintLayout, frameLayoutIcdkqoxt);
                        }
                    }
                }
                i = i2;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final SudGameViewModel ircdkpjt() {
        return (SudGameViewModel) this.ikhwpfjl.getValue();
    }

    public final void irmysgfb() {
        View gameView;
        if (this.irdyhqob) {
            return;
        }
        this.irdyhqob = true;
        this.vrmdykex = false;
        try {
            ISudFSTAPP iSudFSTAPP = ircdkpjt().irdyhqob;
            if (iSudFSTAPP != null && (gameView = iSudFSTAPP.getGameView()) != null) {
                vrahqpbl().cmnpsoju.removeView(gameView);
            }
            SudGameViewModel sudGameViewModelIrcdkpjt = ircdkpjt();
            try {
                ISudFSTAPP iSudFSTAPP2 = sudGameViewModelIrcdkpjt.irdyhqob;
                if (iSudFSTAPP2 != null) {
                    iSudFSTAPP2.destroyMG();
                }
                sudGameViewModelIrcdkpjt.irdyhqob = null;
            } catch (Exception e) {
                vrmdykex.cmnpsoju(new Object[]{"SudGameViewModel", "Error destroying SUD game", e});
                sudGameViewModelIrcdkpjt.irdyhqob = null;
            } finally {
                sudGameViewModelIrcdkpjt.irdyhqob = null;
                SudMGP.uninitSDK(null);
            }
        } catch (Exception e2) {
            vrmdykex.cmnpsoju(new Object[]{"SudGameFragment", "Error during cleanup", e2});
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<BalootGameRoomInfo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudGameFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BalootGameRoomInfo balootGameRoomInfo) {
                BalootGameRoomInfo balootGameRoomInfo2 = balootGameRoomInfo;
                if (balootGameRoomInfo2 != null) {
                    SudGameFragment sudGameFragment = this.rayksgxt;
                    if (!sudGameFragment.vrmdykex) {
                        sudGameFragment.vrmdykex = true;
                        SudInitSDKParamModel sudInitSDKParamModel = new SudInitSDKParamModel();
                        BalootGameRoomInfo.vmkneqpo vmkneqpoVarVmkneqpo = balootGameRoomInfo2.vmkneqpo();
                        sudInitSDKParamModel.userId = vmkneqpoVarVmkneqpo != null ? vmkneqpoVarVmkneqpo.ikhwpfjl() : null;
                        BalootGameRoomInfo.vmkneqpo vmkneqpoVarVmkneqpo2 = balootGameRoomInfo2.vmkneqpo();
                        sudInitSDKParamModel.appId = vmkneqpoVarVmkneqpo2 != null ? vmkneqpoVarVmkneqpo2.vmkneqpo() : null;
                        BalootGameRoomInfo.vmkneqpo vmkneqpoVarVmkneqpo3 = balootGameRoomInfo2.vmkneqpo();
                        sudInitSDKParamModel.appKey = vmkneqpoVarVmkneqpo3 != null ? vmkneqpoVarVmkneqpo3.cmnpsoju() : null;
                        sudInitSDKParamModel.context = sudGameFragment.requireContext();
                        sudInitSDKParamModel.isTestEnv = false;
                        SudMGP.getCfg().setShowLoadingGameBg(false);
                        SudMGP.initSDK(sudInitSDKParamModel, new vmkneqpo(sudGameFragment, balootGameRoomInfo2));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<GamePlayStatusChangeAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudGameFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GamePlayStatusChangeAttachment.vmkneqpo vmkneqpoVar) {
                if (vmkneqpoVar.ameqpsol()) {
                    SudGameFragment sudGameFragment = this.rayksgxt;
                    if (sudGameFragment.ircdkpjt().rmdnweqx) {
                        sudGameFragment.ircdkpjt();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vryhnwqf.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudGameFragment$initData$3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x007c A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:29:0x007e  */
            /* JADX WARN: Code duplicated, block: B:31:0x008a  */
            /* JADX WARN: Code duplicated, block: B:32:0x009b A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:33:0x009d  */
            /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
            /* JADX WARN: Code duplicated, block: B:37:0x00ab A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
            /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:42:0x00be  */
            /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
            /* JADX WARN: Code duplicated, block: B:52:0x00d8 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:53:0x00da  */
            /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                VoiceRoomInfoBean.MicInfo micInfo;
                String strCmnpsoju;
                String strCmnpsoju2;
                Integer numValueOf;
                Integer numValueOf2;
                Integer num;
                Integer numValueOf3;
                Integer numValueOf4;
                Object next;
                String id;
                UserBean userBeanAmeqpsol;
                List<? extends VoiceRoomInfoBean.MicInfo> list2 = list;
                SudGameFragment sudGameFragment = this.rayksgxt;
                if (!cdhnwfbx.vmkneqpo(sudGameFragment.ircdkpjt().cmdkheqj.rayksgxt(), Boolean.FALSE)) {
                    VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) sudGameFragment.ircdkpjt().vrmdykex.rayksgxt();
                    if (list2 != null) {
                        Iterator it = ((Iterable) list2).iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            VoiceRoomInfoBean.User userIvramyku = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                            id = userIvramyku != null ? userIvramyku.getId() : null;
                            UserBean.rayksgxt.getClass();
                            userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        } while (!cdhnwfbx.vmkneqpo(id, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null));
                        micInfo = (VoiceRoomInfoBean.MicInfo) next;
                    } else {
                        micInfo = null;
                    }
                    sudGameFragment.ircdkpjt().vrmdykex.ihpsofjb(micInfo);
                    if (micInfo != null) {
                        String strCmnpsoju3 = micInfo.cmnpsoju();
                        rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju3, "YES")) {
                            if (micInfo != null) {
                                strCmnpsoju2 = micInfo.cmnpsoju();
                            } else {
                                strCmnpsoju2 = null;
                            }
                            rayksgxt rayksgxtVar2 = StringExtKt.vmkneqpo;
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                                if (micInfo != null) {
                                    numValueOf = Integer.valueOf(micInfo.rayksgxt);
                                } else {
                                    numValueOf = null;
                                }
                                if (micInfo2 != null) {
                                    numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                    num = sudGameFragment.cmdkheqj;
                                    if (micInfo != null) {
                                        numValueOf3 = Integer.valueOf(micInfo.rayksgxt);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (!cdhnwfbx.vmkneqpo(num, numValueOf3)) {
                                        if (micInfo != null) {
                                        }
                                        sudGameFragment.cmdkheqj = numValueOf4;
                                        if (numValueOf4 != null) {
                                            sudGameFragment.ircdkpjt().rmdnweqx(numValueOf4.intValue());
                                        }
                                    }
                                }
                            }
                        } else if (micInfo2 != null) {
                            strCmnpsoju = micInfo2.cmnpsoju();
                            rayksgxt rayksgxtVar3 = StringExtKt.vmkneqpo;
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                                sudGameFragment.cmdkheqj = -1;
                                sudGameFragment.ircdkpjt().irdyhqob(micInfo2.rayksgxt);
                            } else {
                                if (micInfo != null) {
                                    strCmnpsoju2 = micInfo.cmnpsoju();
                                } else {
                                    strCmnpsoju2 = null;
                                }
                                rayksgxt rayksgxtVar4 = StringExtKt.vmkneqpo;
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                                    if (micInfo != null) {
                                        numValueOf = Integer.valueOf(micInfo.rayksgxt);
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (micInfo2 != null) {
                                        numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                        num = sudGameFragment.cmdkheqj;
                                        if (micInfo != null) {
                                            numValueOf3 = Integer.valueOf(micInfo.rayksgxt);
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        if (!cdhnwfbx.vmkneqpo(num, numValueOf3)) {
                                            numValueOf4 = micInfo != null ? Integer.valueOf(micInfo.rayksgxt) : null;
                                            sudGameFragment.cmdkheqj = numValueOf4;
                                            if (numValueOf4 != null) {
                                                sudGameFragment.ircdkpjt().rmdnweqx(numValueOf4.intValue());
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (micInfo != null) {
                                strCmnpsoju2 = micInfo.cmnpsoju();
                            } else {
                                strCmnpsoju2 = null;
                            }
                            rayksgxt rayksgxtVar5 = StringExtKt.vmkneqpo;
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                                if (micInfo != null) {
                                    numValueOf = Integer.valueOf(micInfo.rayksgxt);
                                } else {
                                    numValueOf = null;
                                }
                                if (micInfo2 != null) {
                                    numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                    num = sudGameFragment.cmdkheqj;
                                    if (micInfo != null) {
                                        numValueOf3 = Integer.valueOf(micInfo.rayksgxt);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (!cdhnwfbx.vmkneqpo(num, numValueOf3)) {
                                        if (micInfo != null) {
                                        }
                                        sudGameFragment.cmdkheqj = numValueOf4;
                                        if (numValueOf4 != null) {
                                            sudGameFragment.ircdkpjt().rmdnweqx(numValueOf4.intValue());
                                        }
                                    }
                                }
                            }
                        }
                    } else if (micInfo2 != null) {
                        strCmnpsoju = micInfo2.cmnpsoju();
                        rayksgxt rayksgxtVar6 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                            sudGameFragment.cmdkheqj = -1;
                            sudGameFragment.ircdkpjt().irdyhqob(micInfo2.rayksgxt);
                        } else {
                            if (micInfo != null) {
                                strCmnpsoju2 = micInfo.cmnpsoju();
                            } else {
                                strCmnpsoju2 = null;
                            }
                            rayksgxt rayksgxtVar7 = StringExtKt.vmkneqpo;
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                                if (micInfo != null) {
                                    numValueOf = Integer.valueOf(micInfo.rayksgxt);
                                } else {
                                    numValueOf = null;
                                }
                                if (micInfo2 != null) {
                                    numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                                } else {
                                    numValueOf2 = null;
                                }
                                if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                    num = sudGameFragment.cmdkheqj;
                                    if (micInfo != null) {
                                        numValueOf3 = Integer.valueOf(micInfo.rayksgxt);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (!cdhnwfbx.vmkneqpo(num, numValueOf3)) {
                                        if (micInfo != null) {
                                        }
                                        sudGameFragment.cmdkheqj = numValueOf4;
                                        if (numValueOf4 != null) {
                                            sudGameFragment.ircdkpjt().rmdnweqx(numValueOf4.intValue());
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (micInfo != null) {
                            strCmnpsoju2 = micInfo.cmnpsoju();
                        } else {
                            strCmnpsoju2 = null;
                        }
                        rayksgxt rayksgxtVar8 = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strCmnpsoju2, "YES")) {
                            if (micInfo != null) {
                                numValueOf = Integer.valueOf(micInfo.rayksgxt);
                            } else {
                                numValueOf = null;
                            }
                            if (micInfo2 != null) {
                                numValueOf2 = Integer.valueOf(micInfo2.rayksgxt);
                            } else {
                                numValueOf2 = null;
                            }
                            if (!cdhnwfbx.vmkneqpo(numValueOf, numValueOf2)) {
                                num = sudGameFragment.cmdkheqj;
                                if (micInfo != null) {
                                    numValueOf3 = Integer.valueOf(micInfo.rayksgxt);
                                } else {
                                    numValueOf3 = null;
                                }
                                if (!cdhnwfbx.vmkneqpo(num, numValueOf3)) {
                                    if (micInfo != null) {
                                    }
                                    sudGameFragment.cmdkheqj = numValueOf4;
                                    if (numValueOf4 != null) {
                                        sudGameFragment.ircdkpjt().rmdnweqx(numValueOf4.intValue());
                                    }
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        irmysgfb();
        super.onDestroy();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        irmysgfb();
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        this.irdyhqob = false;
        if (ivhnwsfx.cmnpsoju.vmkneqpo().isEmpty()) {
            return;
        }
        ircdkpjt().rmykpgbt = true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}