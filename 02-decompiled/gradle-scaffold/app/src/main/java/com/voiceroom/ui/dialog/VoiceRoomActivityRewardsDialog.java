package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.GradientMarqueeTextView;
import com.voiceroom.bean.msgattachments.VoiceRoomActLevelUpGradeAttachment;
import com.voiceroom.ui.adapter.VoiceRoomActRewardAdapter;
import com.voiceroom.widgets.VoiceRoomBaseMsgAvatar;
import java.io.Serializable;
import rykwsojt.mdkepoxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomActivityRewardsDialog extends BaseDialogFragment<mdkepoxu> {
    public static final vmkneqpo ivramyku = new vmkneqpo(null);
    public final VoiceRoomActRewardAdapter rayksgxt = new VoiceRoomActRewardAdapter();

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public final void bindData() {
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt2;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt3;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt4;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt5;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt6;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt7;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt8;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt9;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt10;
        Bundle arguments = getArguments();
        String strVrmdykex = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("key_data") : null;
        VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg = serializable instanceof VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg ? (VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg) serializable : null;
        ((mdkepoxu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView = ((mdkepoxu) ((BaseDialogFragment) this).mBinding).adhwqgfj;
        VoiceRoomActRewardAdapter voiceRoomActRewardAdapter = this.rayksgxt;
        recyclerView.setAdapter(voiceRoomActRewardAdapter);
        voiceRoomActRewardAdapter.vmnepjlt(voiceRoomActLevelUpGradeMsg != null ? voiceRoomActLevelUpGradeMsg.ivramyku() : null);
        ((mdkepoxu) ((BaseDialogFragment) this).mBinding).rayksgxt.setAvatar(new VoiceRoomBaseMsgAvatar.vmkneqpo((voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt10 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt10.getAvatar(), (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt9 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt9.vmkneqpo(), (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt8 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt8.ameqpsol(), "", (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt7 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt7.cmnpsoju(), (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt6 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt6.rayksgxt()));
        ((mdkepoxu) ((BaseDialogFragment) this).mBinding).irdyhqob.setText((voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt5 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt5.rayksgxt());
        String strAdhwqgfj = (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt4 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt4.adhwqgfj();
        if (strAdhwqgfj == null || strAdhwqgfj.length() == 0) {
            hnqsgjbt.adhwqgfj(((mdkepoxu) ((BaseDialogFragment) this).mBinding).ivramyku, false);
            hnqsgjbt.adhwqgfj(((mdkepoxu) ((BaseDialogFragment) this).mBinding).vrmdykex, false);
        } else {
            float f = 34;
            com.example.common.utils.myweqsfj.rmykpgbt(((mdkepoxu) ((BaseDialogFragment) this).mBinding).ivramyku, (voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt3 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt3.adhwqgfj(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo((voiceRoomActLevelUpGradeMsg == null || (voiceRoomActLevelUpGradeBeanRayksgxt2 = voiceRoomActLevelUpGradeMsg.rayksgxt()) == null) ? null : voiceRoomActLevelUpGradeBeanRayksgxt2.ikhwpfjl(), "GOLD")) {
                hnqsgjbt.adhwqgfj(((mdkepoxu) ((BaseDialogFragment) this).mBinding).vrmdykex, true);
                ((mdkepoxu) ((BaseDialogFragment) this).mBinding).vrmdykex.setText(String.valueOf(voiceRoomActLevelUpGradeMsg.rayksgxt().ivramyku()));
            } else {
                hnqsgjbt.adhwqgfj(((mdkepoxu) ((BaseDialogFragment) this).mBinding).vrmdykex, false);
            }
        }
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((mdkepoxu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActivityRewardsDialog$bindData$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismiss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        GradientMarqueeTextView gradientMarqueeTextView = ((mdkepoxu) ((BaseDialogFragment) this).mBinding).irdyhqob;
        if (voiceRoomActLevelUpGradeMsg != null && (voiceRoomActLevelUpGradeBeanRayksgxt = voiceRoomActLevelUpGradeMsg.rayksgxt()) != null) {
            strVrmdykex = voiceRoomActLevelUpGradeBeanRayksgxt.vrmdykex();
        }
        hnqsgjbt.rayksgxt(gradientMarqueeTextView, strVrmdykex, R.color.color_white);
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_activity_rewards, viewGroup, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bottomCl;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomCl, constraintLayoutInflate) != null) {
                i = R.id.img_dialog_act_rewards_dismiss;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_dialog_act_rewards_dismiss, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.img_dialog_act_rewards_homeowner_avatar;
                    VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_dialog_act_rewards_homeowner_avatar, constraintLayoutInflate);
                    if (voiceRoomBaseMsgAvatarIcdkqoxt != null) {
                        i = R.id.img_dialog_act_rewards_homeowner_rewards;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_dialog_act_rewards_homeowner_rewards, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.ll_awards;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_awards, constraintLayoutInflate) != null) {
                                i = R.id.rv_dialog_act_rewards_list;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_dialog_act_rewards_list, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.title;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title, constraintLayoutInflate) != null) {
                                        i = R.id.title_bg;
                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bg, constraintLayoutInflate);
                                        if (viewIcdkqoxt2 != null) {
                                            i = R.id.titleLin;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleLin, constraintLayoutInflate) != null) {
                                                i = R.id.tv_dialog_act_rewards_homeowner;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_act_rewards_homeowner, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_dialog_act_rewards_homeowner_gold;
                                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_act_rewards_homeowner_gold, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt != null) {
                                                        i = R.id.tv_dialog_act_rewards_homeowner_nike;
                                                        GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_act_rewards_homeowner_nike, constraintLayoutInflate);
                                                        if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                            return new mdkepoxu(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, voiceRoomBaseMsgAvatarIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}