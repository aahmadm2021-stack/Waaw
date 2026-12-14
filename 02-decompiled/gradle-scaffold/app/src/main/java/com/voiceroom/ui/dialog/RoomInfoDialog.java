package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import rykwsojt.dkqpsgfu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: voiceroom
 */

public final class RoomInfoDialog extends BaseDialogFragment<dkqpsgfu> {
    public VoiceRoomInfoBean ivramyku;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.RoomInfoDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.RoomInfoDialog$special$$inlined$activityViewModels$default$2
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

    public final void bindData() {
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.RoomInfoDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                RoomInfoDialog roomInfoDialog = RoomInfoDialog.this;
                roomInfoDialog.ivramyku = voiceRoomInfoBean2;
                float f = 64;
                com.example.common.utils.myweqsfj.vrdkhpbx(((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).rayksgxt, StringExtKt.vrmdykex(voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vrmdykex() : null), 8.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
                ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).adhwqgfj.setText(mdhnqpfx.ivramyku.rayksgxt(voiceRoomInfoBean2.iramdesf()));
                ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{voiceRoomInfoBean2.imynwpfb()}, 1)));
                ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).ikhwpfjl.setText(voiceRoomInfoBean2.rweobxtu());
                if (voiceRoomInfoBean2.rcwepsjb()) {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setSelected(true);
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setText(R.string.voiceroom_text_followed);
                } else {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setSelected(false);
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setText(R.string.text_follow);
                }
                if (voiceRoomInfoBean2.ivmyhnfx() || voiceRoomInfoBean2.cmhnepox()) {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).ameqpsol.setImageResource(R.mipmap.voiceroom_icon_room_info_edit);
                } else {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).ameqpsol.setImageResource(R.mipmap.voiceroom_icon_room_info_report);
                }
                if (voiceRoomInfoBean2.ivmyhnfx()) {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setVisibility(8);
                } else {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setVisibility(0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.RoomInfoDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, "FOLLOW");
                RoomInfoDialog roomInfoDialog = RoomInfoDialog.this;
                if (zVmkneqpo) {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setSelected(true);
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setText(R.string.voiceroom_text_followed);
                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, "UN_FOLLOW")) {
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setSelected(false);
                    ((dkqpsgfu) ((BaseDialogFragment) roomInfoDialog).mBinding).cmnpsoju.setText(R.string.text_follow);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        ((dkqpsgfu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cmdkheqj
            public final /* synthetic */ RoomInfoDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strVmnepjlt;
                VoiceRoomInfoBean voiceRoomInfoBean;
                String strVmnepjlt2;
                switch (i) {
                    case 0:
                        RoomInfoDialog roomInfoDialog = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean2 = roomInfoDialog.ivramyku;
                        if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                            boolean zIsSelected = view.isSelected();
                            ViewModelLazy viewModelLazy2 = roomInfoDialog.rayksgxt;
                            if (!zIsSelected) {
                                ((VoiceRoomViewModel) viewModelLazy2.getValue()).rmykpgbt(strVmnepjlt, true);
                            } else {
                                ((VoiceRoomViewModel) viewModelLazy2.getValue()).rmykpgbt(strVmnepjlt, false);
                            }
                            break;
                        }
                        break;
                    default:
                        RoomInfoDialog roomInfoDialog2 = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean3 = roomInfoDialog2.ivramyku;
                        if ((voiceRoomInfoBean3 != null && voiceRoomInfoBean3.ivmyhnfx()) || ((voiceRoomInfoBean = roomInfoDialog2.ivramyku) != null && voiceRoomInfoBean.cmhnepox())) {
                            VoiceRoomInfoBean voiceRoomInfoBean4 = roomInfoDialog2.ivramyku;
                            String strVmnepjlt3 = voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.vmnepjlt() : null;
                            VoiceRoomInfoBean voiceRoomInfoBean5 = roomInfoDialog2.ivramyku;
                            Boolean boolValueOf = voiceRoomInfoBean5 != null ? Boolean.valueOf(voiceRoomInfoBean5.ivmyhnfx()) : null;
                            if (strVmnepjlt3 != null && boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set").withString("roomId", strVmnepjlt3).withBoolean("isOwner", zBooleanValue).withString("selectType", (String) null).navigation();
                                roomInfoDialog2.dismissAllowingStateLoss();
                                break;
                            }
                        } else {
                            VoiceRoomInfoBean voiceRoomInfoBean6 = roomInfoDialog2.ivramyku;
                            if (voiceRoomInfoBean6 != null && (strVmnepjlt2 = voiceRoomInfoBean6.vmnepjlt()) != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(R.string.voiceroom_text_room_report_1);
                                arrayList.add(R.string.voiceroom_text_room_report_2);
                                arrayList.add(R.string.voiceroom_text_room_report_3);
                                arrayList.add(R.string.voiceroom_text_room_report_4);
                                FragmentManager parentFragmentManager = roomInfoDialog2.getParentFragmentManager();
                                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", strVmnepjlt2).withString("isRoom", "YES").navigation();
                                kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                                ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                                roomInfoDialog2.dismissAllowingStateLoss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        ((dkqpsgfu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cmdkheqj
            public final /* synthetic */ RoomInfoDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strVmnepjlt;
                VoiceRoomInfoBean voiceRoomInfoBean;
                String strVmnepjlt2;
                switch (i2) {
                    case 0:
                        RoomInfoDialog roomInfoDialog = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean2 = roomInfoDialog.ivramyku;
                        if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                            boolean zIsSelected = view.isSelected();
                            ViewModelLazy viewModelLazy2 = roomInfoDialog.rayksgxt;
                            if (!zIsSelected) {
                                ((VoiceRoomViewModel) viewModelLazy2.getValue()).rmykpgbt(strVmnepjlt, true);
                            } else {
                                ((VoiceRoomViewModel) viewModelLazy2.getValue()).rmykpgbt(strVmnepjlt, false);
                            }
                            break;
                        }
                        break;
                    default:
                        RoomInfoDialog roomInfoDialog2 = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean3 = roomInfoDialog2.ivramyku;
                        if ((voiceRoomInfoBean3 != null && voiceRoomInfoBean3.ivmyhnfx()) || ((voiceRoomInfoBean = roomInfoDialog2.ivramyku) != null && voiceRoomInfoBean.cmhnepox())) {
                            VoiceRoomInfoBean voiceRoomInfoBean4 = roomInfoDialog2.ivramyku;
                            String strVmnepjlt3 = voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.vmnepjlt() : null;
                            VoiceRoomInfoBean voiceRoomInfoBean5 = roomInfoDialog2.ivramyku;
                            Boolean boolValueOf = voiceRoomInfoBean5 != null ? Boolean.valueOf(voiceRoomInfoBean5.ivmyhnfx()) : null;
                            if (strVmnepjlt3 != null && boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set").withString("roomId", strVmnepjlt3).withBoolean("isOwner", zBooleanValue).withString("selectType", (String) null).navigation();
                                roomInfoDialog2.dismissAllowingStateLoss();
                                break;
                            }
                        } else {
                            VoiceRoomInfoBean voiceRoomInfoBean6 = roomInfoDialog2.ivramyku;
                            if (voiceRoomInfoBean6 != null && (strVmnepjlt2 = voiceRoomInfoBean6.vmnepjlt()) != null) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(R.string.voiceroom_text_room_report_1);
                                arrayList.add(R.string.voiceroom_text_room_report_2);
                                arrayList.add(R.string.voiceroom_text_room_report_3);
                                arrayList.add(R.string.voiceroom_text_room_report_4);
                                FragmentManager parentFragmentManager = roomInfoDialog2.getParentFragmentManager();
                                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", strVmnepjlt2).withString("isRoom", "YES").navigation();
                                kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                                ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                                roomInfoDialog2.dismissAllowingStateLoss();
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_info, viewGroup, false);
        int i = R.id.voice_room_btn_room_info_follow;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_room_info_follow, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.voice_room_ibtn_room_info_report;
            ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_room_info_report, constraintLayoutInflate);
            if (imageButtonIcdkqoxt != null) {
                i = R.id.voice_room_iv_dialog_room_info_avatar;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_room_info_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.voice_room_tv_dialog_room_info_id;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_room_info_id, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.voice_room_tv_dialog_room_info_nickname;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_room_info_nickname, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.voice_room_tv_room_info_intro;
                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_info_intro, constraintLayoutInflate);
                            if (textViewIcdkqoxt4 != null) {
                                i = R.id.voice_room_tv_room_info_intro_tip;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_info_intro_tip, constraintLayoutInflate) != null) {
                                    return new dkqpsgfu(constraintLayoutInflate, textViewIcdkqoxt, imageButtonIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
                                }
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