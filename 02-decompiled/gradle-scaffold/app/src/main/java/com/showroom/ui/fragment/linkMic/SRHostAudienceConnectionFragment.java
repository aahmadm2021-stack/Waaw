package com.showroom.ui.fragment.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import akeqsjxt.ameqpsol;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.showroom.MicMode;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.rcdynqst;
import irckwqgf.rmykpgbt;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Co-Host / Slave / Audience View
 * Detected Roles: Room Slave / Co-Host / Audience Perspective
 * Domain Role Signals: voiceroom
 */

public final class SRHostAudienceConnectionFragment extends BaseFragment<rcdynqst> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final void ircdkpjt(SRHostAudienceConnectionFragment sRHostAudienceConnectionFragment) {
        sRHostAudienceConnectionFragment.getClass();
        FragmentActivity fragmentActivityRequireActivity = sRHostAudienceConnectionFragment.requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, -1);
        vrmdykexVar.irdyhqob(sRHostAudienceConnectionFragment.getString(R.string.showroom_text_confirm_disable_connect_title));
        vrmdykexVar.adhwqgfj(sRHostAudienceConnectionFragment.getString(R.string.showroom_text_all_pending_requests));
        vrmdykexVar.irdyhqob = new com.showroom.ui.fragment.linkMic.vmkneqpo(sRHostAudienceConnectionFragment);
        vrmdykexVar.show();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_host_audience_connection, (ViewGroup) null, false);
        int i = R.id.barrierConnectionContent;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrierConnectionContent, constraintLayoutInflate) != null) {
            i = R.id.ilAudienceCallInContent;
            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ilAudienceCallInContent, constraintLayoutInflate);
            if (linearLayoutIcdkqoxt != null) {
                int i2 = R.id.butChange;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butChange, linearLayoutIcdkqoxt);
                if (textViewIcdkqoxt != null) {
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butDisableConnection, linearLayoutIcdkqoxt);
                    if (textViewIcdkqoxt2 == null) {
                        i2 = R.id.butDisableConnection;
                    } else if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvPictureInPictureWindow, linearLayoutIcdkqoxt) != null) {
                        ameqpsol ameqpsolVar = new ameqpsol(linearLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
                        LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ilChatRoomContent, constraintLayoutInflate);
                        if (linearLayoutIcdkqoxt2 != null) {
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butChange, linearLayoutIcdkqoxt2);
                            if (textViewIcdkqoxt3 != null) {
                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butDisableConnection, linearLayoutIcdkqoxt2);
                                if (textViewIcdkqoxt4 != null) {
                                    i2 = R.id.llPersonCount;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llPersonCount, linearLayoutIcdkqoxt2) != null) {
                                        i2 = R.id.tvFourPerson;
                                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvFourPerson, linearLayoutIcdkqoxt2);
                                        if (textViewIcdkqoxt5 != null) {
                                            i2 = R.id.tvSixPerson;
                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvSixPerson, linearLayoutIcdkqoxt2);
                                            if (textViewIcdkqoxt6 != null) {
                                                i2 = R.id.tvTenPerson;
                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTenPerson, linearLayoutIcdkqoxt2);
                                                if (textViewIcdkqoxt7 != null) {
                                                    akeqsjxt.cmnpsoju cmnpsojuVar = new akeqsjxt.cmnpsoju(linearLayoutIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, 1);
                                                    i = R.id.tvAudienceCallInDescription;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAudienceCallInDescription, constraintLayoutInflate) != null) {
                                                        i = R.id.tvAudienceCallInTitle;
                                                        TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAudienceCallInTitle, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt8 != null) {
                                                            i = R.id.tvChatRoomDescription;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvChatRoomDescription, constraintLayoutInflate) != null) {
                                                                i = R.id.tvChatRoomTitle;
                                                                TextView textViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvChatRoomTitle, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt9 != null) {
                                                                    i = R.id.vAudienceCallIn;
                                                                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vAudienceCallIn, constraintLayoutInflate);
                                                                    if (constraintLayoutIcdkqoxt != null) {
                                                                        i = R.id.vAudienceCallInSelected;
                                                                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vAudienceCallInSelected, constraintLayoutInflate);
                                                                        if (viewIcdkqoxt != null) {
                                                                            i = R.id.vChatRoom;
                                                                            ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vChatRoom, constraintLayoutInflate);
                                                                            if (constraintLayoutIcdkqoxt2 != null) {
                                                                                i = R.id.vChatRoomSelected;
                                                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vChatRoomSelected, constraintLayoutInflate);
                                                                                if (viewIcdkqoxt2 != null) {
                                                                                    return new rcdynqst(constraintLayoutInflate, ameqpsolVar, cmnpsojuVar, textViewIcdkqoxt8, textViewIcdkqoxt9, constraintLayoutIcdkqoxt, viewIcdkqoxt, constraintLayoutIcdkqoxt2, viewIcdkqoxt2);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i2 = R.id.butDisableConnection;
                                }
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutIcdkqoxt2.getResources().getResourceName(i2)));
                        }
                        i = R.id.ilChatRoomContent;
                    } else {
                        i2 = R.id.tvPictureInPictureWindow;
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutIcdkqoxt.getResources().getResourceName(i2)));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final SRLinkMicViewModel irmysgfb() {
        return (SRLinkMicViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        SRLinkMicViewModel sRLinkMicViewModelIrmysgfb = irmysgfb();
        sRLinkMicViewModelIrmysgfb.neqsfblt.ihpsofjb(Boolean.FALSE);
        SRLinkMicViewModel sRLinkMicViewModelIrmysgfb2 = irmysgfb();
        sRLinkMicViewModelIrmysgfb2.neqsfblt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    DialogFragment parentFragment = SRHostAudienceConnectionFragment.this.getParentFragment();
                    DialogFragment dialogFragment = parentFragment instanceof DialogFragment ? parentFragment : null;
                    if (dialogFragment != null) {
                        dialogFragment.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                MicMode micMode2 = micMode;
                SRHostAudienceConnectionFragment sRHostAudienceConnectionFragment = SRHostAudienceConnectionFragment.this;
                sRHostAudienceConnectionFragment.vrahqpbl().cmnpsoju.ameqpsol.setEnabled(micMode2 == MicMode.adhwqgfj && cdhnwfbx.vmkneqpo(sRHostAudienceConnectionFragment.irmysgfb().rmdnweqx, Boolean.TRUE));
                sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.rayksgxt.setEnabled(micMode2.vmkneqpo());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends Boolean, ? extends Boolean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
                SRHostAudienceConnectionFragment sRHostAudienceConnectionFragment = SRHostAudienceConnectionFragment.this;
                sRHostAudienceConnectionFragment.vrahqpbl().cmnpsoju.ameqpsol.setEnabled(sRHostAudienceConnectionFragment.irmysgfb().vrdkhpbx.rayksgxt() == MicMode.adhwqgfj && cdhnwfbx.vmkneqpo(sRHostAudienceConnectionFragment.irmysgfb().rmdnweqx, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ihpsofjb.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment.setLiveDataObserve.4
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r5v22 */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                MicMode micMode2 = micMode;
                SRHostAudienceConnectionFragment sRHostAudienceConnectionFragment = SRHostAudienceConnectionFragment.this;
                MicMode micMode3 = (MicMode) sRHostAudienceConnectionFragment.irmysgfb().vrdkhpbx.rayksgxt();
                MicMode micMode4 = MicMode.adhwqgfj;
                ?? r5 = micMode2 == micMode4 ? 1 : 0;
                boolean z = !(micMode3 == micMode4 || r5 == 0) || (micMode3 == micMode4 && !cdhnwfbx.vmkneqpo(sRHostAudienceConnectionFragment.irmysgfb().rmdnweqx, Boolean.TRUE));
                boolean z2 = micMode2.vmkneqpo() && micMode3 != micMode2;
                sRHostAudienceConnectionFragment.vrahqpbl().adhwqgfj.setSelected((boolean) r5);
                sRHostAudienceConnectionFragment.vrahqpbl().ikhwpfjl.setSelected((boolean) r5);
                boolean z3 = r5 ^ 1;
                sRHostAudienceConnectionFragment.vrahqpbl().vrmdykex.setSelected(z3);
                sRHostAudienceConnectionFragment.vrahqpbl().irdyhqob.setSelected(z3);
                sRHostAudienceConnectionFragment.vrahqpbl().rayksgxt.setTypeface((Typeface) null, (int) r5);
                sRHostAudienceConnectionFragment.vrahqpbl().ivramyku.setTypeface((Typeface) null, z3 ? 1 : 0);
                hnqsgjbt.adhwqgfj(sRHostAudienceConnectionFragment.vrahqpbl().cmnpsoju.cmnpsoju, (boolean) r5);
                hnqsgjbt.adhwqgfj(sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.ameqpsol, z3);
                sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.ivramyku.setSelected(micMode2 == MicMode.ikhwpfjl);
                sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.adhwqgfj.setSelected(micMode2 == MicMode.vrmdykex);
                sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.ikhwpfjl.setSelected(micMode2 == MicMode.irdyhqob);
                sRHostAudienceConnectionFragment.vrahqpbl().cmnpsoju.rayksgxt.setEnabled(z);
                sRHostAudienceConnectionFragment.vrahqpbl().ameqpsol.cmnpsoju.setEnabled(z2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        hnqsgjbt.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().rcmdsgjl(MicMode.adhwqgfj);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().rcmdsgjl(MicMode.ikhwpfjl);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().cmnpsoju.rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().vrdkhpbx(MicMode.adhwqgfj, Boolean.TRUE);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().cmnpsoju.ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostAudienceConnectionFragment.ircdkpjt(this.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().ameqpsol.rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostAudienceConnectionFragment.ircdkpjt(this.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().ameqpsol.ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().rcmdsgjl(MicMode.ikhwpfjl);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().ameqpsol.adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().rcmdsgjl(MicMode.vrmdykex);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().ameqpsol.ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.irmysgfb().rcmdsgjl(MicMode.irdyhqob);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().ameqpsol.cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.linkMic.SRHostAudienceConnectionFragment$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRLinkMicViewModel sRLinkMicViewModelIrmysgfb = this.rayksgxt.irmysgfb();
                MicMode.vmkneqpo vmkneqpoVar = MicMode.ivramyku;
                sRLinkMicViewModelIrmysgfb.vrdkhpbx((MicMode) sRLinkMicViewModelIrmysgfb.ihpsofjb.rayksgxt(), null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}