package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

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
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.ApplyUpMicListResponse;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.bean.msgattachments.AgreeApplyUpMicAttachment;
import com.voiceroom.ui.adapter.AudienceApplyUpMicAdapter;
import com.voiceroom.ui.viewmodel.ApplyUpMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rykwsojt.irmysgfb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Co-Host / Slave / Audience View
 * Detected Roles: Room Slave / Co-Host / Audience Perspective
 * Domain Role Signals: voiceroom
 */

public final class AudienceApplyUpMicDialog extends BaseDialogFragment<irmysgfb> {
    public int adhwqgfj;
    public final AudienceApplyUpMicAdapter ikhwpfjl;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public AudienceApplyUpMicDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(ApplyUpMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$special$$inlined$viewModels$default$2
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
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.ikhwpfjl = new AudienceApplyUpMicAdapter();
    }

    public final void bindData() {
        ViewModelLazy viewModelLazy = this.ivramyku;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            dismissAllowingStateLoss();
            return;
        }
        iadhwegf().ivramyku = strVmnepjlt;
        RecyclerView recyclerView = ((irmysgfb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(this.ikhwpfjl);
        iadhwegf().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ((irmysgfb) ((BaseDialogFragment) AudienceApplyUpMicDialog.this).mBinding).adhwqgfj.setText(Html.fromHtml(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_member_wait_queu_position), Arrays.copyOf(new Object[]{str}, 1))));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                AudienceApplyUpMicDialog audienceApplyUpMicDialog = AudienceApplyUpMicDialog.this;
                TextView textView = ((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).adhwqgfj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvTitle");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(textView, it.booleanValue());
                View view = ((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).ikhwpfjl;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view, "mBinding.view");
                hnqsgjbt.adhwqgfj(view, it.booleanValue());
                ((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).ivramyku.setBackground(audienceApplyUpMicDialog.getResources().getDrawable(it.booleanValue() ? R.drawable.theme_dark_stroke_button : R.drawable.theme_dark_select_button));
                ((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).ivramyku.setText(StringExtKt.rayksgxt(it.booleanValue() ? R.string.voiceroom_text_cancel_queuing : R.string.voiceroom_text_apply_up_mic));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                ((irmysgfb) ((BaseDialogFragment) AudienceApplyUpMicDialog.this).mBinding).rayksgxt.vrmdykex();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgreeApplyUpMicAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgreeApplyUpMicAttachment.vmkneqpo vmkneqpoVar) {
                AgreeApplyUpMicAttachment.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                AudienceApplyUpMicAdapter audienceApplyUpMicAdapter = AudienceApplyUpMicDialog.this.ikhwpfjl;
                List list = ((com.chad.library.adapter.base.vmkneqpo) audienceApplyUpMicAdapter).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "applyUpMicAdapter.data");
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((ApplyUpMicListResponse.User) it.next()).adhwqgfj(), vmkneqpoVar2.cmnpsoju())) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    audienceApplyUpMicAdapter.ivhgbltu(i);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<ApplyUpMicListResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ApplyUpMicListResponse applyUpMicListResponse) {
                ApplyUpMicListResponse applyUpMicListResponse2 = applyUpMicListResponse;
                AudienceApplyUpMicDialog audienceApplyUpMicDialog = AudienceApplyUpMicDialog.this;
                ((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).rayksgxt.ihpsofjb(true);
                AudienceApplyUpMicAdapter audienceApplyUpMicAdapter = audienceApplyUpMicDialog.ikhwpfjl;
                if (((com.chad.library.adapter.base.vmkneqpo) audienceApplyUpMicAdapter).myweqsfj == null) {
                    audienceApplyUpMicAdapter.rweobxtu(((irmysgfb) ((BaseDialogFragment) audienceApplyUpMicDialog).mBinding).ameqpsol, R.layout.voiceroom_empty_no_list);
                }
                List listCmnpsoju = applyUpMicListResponse2 != null ? applyUpMicListResponse2.cmnpsoju() : null;
                Collection collection = (Collection) listCmnpsoju;
                boolean z = collection == null || collection.isEmpty() || !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(applyUpMicListResponse2.vmkneqpo(), Boolean.TRUE);
                if (audienceApplyUpMicDialog.adhwqgfj == 0) {
                    audienceApplyUpMicAdapter.vmnepjlt(listCmnpsoju);
                } else if (collection != null && !collection.isEmpty()) {
                    audienceApplyUpMicAdapter.ameqpsol(collection);
                }
                if (z) {
                    audienceApplyUpMicAdapter.ircmdwst(true);
                } else {
                    audienceApplyUpMicAdapter.rachnptu();
                }
                audienceApplyUpMicDialog.adhwqgfj = ((com.chad.library.adapter.base.vmkneqpo) audienceApplyUpMicAdapter).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj(this.adhwqgfj);
        mdkepoxu();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_apply_up_mic, (ViewGroup) null, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_waiting_member_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_waiting_member_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.srl_apply_up_mic_list;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_apply_up_mic_list, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    i = R.id.tv_apply_up_mic;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_apply_up_mic, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_title;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.view;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new irmysgfb(viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final ApplyUpMicViewModel iadhwegf() {
        return (ApplyUpMicViewModel) this.rayksgxt.getValue();
    }

    public final void mdkepoxu() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((irmysgfb) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final AudienceApplyUpMicDialog audienceApplyUpMicDialog = this.rayksgxt;
                Boolean bool = (Boolean) audienceApplyUpMicDialog.iadhwegf().vrmdykex.rayksgxt();
                if (bool != null) {
                    if (bool.booleanValue()) {
                        audienceApplyUpMicDialog.iadhwegf().ikhwpfjl();
                    } else {
                        PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) audienceApplyUpMicDialog), new String[]{"android.permission.RECORD_AUDIO"}, new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.AudienceApplyUpMicDialog$initListener$1.1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                                if (bool2.booleanValue()) {
                                    audienceApplyUpMicDialog.iadhwegf().ivramyku();
                                } else {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_call_permission_error));
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((irmysgfb) ((BaseDialogFragment) this).mBinding).rayksgxt.idwesgbx = new com.voiceroom.ui.dialog.vmkneqpo(this, 1);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}