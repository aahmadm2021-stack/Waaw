package com.example.common.widget;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.myweqsfj;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aigestudio.wheelpicker.WheelPicker;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.util.ArrayList;
import kotlin.cdhnwfbx;
import kotlin.collections.neqsfblt;

public final class StringPickerDialog extends BaseDialogFragment<myweqsfj> {

    public static final vmkneqpo f٧٨٨٥ikhwpfjl = new vmkneqpo(null);

    public int f٧٨٨٦adhwqgfj;

    public irckwqgf.rmykpgbt<? super Integer, cdhnwfbx> f٧٨٨٧ivramyku;

    public ArrayList f٧٨٨٨rayksgxt;

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() throws NullPointerException {
        ArrayList arrayList = this.f٧٨٨٨rayksgxt;
        if (arrayList == null || arrayList.isEmpty()) {
            dismissAllowingStateLoss();
            return;
        }
        ArrayList arrayList2 = this.f٧٨٨٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(arrayList2);
        this.mBinding.rayksgxt.setData(neqsfblt.cmhnepox(arrayList2));
        this.mBinding.rayksgxt.adhwqgfj(this.f٧٨٨٦adhwqgfj, false);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(this.mBinding.ameqpsol, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.example.common.widget.StringPickerDialog.bindData.1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj((View) obj, "it");
                StringPickerDialog.this.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(this.mBinding.cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.example.common.widget.StringPickerDialog.bindData.2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                irckwqgf.rmykpgbt<? super Integer, cdhnwfbx> rmykpgbtVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj((View) obj, "it");
                StringPickerDialog stringPickerDialog = StringPickerDialog.this;
                int currentItemPosition = ((BaseDialogFragment) stringPickerDialog).mBinding.rayksgxt.getCurrentItemPosition();
                if (currentItemPosition >= 0 && (rmykpgbtVar = stringPickerDialog.f٧٨٨٧ivramyku) != null) {
                    rmykpgbtVar.invoke(Integer.valueOf(currentItemPosition));
                }
                stringPickerDialog.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getGravity() {
        return 80;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_string_picker, (ViewGroup) null, false);
        int i = R.id.tvCommit;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCommit, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvDismiss;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvDismiss, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.wheel_picker;
                WheelPicker wheelPicker = (WheelPicker) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wheel_picker, constraintLayoutInflate);
                if (wheelPicker != null) {
                    return new myweqsfj(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, wheelPicker);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}