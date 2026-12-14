package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.ServiceManager;
import com.showroom.ui.activity.ShowRoomListActivity;
import com.showroom.ui.viewmodel.rayksgxt;
import dykhpgtu.cmpsfbxt;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;

public final class SRLiveEndFragment extends ShowRoomBaseFragment<rayksgxt, cmpsfbxt> {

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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_live_end, (ViewGroup) null, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.but_close;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.but_close, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.but_other;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.but_other, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.iv_violation;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_violation, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.liveEndTips;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.liveEndTips, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            return new cmpsfbxt(imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, constraintLayoutInflate);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<rayksgxt> irmysgfb() {
        return rayksgxt.class;
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<rayksgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRLiveEndFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rayksgxt.vmkneqpo vmkneqpoVar) {
                rayksgxt.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(it.cmnpsoju, "OPEN");
                SRLiveEndFragment sRLiveEndFragment = SRLiveEndFragment.this;
                if (zVmkneqpo) {
                    ConstraintLayout constraintLayout = ((cmpsfbxt) sRLiveEndFragment.vrahqpbl()).vmkneqpo;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
                    hnqsgjbt.adhwqgfj(constraintLayout, false);
                } else {
                    if (it.vmkneqpo) {
                        ImageView imageView = ((cmpsfbxt) sRLiveEndFragment.vrahqpbl()).rayksgxt;
                        cdhnwfbx.ivramyku(imageView, "mBinding.ivViolation");
                        myweqsfj.rayksgxt(imageView, R.mipmap.icon_violation);
                        cmpsfbxt cmpsfbxtVar = (cmpsfbxt) sRLiveEndFragment.vrahqpbl();
                        cmpsfbxtVar.ivramyku.setText(StringExtKt.rayksgxt(R.string.text_violation_tips));
                    } else {
                        ImageView imageView2 = ((cmpsfbxt) sRLiveEndFragment.vrahqpbl()).rayksgxt;
                        cdhnwfbx.ivramyku(imageView2, "mBinding.ivViolation");
                        myweqsfj.rayksgxt(imageView2, R.mipmap.icon_live_end);
                        cmpsfbxt cmpsfbxtVar2 = (cmpsfbxt) sRLiveEndFragment.vrahqpbl();
                        cmpsfbxtVar2.ivramyku.setText(StringExtKt.rayksgxt(R.string.text_live_end_tips));
                    }
                    ConstraintLayout constraintLayout2 = ((cmpsfbxt) sRLiveEndFragment.vrahqpbl()).vmkneqpo;
                    cdhnwfbx.ivramyku(constraintLayout2, "mBinding.root");
                    hnqsgjbt.adhwqgfj(constraintLayout2, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        ConstraintLayout constraintLayout = ((cmpsfbxt) vrahqpbl()).vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        hnqsgjbt.ameqpsol(((cmpsfbxt) vrahqpbl()).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRLiveEndFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(new com.example.common.event.vmkneqpo("show/room/enter/next/room", Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((cmpsfbxt) vrahqpbl()).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRLiveEndFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomListActivity activity = this.rayksgxt.getActivity();
                ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
                if (showRoomListActivity != null) {
                    ServiceManager.ameqpsol();
                    showRoomListActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        cmpsfbxt cmpsfbxtVar = (cmpsfbxt) vrahqpbl();
        cmpsfbxtVar.vmkneqpo.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}