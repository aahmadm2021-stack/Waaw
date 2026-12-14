package com.voiceroom.ui.fragment.game;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.cmnpsoju;
import com.voiceroom.ui.viewmodel.game.BalootMicSeatLayoutViewModel;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.vrcyjxtu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class BalootMicSeatLayoutFragment extends BaseFragment<vrcyjxtu> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);

    public static final class cmnpsoju implements rayksgxt<BalootMicSeatLayoutViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public BalootMicSeatLayoutViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.BalootMicSeatLayoutViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final BalootMicSeatLayoutViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            BalootMicSeatLayoutViewModel balootMicSeatLayoutViewModel = this.rayksgxt;
            if (balootMicSeatLayoutViewModel != null) {
                return balootMicSeatLayoutViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(BalootMicSeatLayoutViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$special$$inlined$voiceRoomViewModels$1$1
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_baloot_mic_layout, (ViewGroup) null, false);
        int i = R.id.betting_top_margin;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.betting_top_margin, constraintLayoutInflate) != null) {
            i = R.id.fl_betting;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_betting, constraintLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.iv_betting_minus;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_betting_minus, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_betting_plus;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_betting_plus, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.iv_desk_card;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_desk_card, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.ll_ready_btn;
                            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_ready_btn, constraintLayoutInflate);
                            if (linearLayoutIcdkqoxt != null) {
                                i = R.id.tv_betting_value;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_betting_value, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.tv_ready;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ready, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.tv_start;
                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_start, constraintLayoutInflate);
                                        if (textViewIcdkqoxt3 != null) {
                                            return new vrcyjxtu(constraintLayoutInflate, frameLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, linearLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final BalootMicSeatLayoutViewModel ircdkpjt() {
        return (BalootMicSeatLayoutViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                BalootMicSeatLayoutViewModel balootMicSeatLayoutViewModelIrcdkpjt = this.rayksgxt.ircdkpjt();
                BalootMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar = (BalootMicSeatLayoutViewModel.vmkneqpo) balootMicSeatLayoutViewModelIrcdkpjt.vrmdykex.rayksgxt();
                String str = vmkneqpoVar != null ? vmkneqpoVar.ameqpsol : null;
                Iterator it2 = balootMicSeatLayoutViewModelIrcdkpjt.ikhwpfjl.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (cdhnwfbx.vmkneqpo(((BalootGameRoomInfo.cmnpsoju) it2.next()).vmkneqpo(), str)) {
                        balootMicSeatLayoutViewModelIrcdkpjt.cmdkheqj(i - 1);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                    i++;
                }
                i = -1;
                balootMicSeatLayoutViewModelIrcdkpjt.cmdkheqj(i - 1);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                BalootMicSeatLayoutViewModel balootMicSeatLayoutViewModelIrcdkpjt = this.rayksgxt.ircdkpjt();
                BalootMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar = (BalootMicSeatLayoutViewModel.vmkneqpo) balootMicSeatLayoutViewModelIrcdkpjt.vrmdykex.rayksgxt();
                String str = vmkneqpoVar != null ? vmkneqpoVar.ameqpsol : null;
                Iterator it2 = balootMicSeatLayoutViewModelIrcdkpjt.ikhwpfjl.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    if (cdhnwfbx.vmkneqpo(((BalootGameRoomInfo.cmnpsoju) it2.next()).vmkneqpo(), str)) {
                        balootMicSeatLayoutViewModelIrcdkpjt.cmdkheqj(i + 1);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                    i++;
                }
                i = -1;
                balootMicSeatLayoutViewModelIrcdkpjt.cmdkheqj(i + 1);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                BalootMicSeatLayoutViewModel.cmnpsoju cmnpsojuVar = (BalootMicSeatLayoutViewModel.cmnpsoju) balootMicSeatLayoutFragment.ircdkpjt().rmdnweqx.rayksgxt();
                balootMicSeatLayoutFragment.ircdkpjt().irdyhqob(!(cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo : false));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strCmnpsoju;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                BalootMicSeatLayoutViewModel balootMicSeatLayoutViewModelIrcdkpjt = this.rayksgxt.ircdkpjt();
                VoiceRoomService.cmnpsoju cmnpsojuVar = balootMicSeatLayoutViewModelIrcdkpjt.ivramyku;
                if (cmnpsojuVar != null && (strCmnpsoju = cmnpsojuVar.cmnpsoju()) != null) {
                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().dynepgxu(strCmnpsoju), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, true, 23), balootMicSeatLayoutViewModelIrcdkpjt.rayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ircdkpjt().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<BalootMicSeatLayoutViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BalootMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar) {
                BalootMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                vrcyjxtu vrcyjxtuVarVrahqpbl = balootMicSeatLayoutFragment.vrahqpbl();
                vrcyjxtuVarVrahqpbl.ikhwpfjl.setText(vmkneqpoVar2.ameqpsol);
                balootMicSeatLayoutFragment.vrahqpbl().ameqpsol.setEnabled(vmkneqpoVar2.vmkneqpo);
                balootMicSeatLayoutFragment.vrahqpbl().rayksgxt.setEnabled(vmkneqpoVar2.cmnpsoju);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                TextView textView = balootMicSeatLayoutFragment.vrahqpbl().irdyhqob;
                cdhnwfbx.ivramyku(textView, "mBinding.tvStart");
                cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(textView, it.booleanValue());
                ImageView imageView = balootMicSeatLayoutFragment.vrahqpbl().ameqpsol;
                cdhnwfbx.ivramyku(imageView, "mBinding.ivBettingMinus");
                hnqsgjbt.adhwqgfj(imageView, it.booleanValue());
                ImageView imageView2 = balootMicSeatLayoutFragment.vrahqpbl().rayksgxt;
                cdhnwfbx.ivramyku(imageView2, "mBinding.ivBettingPlus");
                hnqsgjbt.adhwqgfj(imageView2, it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer it = num;
                TextView textView = this.rayksgxt.vrahqpbl().vrmdykex;
                cdhnwfbx.ivramyku(textView, "mBinding.tvReady");
                cdhnwfbx.ivramyku(it, "it");
                int iIntValue = it.intValue();
                boolean z = false;
                if (iIntValue >= 0 && iIntValue < 4) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(textView, z);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<BalootMicSeatLayoutViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BalootMicSeatLayoutViewModel.cmnpsoju cmnpsojuVar) {
                BalootMicSeatLayoutViewModel.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setEnabled(cmnpsojuVar2.cmnpsoju <= 0);
                boolean z = cmnpsojuVar2.vmkneqpo;
                int i = cmnpsojuVar2.cmnpsoju;
                if (z) {
                    balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setBackgroundResource(R.drawable.voiceroom_baloot_btn_ready_cancel);
                    if (i > 0) {
                        balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_cancel_second), Arrays.copyOf(new Object[]{String.valueOf(i)}, 1)));
                    } else {
                        balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_cancel));
                    }
                } else {
                    balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setBackgroundResource(R.drawable.voiceroom_baloot_btn_ready);
                    if (i > 0) {
                        balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_ready_second), Arrays.copyOf(new Object[]{String.valueOf(i)}, 1)));
                    } else {
                        balootMicSeatLayoutFragment.vrahqpbl().vrmdykex.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_ready));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmykpgbt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                vrcyjxtu vrcyjxtuVarVrahqpbl = this.rayksgxt.vrahqpbl();
                cdhnwfbx.ivramyku(it, "it");
                vrcyjxtuVarVrahqpbl.irdyhqob.setEnabled(it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ihpsofjb.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                FrameLayout frameLayout = balootMicSeatLayoutFragment.vrahqpbl().cmnpsoju;
                cdhnwfbx.ivramyku(frameLayout, "mBinding.flBetting");
                hnqsgjbt.adhwqgfj(frameLayout, !bool2.booleanValue());
                ImageView imageView = balootMicSeatLayoutFragment.vrahqpbl().ivramyku;
                cdhnwfbx.ivramyku(imageView, "mBinding.ivDeskCard");
                hnqsgjbt.adhwqgfj(imageView, !bool2.booleanValue());
                LinearLayout linearLayout = balootMicSeatLayoutFragment.vrahqpbl().adhwqgfj;
                cdhnwfbx.ivramyku(linearLayout, "mBinding.llReadyBtn");
                hnqsgjbt.cmnpsoju(linearLayout, bool2.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrdkhpbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatLayoutFragment$initView$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    BalootMicSeatLayoutFragment balootMicSeatLayoutFragment = this.rayksgxt;
                    balootMicSeatLayoutFragment.ircdkpjt().vrdkhpbx.ihpsofjb((Object) null);
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager childFragmentManager = balootMicSeatLayoutFragment.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = balootMicSeatLayoutFragment.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}