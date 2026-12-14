package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomUserInfoResponse;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomMoreUserViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import rykwsojt.ivrhnwfl;
import rykwsojt.rhneqgoj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomMoreUserDialog extends BaseDialogFragment<rhneqgoj> {
    public VoiceRoomUserInfoResponse adhwqgfj;
    public final cmnpsoju rayksgxt = new cmnpsoju(this);
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMoreUserDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMoreUserDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ArrayList<Integer> ikhwpfjl = new ArrayList<>();

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMoreUserViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMoreUserViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMoreUserViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMoreUserViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMoreUserViewModel voiceRoomMoreUserViewModel = this.rayksgxt;
            if (voiceRoomMoreUserViewModel != null) {
                return voiceRoomMoreUserViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomMoreUserViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMoreUserDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class vmkneqpo extends BaseBindingAdapter<Integer, ivrhnwfl> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            return ivrhnwfl.vmkneqpo(((com.chad.library.adapter.base.vmkneqpo) this).rweobxtu, viewGroup);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            int iIntValue = ((Number) obj).intValue();
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            ((ivrhnwfl) helper.ivramyku).cmnpsoju.setText(iIntValue);
        }
    }

    public final void bindData() {
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("voiceRoomUserInfoResponse") : null;
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(serializable, "null cannot be cast to non-null type com.net.retrofit.bean.VoiceRoomUserInfoResponse");
        this.adhwqgfj = (VoiceRoomUserInfoResponse) serializable;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
        ArrayList<Integer> arrayList = this.ikhwpfjl;
        if (voiceRoomInfoBean == null || !voiceRoomInfoBean.ivmyhnfx()) {
            VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
            if (voiceRoomInfoBean2 != null && voiceRoomInfoBean2.cmhnepox() && (voiceRoomUserInfoResponse = this.adhwqgfj) != null && !voiceRoomUserInfoResponse.rcwepsjb() && (voiceRoomUserInfoResponse2 = this.adhwqgfj) != null && !voiceRoomUserInfoResponse2.irayejlu()) {
                arrayList.add(R.string.text_kick_user_out_of_room);
            }
        } else {
            arrayList.add(R.string.text_kick_user_out_of_room);
        }
        VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
        if (voiceRoomInfoBean3 != null && voiceRoomInfoBean3.ivmyhnfx()) {
            VoiceRoomUserInfoResponse voiceRoomUserInfoResponse3 = this.adhwqgfj;
            if (voiceRoomUserInfoResponse3 == null || !voiceRoomUserInfoResponse3.irayejlu()) {
                arrayList.add(R.string.text_set_admin);
            } else {
                arrayList.add(R.string.text_remove_admin);
            }
        }
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse4 = this.adhwqgfj;
        String strRayksgxt = voiceRoomUserInfoResponse4 != null ? voiceRoomUserInfoResponse4.rayksgxt() : null;
        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRayksgxt, "YES")) {
            arrayList.add(R.string.text_remove_black_list);
        } else {
            arrayList.add(R.string.text_add_black_list);
        }
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse5 = this.adhwqgfj;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse5 != null ? voiceRoomUserInfoResponse5.rweobxtu() : null, "YES")) {
            arrayList.add(R.string.text_un_ban_on_send_msg);
        } else {
            arrayList.add(R.string.text_ban_on_send_msg);
        }
        arrayList.add(R.string.text_report_user);
        ((rhneqgoj) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        ((rhneqgoj) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vmkneqpoVar);
        vmkneqpoVar.vmnepjlt(arrayList);
        ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar).irdyhqob = new com.voiceroom.ui.dialog.vmkneqpo(this, 3);
        ((rhneqgoj) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new vrmdykex(this, 5));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_user_info_more, viewGroup, false);
        int i = R.id.bvVoiceRoomGift;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvVoiceRoomGift, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.view;
            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.voice_room_btn_dialog_user_more_rig;
                Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_dialog_user_more_rig, constraintLayoutInflate);
                if (buttonIcdkqoxt != null) {
                    i = R.id.voice_room_rv_dialog_user_more_rig;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_dialog_user_more_rig, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        return new rhneqgoj(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, buttonIcdkqoxt, recyclerViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomMoreUserViewModel iadhwegf() {
        return (VoiceRoomMoreUserViewModel) this.rayksgxt.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final VoiceRoomViewModel vrahqpbl() {
        return (VoiceRoomViewModel) this.ivramyku.getValue();
    }
}