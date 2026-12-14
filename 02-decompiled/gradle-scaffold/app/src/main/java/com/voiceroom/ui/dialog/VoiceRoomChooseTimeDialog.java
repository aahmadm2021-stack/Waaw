package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.aigestudio.wheelpicker.WheelPicker;
import com.aigestudio.wheelpicker.widgets.WheelDayPicker;
import com.aigestudio.wheelpicker.widgets.WheelTextMonthPicker;
import com.aigestudio.wheelpicker.widgets.WheelYearPicker;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.util.Calendar;
import java.util.TimeZone;
import rykwsojt.ryqsgofu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomChooseTimeDialog extends BaseDialogFragment<ryqsgofu> implements View.OnClickListener {
    public static final vmkneqpo rmdnweqx = new vmkneqpo(null);
    public int adhwqgfj;
    public final ViewModelLazy cmdkheqj = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.ihpsofjb.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChooseTimeDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChooseTimeDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public int ikhwpfjl;
    public int irdyhqob;
    public int ivramyku;
    public int rayksgxt;
    public int vrmdykex;

    public static final class ameqpsol implements WheelPicker.cmnpsoju {
        public ameqpsol() {
        }

        public final void vmkneqpo() {
            VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialog = VoiceRoomChooseTimeDialog.this;
            if (voiceRoomChooseTimeDialog.ivramyku == ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.getCurrentMonth()) {
                return;
            }
            int currentMonth = ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.getCurrentMonth();
            voiceRoomChooseTimeDialog.ivramyku = currentMonth;
            voiceRoomChooseTimeDialog.adhwqgfj = 1;
            if (voiceRoomChooseTimeDialog.ikhwpfjl == voiceRoomChooseTimeDialog.rayksgxt && currentMonth == voiceRoomChooseTimeDialog.vrmdykex) {
                ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).rayksgxt.setDays(voiceRoomChooseTimeDialog.irdyhqob);
            } else {
                ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).rayksgxt.vrmdykex(voiceRoomChooseTimeDialog.rayksgxt, voiceRoomChooseTimeDialog.ivramyku);
            }
            ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).rayksgxt.adhwqgfj(0, true);
            ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).rayksgxt.setSelectedDay(voiceRoomChooseTimeDialog.adhwqgfj);
        }
    }

    public static final class cmnpsoju implements WheelPicker.cmnpsoju {
        public cmnpsoju() {
        }

        public final void vmkneqpo() {
            VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialog = VoiceRoomChooseTimeDialog.this;
            if (voiceRoomChooseTimeDialog.rayksgxt == ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).adhwqgfj.getCurrentYear()) {
                return;
            }
            int currentYear = ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).adhwqgfj.getCurrentYear();
            voiceRoomChooseTimeDialog.rayksgxt = currentYear;
            voiceRoomChooseTimeDialog.ivramyku = 1;
            if (voiceRoomChooseTimeDialog.ikhwpfjl == currentYear) {
                ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.setMonthEnd(voiceRoomChooseTimeDialog.vrmdykex);
            } else {
                ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.setMonthEnd(12);
            }
            ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.adhwqgfj(0, true);
            ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).ivramyku.setSelectedMonth(voiceRoomChooseTimeDialog.ivramyku);
        }
    }

    public static final class rayksgxt implements WheelPicker.cmnpsoju {
        public rayksgxt() {
        }

        public final void vmkneqpo() {
            VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialog = VoiceRoomChooseTimeDialog.this;
            voiceRoomChooseTimeDialog.adhwqgfj = ((ryqsgofu) ((BaseDialogFragment) voiceRoomChooseTimeDialog).mBinding).rayksgxt.getCurrentDay();
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }

        public static VoiceRoomChooseTimeDialog vmkneqpo(String str) {
            VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialog = new VoiceRoomChooseTimeDialog();
            Bundle bundle = new Bundle();
            bundle.putString("TIME_ID", str);
            voiceRoomChooseTimeDialog.setArguments(bundle);
            return voiceRoomChooseTimeDialog;
        }
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("TIME_ID") : null;
        Calendar calendar = string != null ? Calendar.getInstance(TimeZone.getTimeZone(string)) : Calendar.getInstance();
        this.ikhwpfjl = calendar.get(1);
        this.vrmdykex = calendar.get(2) + 1;
        this.irdyhqob = calendar.get(5);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setYearEnd(this.ikhwpfjl);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(this);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(this);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnWheelChangeListener(new cmnpsoju());
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).ivramyku.setOnWheelChangeListener(new ameqpsol());
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnWheelChangeListener(new rayksgxt());
        Integer num = (Integer) iadhwegf().ivramyku.rayksgxt();
        if (num != null) {
            this.rayksgxt = num.intValue();
        }
        Integer num2 = (Integer) iadhwegf().adhwqgfj.rayksgxt();
        if (num2 != null) {
            this.ivramyku = num2.intValue();
        }
        Integer num3 = (Integer) iadhwegf().ikhwpfjl.rayksgxt();
        if (num3 != null) {
            this.adhwqgfj = num3.intValue();
        }
        if (this.ikhwpfjl == this.rayksgxt) {
            ((ryqsgofu) ((BaseDialogFragment) this).mBinding).ivramyku.setMonthEnd(this.vrmdykex);
        } else {
            ((ryqsgofu) ((BaseDialogFragment) this).mBinding).ivramyku.setMonthEnd(12);
        }
        int i = this.ikhwpfjl;
        int i2 = this.rayksgxt;
        if (i == i2 && this.ivramyku == this.vrmdykex) {
            ((ryqsgofu) ((BaseDialogFragment) this).mBinding).rayksgxt.setDays(this.irdyhqob);
        } else {
            ((ryqsgofu) ((BaseDialogFragment) this).mBinding).rayksgxt.vrmdykex(i2, this.ivramyku);
        }
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).adhwqgfj.setSelectedYear(this.rayksgxt);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).ivramyku.setSelectedMonth(this.ivramyku);
        ((ryqsgofu) ((BaseDialogFragment) this).mBinding).rayksgxt.setSelectedDay(this.adhwqgfj);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_choose_time_dialog, viewGroup, false);
        int i = R.id.tv_voice_room_dialog_choose_time_cancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_dialog_choose_time_cancel, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tv_voice_room_dialog_choose_time_commit;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_dialog_choose_time_commit, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.wmp_voice_room_dialog_choose_time_day;
                WheelDayPicker wheelDayPickerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wmp_voice_room_dialog_choose_time_day, constraintLayoutInflate);
                if (wheelDayPickerIcdkqoxt != null) {
                    i = R.id.wmp_voice_room_dialog_choose_time_month;
                    WheelTextMonthPicker wheelTextMonthPickerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wmp_voice_room_dialog_choose_time_month, constraintLayoutInflate);
                    if (wheelTextMonthPickerIcdkqoxt != null) {
                        i = R.id.wmp_voice_room_dialog_choose_time_year;
                        WheelYearPicker wheelYearPickerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wmp_voice_room_dialog_choose_time_year, constraintLayoutInflate);
                        if (wheelYearPickerIcdkqoxt != null) {
                            return new ryqsgofu(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, wheelDayPickerIcdkqoxt, wheelTextMonthPickerIcdkqoxt, wheelYearPickerIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final com.voiceroom.ui.viewmodel.ihpsofjb iadhwegf() {
        return (com.voiceroom.ui.viewmodel.ihpsofjb) this.cmdkheqj.getValue();
    }

    public final void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id = v.getId();
        if (id == R.id.tv_voice_room_dialog_choose_time_cancel) {
            dismissAllowingStateLoss();
            return;
        }
        if (id == R.id.tv_voice_room_dialog_choose_time_commit) {
            iadhwegf().ivramyku.ihpsofjb(Integer.valueOf(((ryqsgofu) ((BaseDialogFragment) this).mBinding).adhwqgfj.getCurrentYear()));
            iadhwegf().adhwqgfj.ihpsofjb(Integer.valueOf(((ryqsgofu) ((BaseDialogFragment) this).mBinding).ivramyku.getCurrentMonth()));
            iadhwegf().ikhwpfjl.ihpsofjb(Integer.valueOf(((ryqsgofu) ((BaseDialogFragment) this).mBinding).rayksgxt.getCurrentDay()));
            iadhwegf().irdyhqob.ihpsofjb(Boolean.TRUE);
            dismissAllowingStateLoss();
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}