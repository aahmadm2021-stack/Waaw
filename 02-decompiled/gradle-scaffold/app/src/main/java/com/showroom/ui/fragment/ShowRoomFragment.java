package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.log.L;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.services.ServiceManager;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class ShowRoomFragment extends BaseFragment<ivknsgbu> {
    public final String ikhwpfjl = "ShowRoomFragment";
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.ShowRoomFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.ShowRoomFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_showroom, (ViewGroup) null, false);
        if (constraintLayoutInflate != null) {
            return new ivknsgbu(constraintLayoutInflate, 0);
        }
        throw new NullPointerException("rootView");
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() throws RuntimeException {
        super.onDestroyView();
        L.vmkneqpo(this.ikhwpfjl, "onDestroyView - 自动清理");
        ((ShowRoomViewModel) this.vrmdykex.getValue()).rayksgxt.rayksgxt();
        List listIvramyku = getChildFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "childFragmentManager.fragments");
        rcmdsgjl.ivramyku(listIvramyku, iacmhnbl.cmnpsoju.class, ShowRoomFragment$dispatchCleanOldData$1.rayksgxt);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ShowRoomViewModel showRoomViewModel = (ShowRoomViewModel) this.vrmdykex.getValue();
        showRoomViewModel.adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SREnterRoomBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ShowRoomFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SREnterRoomBean sREnterRoomBean) {
                final SREnterRoomBean sREnterRoomBean2 = sREnterRoomBean;
                boolean zAdhwqgfj = ServiceManager.adhwqgfj();
                ShowRoomFragment showRoomFragment = this.rayksgxt;
                String str = showRoomFragment.ikhwpfjl;
                if (zAdhwqgfj) {
                    L.ameqpsol(str, "allService 未初始化，跳过 onEnterRoomComplete");
                    ikhwpfjl.cmnpsoju("Service not init");
                } else {
                    L.vmkneqpo(str, "onEnterRoomComplete");
                    List listIvramyku = showRoomFragment.getChildFragmentManager().ameqpsol.ivramyku();
                    cdhnwfbx.ivramyku(listIvramyku, "childFragmentManager.fragments");
                    rcmdsgjl.ivramyku(listIvramyku, iacmhnbl.cmnpsoju.class, new rmykpgbt<iacmhnbl.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ShowRoomFragment$dispatchEnterRoomComplete$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final kotlin.cdhnwfbx invoke(iacmhnbl.cmnpsoju cmnpsojuVar) {
                            iacmhnbl.cmnpsoju lifecycle = cmnpsojuVar;
                            cdhnwfbx.adhwqgfj(lifecycle, "lifecycle");
                            lifecycle.rcwepsjb(sREnterRoomBean2);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}