package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.ui.viewmodel.VoiceRoomEditNoticeViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.icmypjxt;
import rykwsojt.rdyhnjxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomEditNoticeDialog extends BaseDialogFragment<rdyhnjxu> {
    public String adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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

    public VoiceRoomEditNoticeDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomEditNoticeViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog$special$$inlined$viewModels$default$2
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
    }

    public final void bindData() {
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                String strRweobxtu = voiceRoomInfoBean.rweobxtu();
                VoiceRoomEditNoticeDialog voiceRoomEditNoticeDialog = VoiceRoomEditNoticeDialog.this;
                voiceRoomEditNoticeDialog.adhwqgfj = strRweobxtu;
                ((rdyhnjxu) ((BaseDialogFragment) voiceRoomEditNoticeDialog).mBinding).ameqpsol.setText(voiceRoomEditNoticeDialog.adhwqgfj);
                TextView textView = ((rdyhnjxu) ((BaseDialogFragment) voiceRoomEditNoticeDialog).mBinding).rayksgxt;
                String str = voiceRoomEditNoticeDialog.adhwqgfj;
                textView.setText(String.valueOf(str != null ? str.length() : 0));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r3) {
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r4 = r3;
                VoiceRoomEditNoticeDialog voiceRoomEditNoticeDialog = VoiceRoomEditNoticeDialog.this;
                if (!((rdyhnjxu) ((BaseDialogFragment) voiceRoomEditNoticeDialog).mBinding).cmnpsoju.isEnabled()) {
                    voiceRoomEditNoticeDialog.adhwqgfj = r4.vmkneqpo();
                    ((rdyhnjxu) ((BaseDialogFragment) voiceRoomEditNoticeDialog).mBinding).ameqpsol.setText(r4.vmkneqpo());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomEditNoticeViewModel) this.ivramyku.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                if (it.booleanValue()) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_save_success);
                    VoiceRoomEditNoticeDialog.this.dismiss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((rdyhnjxu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setEnabled(false);
        EditText editText = ((rdyhnjxu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        editText.addTextChangedListener(new com.showroom.ui.dialog.setting.vmkneqpo(editText, this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rdyhnjxu) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomEditNoticeDialog voiceRoomEditNoticeDialog = VoiceRoomEditNoticeDialog.this;
                String string = ((rdyhnjxu) ((BaseDialogFragment) voiceRoomEditNoticeDialog).mBinding).ameqpsol.getText().toString();
                icmypjxt icmypjxtVar = new icmypjxt((String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 8191, (kotlin.jvm.internal.rmykpgbt) null);
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) voiceRoomEditNoticeDialog.rayksgxt.getValue()).adhwqgfj.rayksgxt();
                icmypjxtVar.ircmdwst(voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null);
                icmypjxtVar.vrdkhpbx(string);
                ((VoiceRoomEditNoticeViewModel) voiceRoomEditNoticeDialog.ivramyku.getValue()).ivramyku(icmypjxtVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_notice_edit, viewGroup, false);
        int i = R.id.btn_dialog_room_notice_edit_confirm;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_room_notice_edit_confirm, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.edit_dialog_room_notice_edit;
            EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_dialog_room_notice_edit, constraintLayoutInflate);
            if (editTextIcdkqoxt != null) {
                i = R.id.tv_dialog_room_notice_edit_content;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_notice_edit_content, constraintLayoutInflate) != null) {
                    i = R.id.tv_dialog_room_notice_edit_count;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_notice_edit_count, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tv_dialog_room_notice_edit_count_tip;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_notice_edit_count_tip, constraintLayoutInflate) != null) {
                            i = R.id.tv_dialog_room_notice_edit_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_notice_edit_title, constraintLayoutInflate) != null) {
                                return new rdyhnjxu(editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(FragmentManager fragmentManager) {
        super.show(fragmentManager, "VoiceRoomEditNoticeDialog");
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-2, getScreenHeightProportion());
    }
}