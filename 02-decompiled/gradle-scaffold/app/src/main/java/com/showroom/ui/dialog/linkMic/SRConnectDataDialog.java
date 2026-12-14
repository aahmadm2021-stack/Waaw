package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.showroom.ui.viewmodel.linkMic.SRConnectDataViewModel;
import dykhpgtu.irdyhqob;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRConnectDataDialog extends BaseDialogFragment<irdyhqob> {
    public final ViewModelLazy ivramyku;
    public String rayksgxt;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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

    public SRConnectDataDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRConnectDataDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRConnectDataViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRConnectDataDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((SRConnectDataViewModel) this.ivramyku.getValue()).ivramyku(this.rayksgxt);
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_connection_data, viewGroup, false);
        int i = R.id.durationValue;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.durationValue, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.followsValue;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.followsValue, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.llDuration;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llDuration, constraintLayoutInflate) != null) {
                    i = R.id.llNewFollows;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llNewFollows, constraintLayoutInflate) != null) {
                        i = R.id.peakValue;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.peakValue, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.tvTitle;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                                return new irdyhqob(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((SRConnectDataViewModel) this.ivramyku.getValue()).ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<ryheqgbt.ameqpsol, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRConnectDataDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.ameqpsol ameqpsolVar) {
                ryheqgbt.ameqpsol ameqpsolVar2 = ameqpsolVar;
                if (ameqpsolVar2 != null) {
                    SRConnectDataDialog sRConnectDataDialog = SRConnectDataDialog.this;
                    TextView textView = ((irdyhqob) ((BaseDialogFragment) sRConnectDataDialog).mBinding).cmnpsoju;
                    String strRayksgxt = StringExtKt.rayksgxt(R.string.showroom_text_chatted_for);
                    String strCmnpsoju = ameqpsolVar2.cmnpsoju();
                    if (strCmnpsoju == null) {
                        strCmnpsoju = "0";
                    }
                    textView.setText(Html.fromHtml(String.format(strRayksgxt, Arrays.copyOf(new Object[]{strCmnpsoju}, 1))));
                    TextView textView2 = ((irdyhqob) ((BaseDialogFragment) sRConnectDataDialog).mBinding).ameqpsol;
                    String strRayksgxt2 = StringExtKt.rayksgxt(R.string.showroom_text_you_gained);
                    String strAmeqpsol = ameqpsolVar2.ameqpsol();
                    if (strAmeqpsol == null) {
                        strAmeqpsol = "0";
                    }
                    textView2.setText(Html.fromHtml(String.format(strRayksgxt2, Arrays.copyOf(new Object[]{strAmeqpsol}, 1))));
                    TextView textView3 = ((irdyhqob) ((BaseDialogFragment) sRConnectDataDialog).mBinding).rayksgxt;
                    String strRayksgxt3 = StringExtKt.rayksgxt(R.string.showroom_text_peak_viewers);
                    String strRayksgxt4 = ameqpsolVar2.rayksgxt();
                    textView3.setText(Html.fromHtml(String.format(strRayksgxt3, Arrays.copyOf(new Object[]{strRayksgxt4 != null ? strRayksgxt4 : "0"}, 1))));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}