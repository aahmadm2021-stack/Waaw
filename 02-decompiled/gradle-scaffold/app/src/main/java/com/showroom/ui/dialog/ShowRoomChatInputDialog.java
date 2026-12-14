package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;

public final class ShowRoomChatInputDialog extends BaseDialogFragment<dykhpgtu.vrmdykex> {
    public boolean adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final String rayksgxt;

    public ShowRoomChatInputDialog() {
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.ShowRoomChatInputDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.ShowRoomChatInputDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
    }

    public static void vrahqpbl(ShowRoomChatInputDialog this$0) {
        cdhnwfbx.adhwqgfj(this$0, "this$0");
        ImageView imageView = ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this$0).mBinding).ameqpsol;
        imageView.setSelected(!imageView.isSelected());
    }

    public final void bindData() {
        Window window;
        boolean z = this.adhwqgfj;
        String str = this.rayksgxt;
        if (z) {
            if (str != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#F7AB00")), 0, str.length(), 33);
                ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(spannableStringBuilder);
                Editable text = ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt.getText();
                if (text != null) {
                    text.append("\t");
                }
            }
        } else if (str != null) {
            ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(str);
        }
        mdkepoxu();
        AppCompatEditText appCompatEditText = ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt;
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        appCompatEditText.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(5);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_chat_input, viewGroup, false);
        int i = R.id.llBottomLayout;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llBottomLayout, constraintLayoutInflate) != null) {
            i = R.id.voiceRoomBtnDialogVoiceRoomChatInput;
            Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomBtnDialogVoiceRoomChatInput, constraintLayoutInflate);
            if (buttonIcdkqoxt != null) {
                i = R.id.voiceRoomEditDialogVoiceRoomChatDanmu;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomEditDialogVoiceRoomChatDanmu, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.voiceRoomEditDialogVoiceRoomChatInput;
                    AppCompatEditText appCompatEditTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomEditDialogVoiceRoomChatInput, constraintLayoutInflate);
                    if (appCompatEditTextIcdkqoxt != null) {
                        i = R.id.voiceRoomIbtnDialogVoiceRoomChatInput;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomIbtnDialogVoiceRoomChatInput, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            return new dykhpgtu.vrmdykex(constraintLayoutInflate, buttonIcdkqoxt, imageViewIcdkqoxt, appCompatEditTextIcdkqoxt, textViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void mdkepoxu() {
        ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 6));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomChatInputDialog$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomChatInputDialog showRoomChatInputDialog = this.rayksgxt;
                ((ShowRoomViewModel) showRoomChatInputDialog.ivramyku.getValue()).vrmdykex(String.valueOf(((dykhpgtu.vrmdykex) ((BaseDialogFragment) showRoomChatInputDialog).mBinding).rayksgxt.getText()), showRoomChatInputDialog.adhwqgfj ? showRoomChatInputDialog.rayksgxt : null, ((dykhpgtu.vrmdykex) ((BaseDialogFragment) showRoomChatInputDialog).mBinding).ameqpsol.isSelected() ? "barrage" : null);
                showRoomChatInputDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomChatInputDialog$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).ivramyku.setEnabled(false);
        ((dykhpgtu.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt.addTextChangedListener(new com.example.common.utils.rmykpgbt(this, 1));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vcdkgjlt(FragmentManager fragmentManager) {
        super.show(fragmentManager, "ShowRoomChatInputDialog");
    }

    public ShowRoomChatInputDialog(String str, boolean z) {
        this();
        this.rayksgxt = str;
        this.adhwqgfj = z;
    }

    public /* synthetic */ ShowRoomChatInputDialog(String str, boolean z, int i, kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        this(str, (i & 2) != 0 ? false : z);
    }
}