package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.VoiceRoomUserInfoResponse;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.ui.viewmodel.SRMoreUserViewModel;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import dykhpgtu.icdkqoxt;
import irckwqgf.rmykpgbt;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRMoreUserDialog extends BaseDialogFragment<icdkqoxt> {
    public Boolean cmdkheqj;
    public Boolean irdyhqob;
    public VoiceRoomUserInfoResponse ivramyku;
    public Boolean rmdnweqx;
    public vmkneqpo vrmdykex;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRMoreUserDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRMoreUserDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRMoreUserViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRMoreUserDialog$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRMoreUserDialog$special$$inlined$activityViewModels$default$4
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

    public static final class vmkneqpo extends BaseBindingAdapter<Integer, dykhpgtu.ircmdwst> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            TextView textViewInflate = ((com.chad.library.adapter.base.vmkneqpo) this).rweobxtu.inflate(R.layout.dialog_sr_item_rig, viewGroup, false);
            if (textViewInflate == null) {
                throw new NullPointerException("rootView");
            }
            TextView textView = textViewInflate;
            return new dykhpgtu.ircmdwst(textView, textView);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            int iIntValue = ((Number) obj).intValue();
            cdhnwfbx.adhwqgfj(helper, "helper");
            ((dykhpgtu.ircmdwst) helper.ivramyku).cmnpsoju.setText(iIntValue);
        }
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("voiceRoomUserInfoResponse") : null;
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = serializable instanceof VoiceRoomUserInfoResponse ? (VoiceRoomUserInfoResponse) serializable : null;
        this.ivramyku = voiceRoomUserInfoResponse;
        if (voiceRoomUserInfoResponse == null) {
            dismissAllowingStateLoss();
            return;
        }
        this.irdyhqob = null;
        this.cmdkheqj = null;
        this.rmdnweqx = null;
        mdkepoxu().ivramyku.ihpsofjb((Object) null);
        ((icdkqoxt) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        this.vrmdykex = vmkneqpoVar;
        ((icdkqoxt) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vmkneqpoVar);
        vrahqpbl();
        ((icdkqoxt) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 3));
        mdkepoxu().ivramyku.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new rmykpgbt<com.showroom.ui.viewmodel.rmdnweqx, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRMoreUserDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.showroom.ui.viewmodel.rmdnweqx rmdnweqxVar) {
                com.showroom.ui.viewmodel.rmdnweqx rmdnweqxVar2 = rmdnweqxVar;
                if (rmdnweqxVar2 != null) {
                    boolean zEquals = rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.cmnpsoju.vmkneqpo);
                    SRMoreUserDialog sRMoreUserDialog = SRMoreUserDialog.this;
                    if (zEquals) {
                        sRMoreUserDialog.irdyhqob = Boolean.TRUE;
                    } else if (rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.adhwqgfj.vmkneqpo)) {
                        sRMoreUserDialog.irdyhqob = Boolean.FALSE;
                    } else if (rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.ivramyku.vmkneqpo)) {
                        sRMoreUserDialog.cmdkheqj = Boolean.TRUE;
                    } else if (rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.ameqpsol.vmkneqpo)) {
                        sRMoreUserDialog.cmdkheqj = Boolean.FALSE;
                    } else if (rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.vmkneqpo.vmkneqpo)) {
                        sRMoreUserDialog.rmdnweqx = Boolean.TRUE;
                    } else if (rmdnweqxVar2.equals(com.showroom.ui.viewmodel.rmdnweqx.rayksgxt.vmkneqpo)) {
                        sRMoreUserDialog.rmdnweqx = Boolean.FALSE;
                    }
                    sRMoreUserDialog.vrahqpbl();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vmkneqpo vmkneqpoVar2 = this.vrmdykex;
        if (vmkneqpoVar2 != null) {
            ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar2).irdyhqob = new com.beauty.dialog.vmkneqpo(this, 28);
        } else {
            cdhnwfbx.vrdkhpbx("moreUserAdapter");
            throw null;
        }
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_more_user, viewGroup, false);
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
                        return new icdkqoxt(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, buttonIcdkqoxt, recyclerViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final ShowRoomViewModel iadhwegf() {
        return (ShowRoomViewModel) this.rayksgxt.getValue();
    }

    public final SRMoreUserViewModel mdkepoxu() {
        return (SRMoreUserViewModel) this.adhwqgfj.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vrahqpbl() {
        boolean zVmkneqpo;
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
        boolean zVmkneqpo2;
        ArrayList<Integer> arrayList = this.ikhwpfjl;
        arrayList.clear();
        SRCommonRoomInfoBean sRCommonRoomInfoBean = (SRCommonRoomInfoBean) iadhwegf().ikhwpfjl.rayksgxt();
        boolean zBooleanValue = false;
        boolean z = sRCommonRoomInfoBean != null && sRCommonRoomInfoBean.icdkqoxt();
        SRCommonRoomInfoBean sRCommonRoomInfoBean2 = (SRCommonRoomInfoBean) iadhwegf().ikhwpfjl.rayksgxt();
        boolean z2 = sRCommonRoomInfoBean2 != null && sRCommonRoomInfoBean2.ivhgbltu();
        Boolean bool = this.cmdkheqj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = this.ivramyku;
            if (voiceRoomUserInfoResponse2 != null && voiceRoomUserInfoResponse2.irayejlu()) {
                zBooleanValue = true;
            }
        }
        Boolean bool2 = this.irdyhqob;
        if (bool2 != null) {
            zVmkneqpo = bool2.booleanValue();
        } else {
            VoiceRoomUserInfoResponse voiceRoomUserInfoResponse3 = this.ivramyku;
            zVmkneqpo = cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse3 != null ? voiceRoomUserInfoResponse3.rweobxtu() : null, "YES");
        }
        if (z) {
            arrayList.add(R.string.text_kick_user_out_of_room);
        } else if (z2 && (voiceRoomUserInfoResponse = this.ivramyku) != null && !voiceRoomUserInfoResponse.rcwepsjb() && !zBooleanValue) {
            arrayList.add(R.string.text_kick_user_out_of_room);
        }
        if (z) {
            if (zBooleanValue) {
                arrayList.add(R.string.text_remove_admin);
            } else {
                arrayList.add(R.string.text_set_admin);
            }
        }
        if (z || z2) {
            if (zVmkneqpo) {
                arrayList.add(R.string.text_un_ban_on_send_msg);
            } else {
                arrayList.add(R.string.text_ban_on_send_msg);
            }
        }
        if (z || z2) {
            Boolean bool3 = this.rmdnweqx;
            if (bool3 != null) {
                zVmkneqpo2 = bool3.booleanValue();
            } else {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse4 = this.ivramyku;
                zVmkneqpo2 = cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse4 != null ? voiceRoomUserInfoResponse4.rayksgxt() : null, "YES");
            }
            if (zVmkneqpo2) {
                arrayList.add(R.string.text_remove_black_list);
            } else {
                arrayList.add(R.string.text_add_black_list);
            }
        }
        arrayList.add(R.string.text_report_user);
        vmkneqpo vmkneqpoVar = this.vrmdykex;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.vmnepjlt(new ArrayList(arrayList));
        } else {
            cdhnwfbx.vrdkhpbx("moreUserAdapter");
            throw null;
        }
    }
}