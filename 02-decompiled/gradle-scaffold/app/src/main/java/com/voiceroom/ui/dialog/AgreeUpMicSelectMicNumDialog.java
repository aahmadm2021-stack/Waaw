package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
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
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.ApplyUpMicListResponse;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.SelectMicAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rykwsojt.ivaynext;

public final class AgreeUpMicSelectMicNumDialog extends BaseDialogFragment<ivaynext> {
    public static final vmkneqpo irdyhqob = new vmkneqpo(null);
    public final ameqpsol adhwqgfj;
    public final SelectMicAdapter ikhwpfjl;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;
    public ApplyUpMicListResponse.User vrmdykex;

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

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

    public AgreeUpMicSelectMicNumDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.adhwqgfj.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog$special$$inlined$viewModels$default$2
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
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.adhwqgfj = new ameqpsol(this);
        this.ikhwpfjl = new SelectMicAdapter();
    }

    public static final void vrahqpbl(AgreeUpMicSelectMicNumDialog agreeUpMicSelectMicNumDialog, String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null) {
            return;
        }
        RecyclerView recyclerView = ((ivaynext) ((BaseDialogFragment) agreeUpMicSelectMicNumDialog).mBinding).ameqpsol;
        Context context = recyclerView.getContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(context, "context");
        Serializable serializable = seatsTypeVmkneqpo.vrmdykex;
        RecyclerView.LayoutManager layoutManagerInvoke = serializable != null ? (RecyclerView.LayoutManager) serializable.invoke(context) : null;
        if (layoutManagerInvoke == null) {
            Context context2 = recyclerView.getContext();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(context2, "context");
            layoutManagerInvoke = seatsTypeVmkneqpo.ikhwpfjl.invoke(context2);
        }
        recyclerView.setLayoutManager(layoutManagerInvoke);
    }

    public final void bindData() {
        ViewModelLazy viewModelLazy = this.ivramyku;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            dismissAllowingStateLoss();
            return;
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("key_user") : null;
        ApplyUpMicListResponse.User user = serializable instanceof ApplyUpMicListResponse.User ? (ApplyUpMicListResponse.User) serializable : null;
        this.vrmdykex = user;
        if (user == null) {
            dismissAllowingStateLoss();
            return;
        }
        ((com.voiceroom.ui.viewmodel.adhwqgfj) this.rayksgxt.getValue()).ivramyku = strVmnepjlt;
        TextView textView = ((ivaynext) ((BaseDialogFragment) this).mBinding).adhwqgfj;
        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_agree_someone_on_mic);
        ApplyUpMicListResponse.User user2 = this.vrmdykex;
        textView.setText(Html.fromHtml(String.format(strRayksgxt, Arrays.copyOf(new Object[]{user2 != null ? user2.ivramyku() : null}, 1))));
        RecyclerView recyclerView = ((ivaynext) ((BaseDialogFragment) this).mBinding).ameqpsol;
        SelectMicAdapter selectMicAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(selectMicAdapter);
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean2) {
                AgreeUpMicSelectMicNumDialog.vrahqpbl(AgreeUpMicSelectMicNumDialog.this, voiceRoomInfoBean2.rcmdsgjl());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) this.adhwqgfj.getValue()).vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                String strRcmdsgjl;
                ArrayList arrayList;
                List<? extends VoiceRoomInfoBean.MicInfo> list2 = list;
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                vmkneqpo vmkneqpoVar2 = AgreeUpMicSelectMicNumDialog.irdyhqob;
                AgreeUpMicSelectMicNumDialog agreeUpMicSelectMicNumDialog = AgreeUpMicSelectMicNumDialog.this;
                VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) ((VoiceRoomViewModel) agreeUpMicSelectMicNumDialog.ivramyku.getValue()).adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean2 == null || (strRcmdsgjl = voiceRoomInfoBean2.rcmdsgjl()) == null) {
                    strRcmdsgjl = "";
                }
                vmkneqpoVar.getClass();
                boolean zIvramyku = SeatsType.vmkneqpo.ivramyku(strRcmdsgjl);
                if (list2 != null) {
                    Iterable<VoiceRoomInfoBean.MicInfo> iterable = (Iterable) list2;
                    arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable, 10));
                    for (VoiceRoomInfoBean.MicInfo micInfo : iterable) {
                        arrayList.add((zIvramyku && micInfo.rayksgxt == 0) ? new com.voiceroom.bean.cdhnwfbx(StringExtKt.rayksgxt(R.string.voiceroom_text_host), micInfo) : new com.voiceroom.bean.cdhnwfbx(String.valueOf(micInfo.rayksgxt + 1), micInfo));
                    }
                } else {
                    arrayList = null;
                }
                SelectMicAdapter selectMicAdapter2 = agreeUpMicSelectMicNumDialog.ikhwpfjl;
                selectMicAdapter2.vmnepjlt(arrayList);
                selectMicAdapter2.irneqjbt(-1);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) selectMicAdapter).rmdnweqx = new com.voiceroom.ui.dialog.vmkneqpo(this, 0);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivaynext) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgreeUpMicSelectMicNumDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivaynext) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AgreeUpMicSelectMicNumDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgreeUpMicSelectMicNumDialog agreeUpMicSelectMicNumDialog = AgreeUpMicSelectMicNumDialog.this;
                SelectMicAdapter selectMicAdapter2 = agreeUpMicSelectMicNumDialog.ikhwpfjl;
                int i = selectMicAdapter2.iramdesf;
                if (i >= 0 && i < ((com.chad.library.adapter.base.vmkneqpo) selectMicAdapter2).neqsfblt.size()) {
                    ApplyUpMicListResponse.User user3 = agreeUpMicSelectMicNumDialog.vrmdykex;
                    if (user3 != null) {
                        com.voiceroom.ui.viewmodel.adhwqgfj adhwqgfjVar = (com.voiceroom.ui.viewmodel.adhwqgfj) agreeUpMicSelectMicNumDialog.rayksgxt.getValue();
                        int i2 = selectMicAdapter2.iramdesf;
                        nesgojbt.vmkneqpo vmkneqpoVarVmkneqpo = RetrofitManager2.vmkneqpo();
                        String str = adhwqgfjVar.ivramyku;
                        String id = user3.getId();
                        if (id == null) {
                            id = "";
                        }
                        kotlin.reflect.cdhnwfbx.imykhjxu(vmkneqpoVarVmkneqpo.idywqpfx(str, "agree", id, String.valueOf(i2)), null, null, null, true, null, 55);
                    }
                    agreeUpMicSelectMicNumDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_up_mic_select, viewGroup, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_waiting_member_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_waiting_member_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.tv_cancel;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_confirm;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tv_title;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.view;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new ivaynext(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}