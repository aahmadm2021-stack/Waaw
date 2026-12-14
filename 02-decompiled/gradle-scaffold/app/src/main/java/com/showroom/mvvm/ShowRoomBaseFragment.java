package com.showroom.mvvm;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.mvvm.vmkneqpo;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.base.BaseFragment;
import iacmhnbl.cmnpsoju;
import icdyhqxu.vmkneqpo;
import irckwqgf.rmykpgbt;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.rayksgxt;

public abstract class ShowRoomBaseFragment<V extends com.showroom.mvvm.vmkneqpo, T extends icdyhqxu.vmkneqpo> extends BaseFragment<T> implements cmnpsoju {
    public final rayksgxt ikhwpfjl = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<V>(this) { // from class: com.showroom.mvvm.ShowRoomBaseFragment$mViewModel$2
        public final /* synthetic */ ShowRoomBaseFragment<V, T> rayksgxt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.rayksgxt = this;
        }

        @Override // irckwqgf.vmkneqpo
        public final Object invoke() {
            ShowRoomBaseFragment<V, T> showRoomBaseFragment = this.rayksgxt;
            FragmentActivity fragmentActivityRequireActivity = showRoomBaseFragment.requireActivity();
            cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            return (vmkneqpo) new icmykgfx(fragmentActivityRequireActivity).vmkneqpo(showRoomBaseFragment.irmysgfb());
        }
    });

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

    @Override // iacmhnbl.cmnpsoju
    public final void idynwqps() throws RuntimeException {
        com.showroom.mvvm.vmkneqpo vmkneqpoVarIrcdkpjt = ircdkpjt();
        vmkneqpoVarIrcdkpjt.rayksgxt.rayksgxt();
        vmkneqpoVarIrcdkpjt.rayksgxt();
        vayhefxu();
    }

    public final V ircdkpjt() {
        return (V) this.ikhwpfjl.getValue();
    }

    public abstract Class<V> irmysgfb();

    @Override // iacmhnbl.cmnpsoju
    public final void ivhgbltu(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
        ryqsgofu(sRCommonRoomInfoBean);
    }

    @Override // iacmhnbl.cmnpsoju
    public final void rcwepsjb(SREnterRoomBean sREnterRoomBean) {
        Log.d("数据分发", "ShowRoomBaseFragment 分发给mViewModel mViewModel.onEnterRoomComplete(roomInfo)");
        ircdkpjt().ivramyku(sREnterRoomBean);
        vakesoft(sREnterRoomBean);
    }

    @Override // com.voiceroom.base.BaseFragment
    public void setLiveDataObserve(ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ircdkpjt().ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>(this) { // from class: com.showroom.mvvm.ShowRoomBaseFragment.setLiveDataObserve.1
            public final /* synthetic */ ShowRoomBaseFragment<V, T> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                BaseActivity activity = this.rayksgxt.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? activity : null;
                if (baseActivity != null) {
                    baseActivity.rmykpgbt(zBooleanValue);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public void vayhefxu() {
    }

    public void ryqsgofu(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
    }

    public void vakesoft(SREnterRoomBean sREnterRoomBean) {
    }
}