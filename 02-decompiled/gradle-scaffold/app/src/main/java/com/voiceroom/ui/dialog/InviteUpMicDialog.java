package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.InviteUpMicListResponse;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.ui.adapter.InviteApplyUpMicAdapter;
import com.voiceroom.ui.viewmodel.InviteUpMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rykwsojt.radkhqsb;

public final class InviteUpMicDialog extends BaseDialogFragment<radkhqsb> {
    public static final vmkneqpo irdyhqob = new vmkneqpo(null);
    public int adhwqgfj;
    public final InviteApplyUpMicAdapter ikhwpfjl;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;
    public int vrmdykex;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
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

    public InviteUpMicDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(InviteUpMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.ikhwpfjl = new InviteApplyUpMicAdapter();
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        this.vrmdykex = arguments != null ? arguments.getInt("key_select_mic_num") : 0;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) this.ivramyku.getValue()).adhwqgfj.rayksgxt();
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            dismissAllowingStateLoss();
            return;
        }
        iadhwegf().ivramyku = strVmnepjlt;
        RecyclerView recyclerView = ((radkhqsb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        InviteApplyUpMicAdapter inviteApplyUpMicAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(inviteApplyUpMicAdapter);
        iadhwegf().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ((radkhqsb) ((BaseDialogFragment) InviteUpMicDialog.this).mBinding).ivramyku.setText(Html.fromHtml(String.format(StringExtKt.rayksgxt(R.string.voiceroom_invite_user_title), Arrays.copyOf(new Object[]{str}, 1))));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<InviteUpMicListResponse.User, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(InviteUpMicListResponse.User user) {
                InviteUpMicListResponse.User user2 = user;
                InviteUpMicDialog inviteUpMicDialog = InviteUpMicDialog.this;
                List list = ((com.chad.library.adapter.base.vmkneqpo) inviteUpMicDialog.ikhwpfjl).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "mInviteApplyUpMicAdapter.data");
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((InviteUpMicListResponse.User) it.next()).adhwqgfj(), user2.adhwqgfj())) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    inviteUpMicDialog.ikhwpfjl.ivhgbltu(i);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<InviteUpMicListResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.InviteUpMicDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(InviteUpMicListResponse inviteUpMicListResponse) {
                InviteUpMicListResponse inviteUpMicListResponse2 = inviteUpMicListResponse;
                InviteUpMicDialog inviteUpMicDialog = InviteUpMicDialog.this;
                ((radkhqsb) ((BaseDialogFragment) inviteUpMicDialog).mBinding).rayksgxt.ihpsofjb(true);
                InviteApplyUpMicAdapter inviteApplyUpMicAdapter2 = inviteUpMicDialog.ikhwpfjl;
                if (((com.chad.library.adapter.base.vmkneqpo) inviteApplyUpMicAdapter2).myweqsfj == null) {
                    inviteApplyUpMicAdapter2.rweobxtu(((radkhqsb) ((BaseDialogFragment) inviteUpMicDialog).mBinding).ameqpsol, R.layout.voiceroom_empty_no_list);
                }
                List listAmeqpsol = inviteUpMicListResponse2 != null ? inviteUpMicListResponse2.ameqpsol() : null;
                Collection collection = (Collection) listAmeqpsol;
                boolean z = collection == null || collection.isEmpty() || !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(inviteUpMicListResponse2.vmkneqpo(), Boolean.TRUE);
                if (inviteUpMicDialog.adhwqgfj == 0) {
                    inviteApplyUpMicAdapter2.vmnepjlt(listAmeqpsol);
                } else if (collection != null && !collection.isEmpty()) {
                    inviteApplyUpMicAdapter2.ameqpsol(collection);
                }
                if (z) {
                    inviteApplyUpMicAdapter2.ircmdwst(true);
                } else {
                    inviteApplyUpMicAdapter2.rachnptu();
                }
                inviteUpMicDialog.adhwqgfj = ((com.chad.library.adapter.base.vmkneqpo) inviteApplyUpMicAdapter2).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ivramyku(this.adhwqgfj);
        ((radkhqsb) ((BaseDialogFragment) this).mBinding).rayksgxt.idwesgbx = new ikhwpfjl(this);
        ((com.chad.library.adapter.base.vmkneqpo) inviteApplyUpMicAdapter).rmdnweqx = new ikhwpfjl(this);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_invite_up_mic, (ViewGroup) null, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_waiting_member_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_waiting_member_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.srl_apply_up_mic_list;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_apply_up_mic_list, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    i = R.id.tv_title;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.view;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            return new radkhqsb(viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final InviteUpMicViewModel iadhwegf() {
        return (InviteUpMicViewModel) this.rayksgxt.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}