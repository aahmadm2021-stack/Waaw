package com.voiceroom.ui.fragment.agency.memberDetails;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cdykhepx;
import rykwsojt.vayknqxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Self / Owner View, Agency / Agent / Celebrity / Official
 * Self / Owner View Signals: wallet
 * Domain Role Signals: voiceroom
 */

public final class AgencyMemberWalletFragment extends BaseFragment<vayknqxu> {
    public static final vmkneqpo vrmdykex = new vmkneqpo(null);
    public final ViewModelLazy ikhwpfjl;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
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
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public AgencyMemberWalletFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$special$$inlined$viewModels$default$2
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
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_member_wallet, (ViewGroup) null, false);
        int i = R.id.btnLin;
        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btnLin, constraintLayoutInflate);
        if (linearLayoutIcdkqoxt != null) {
            i = R.id.coins;
            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.coins, constraintLayoutInflate);
            if (marqueeTextViewIcdkqoxt != null) {
                i = R.id.diamond;
                GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
                if (gradientTextViewIcdkqoxt != null) {
                    i = R.id.diamond_dollar;
                    GradientTextView gradientTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond_dollar, constraintLayoutInflate);
                    if (gradientTextViewIcdkqoxt2 != null) {
                        i = R.id.diamondTitle;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTitle, constraintLayoutInflate) != null) {
                            i = R.id.transfer;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transfer, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.withdrawal;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withdrawal, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    return new vayknqxu(constraintLayoutInflate, linearLayoutIcdkqoxt, marqueeTextViewIcdkqoxt, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomWalletViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                AgencyMemberWalletFragment agencyMemberWalletFragment = this.rayksgxt;
                agencyMemberWalletFragment.vrahqpbl().rayksgxt.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                agencyMemberWalletFragment.vrahqpbl().ivramyku.setText(ivdykwfb.cmnpsoju.irdyhqob(cdykhepxVar2 != null ? cdykhepxVar2.cmnpsoju() : null, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public void onResume() {
        super.onResume();
        ((VoiceRoomWalletViewModel) this.ikhwpfjl.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_salary").withBoolean("isGuild", false).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$initListener$2
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 1).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment$initListener$3
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_transfer").withBoolean("isGuild", false).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("agencyId");
        }
        LinearLayout linearLayout = vrahqpbl().cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        boolean z = false;
        if (userBeanAmeqpsol != null && userBeanAmeqpsol.rkepsjbu()) {
            z = true;
        }
        hnqsgjbt.adhwqgfj(linearLayout, !z);
    }
}