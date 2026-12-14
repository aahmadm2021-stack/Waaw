package com.voiceroom.ui.fragment.cp;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.SVGAImageView2;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.CPProposeInviteAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.cmnpsoju;
import com.voiceroom.ui.dialog.cp.InviteCpAcceptDialog;
import com.voiceroom.ui.dialog.cp.InviteCpProposeDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.cp.CPMicSeatLayoutViewModel;
import dkwegfbl.vmkneqpo;
import irckwqgf.rachnptu;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.amdnobxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class CPMicSeatLayoutFragment extends BaseFragment<amdnobxt> {
    public CPMicSeatLayoutViewModel.vmkneqpo cmdkheqj;
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public final ameqpsol vrmdykex = new ameqpsol(this);
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$special$$inlined$voiceRoomViewModels$2$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r2;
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

    public static final class cmnpsoju implements kotlin.rayksgxt<CPMicSeatLayoutViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public CPMicSeatLayoutViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.cp.CPMicSeatLayoutViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final CPMicSeatLayoutViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            CPMicSeatLayoutViewModel cPMicSeatLayoutViewModel = this.rayksgxt;
            if (cPMicSeatLayoutViewModel != null) {
                return cPMicSeatLayoutViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(CPMicSeatLayoutViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r2;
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_cp_mic_layout, (ViewGroup) null, false);
        int i = R.id.svga_cp;
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_cp, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            i = R.id.svga_top_margin;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_top_margin, constraintLayoutInflate) != null) {
                return new amdnobxt(constraintLayoutInflate, sVGAImageView2Icdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final CPMicSeatLayoutViewModel ircdkpjt() {
        return (CPMicSeatLayoutViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                VoiceRoomInfoBean.MicInfo micInfo;
                VoiceRoomInfoBean.User userIvramyku;
                Object next;
                VoiceRoomInfoBean.User userIvramyku2;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                CPMicSeatLayoutFragment cPMicSeatLayoutFragment = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) cPMicSeatLayoutFragment.irdyhqob.getValue()).adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean == null || !voiceRoomInfoBean.ivmyhnfx()) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_cp_invite_no_owner);
                } else {
                    Iterable iterable = (List) ((VoiceRoomMicViewModel) cPMicSeatLayoutFragment.vrmdykex.getValue()).vrmdykex.rayksgxt();
                    Object obj = null;
                    List listCmykqsjt = iterable != null ? kotlin.collections.neqsfblt.cmykqsjt(iterable, 2) : null;
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
                    if (listCmykqsjt != null) {
                        Iterator it2 = ((Iterable) listCmykqsjt).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                        } while (cdhnwfbx.vmkneqpo(userIvramyku2 != null ? userIvramyku2.getId() : null, id));
                        micInfo = (VoiceRoomInfoBean.MicInfo) next;
                    } else {
                        micInfo = null;
                    }
                    if (micInfo == null) {
                        ikhwpfjl.vmkneqpo(R.string.voiceroom_build_cp_np_on_mic);
                    } else if (listCmykqsjt != null) {
                        for (Object obj2 : (Iterable) listCmykqsjt) {
                            VoiceRoomInfoBean.User userIvramyku3 = ((VoiceRoomInfoBean.MicInfo) obj2).ivramyku();
                            if (!cdhnwfbx.vmkneqpo(userIvramyku3 != null ? userIvramyku3.getId() : null, id)) {
                                obj = obj2;
                                break;
                            }
                        }
                        VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) obj;
                        if (micInfo2 != null && (userIvramyku = micInfo2.ivramyku()) != null) {
                            CPMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar = new CPMicSeatLayoutViewModel.vmkneqpo(userIvramyku, 0L, null, 6, null);
                            cPMicSeatLayoutFragment.cmdkheqj = vmkneqpoVar;
                            cPMicSeatLayoutFragment.ircdkpjt().irdyhqob(vmkneqpoVar);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().cmnpsoju.rmdnweqx("cp_mic_seat_anim.svga");
        ((VoiceRoomMicViewModel) this.vrmdykex.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$initView$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:12:0x0029  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                boolean z;
                List<? extends VoiceRoomInfoBean.MicInfo> it = list;
                cdhnwfbx.ivramyku(it, "it");
                VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.ivhgbltu(it, 0);
                if ((micInfo != null ? micInfo.ivramyku() : null) != null) {
                    VoiceRoomInfoBean.MicInfo micInfo2 = (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.ivhgbltu(it, 1);
                    z = (micInfo2 != null ? micInfo2.ivramyku() : null) != null;
                }
                CPMicSeatLayoutFragment cPMicSeatLayoutFragment = this.rayksgxt;
                hnqsgjbt.adhwqgfj(cPMicSeatLayoutFragment.vrahqpbl().cmnpsoju, z);
                if (z) {
                    if (!cPMicSeatLayoutFragment.vrahqpbl().cmnpsoju.ivramyku) {
                        cPMicSeatLayoutFragment.vrahqpbl().cmnpsoju.ivramyku();
                    }
                } else if (cPMicSeatLayoutFragment.vrahqpbl().cmnpsoju.ivramyku) {
                    cPMicSeatLayoutFragment.vrahqpbl().cmnpsoju.irdyhqob(false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<CPProposeInviteAttachment.CPProposeInviteBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean) {
                CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean2 = cPProposeInviteBean;
                if (cPProposeInviteBean2 != null) {
                    InviteCpAcceptDialog.vmkneqpo vmkneqpoVar = InviteCpAcceptDialog.adhwqgfj;
                    CPMicSeatLayoutFragment cPMicSeatLayoutFragment = this.rayksgxt;
                    FragmentManager parentFragmentManager = cPMicSeatLayoutFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    vmkneqpoVar.getClass();
                    InviteCpAcceptDialog inviteCpAcceptDialog = new InviteCpAcceptDialog();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("InviteCpAcceptData", cPProposeInviteBean2);
                    inviteCpAcceptDialog.setArguments(bundle);
                    inviteCpAcceptDialog.show(parentFragmentManager, "InviteCpAcceptDialog");
                    cPMicSeatLayoutFragment.ircdkpjt().adhwqgfj.ihpsofjb((Object) null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<CPMicSeatLayoutViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CPMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar) {
                CPMicSeatLayoutViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                final CPMicSeatLayoutFragment cPMicSeatLayoutFragment = this.rayksgxt;
                if (cdhnwfbx.vmkneqpo(cPMicSeatLayoutFragment.cmdkheqj, vmkneqpoVar2)) {
                    cPMicSeatLayoutFragment.cmdkheqj = null;
                    if (vmkneqpoVar2 != null ? cdhnwfbx.vmkneqpo(vmkneqpoVar2.ameqpsol, Boolean.TRUE) : false) {
                        VoiceRoomInfoBean.User user = vmkneqpoVar2.vmkneqpo;
                        InviteCpProposeDialog inviteCpProposeDialog = new InviteCpProposeDialog();
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("user", user);
                        inviteCpProposeDialog.setArguments(bundle);
                        inviteCpProposeDialog.ikhwpfjl = new rachnptu<String, String, String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$showProposeDialog$1$2
                            {
                                super(3);
                            }

                            @Override // irckwqgf.rachnptu
                            public final kotlin.cdhnwfbx vrdkhpbx(String str, String str2, String str3) {
                                String userId = str;
                                String itemId = str2;
                                String roomId = str3;
                                cdhnwfbx.adhwqgfj(userId, "userId");
                                cdhnwfbx.adhwqgfj(itemId, "itemId");
                                cdhnwfbx.adhwqgfj(roomId, "roomId");
                                cPMicSeatLayoutFragment.ircdkpjt().cmdkheqj(userId, itemId, roomId);
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        inviteCpProposeDialog.show(cPMicSeatLayoutFragment.getParentFragmentManager(), "InviteCpProposeDialog");
                    } else {
                        ikhwpfjl.vmkneqpo(R.string.voiceroom_build_cp_had_cp_tips);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPMicSeatLayoutFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    CPMicSeatLayoutFragment cPMicSeatLayoutFragment = this.rayksgxt;
                    cPMicSeatLayoutFragment.ircdkpjt().vrmdykex.ihpsofjb((Object) null);
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager childFragmentManager = cPMicSeatLayoutFragment.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = cPMicSeatLayoutFragment.getChildFragmentManager();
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