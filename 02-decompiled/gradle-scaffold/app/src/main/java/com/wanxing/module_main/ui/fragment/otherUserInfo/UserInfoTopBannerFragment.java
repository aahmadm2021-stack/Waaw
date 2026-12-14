package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.neqsfblt;
import com.example.module_net.response.ImageBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.adapter.OtherUserIndicatorView;
import com.wanxing.module_main.ui.adapter.cmdkheqj;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import com.youth.banner.Banner;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.icmykgfx;

public final class UserInfoTopBannerFragment extends BaseFragment<icmykgfx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTopBannerFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<androidx.lifecycle.icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTopBannerFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public cmdkheqj vrmdykex;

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_top_banner, (ViewGroup) null, false);
        int i = R.id.banner_user_info;
        Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.banner_user_info, constraintLayoutInflate);
        if (bannerIcdkqoxt != null) {
            i = R.id.indicatorView;
            OtherUserIndicatorView otherUserIndicatorView = (OtherUserIndicatorView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.indicatorView, constraintLayoutInflate);
            if (otherUserIndicatorView != null) {
                i = R.id.view_user_info_top;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_user_info_top, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    return new icmykgfx(constraintLayoutInflate, bannerIcdkqoxt, otherUserIndicatorView, viewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((UserInfoViewModel) this.ikhwpfjl.getValue()).ircmdwst.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends ImageBean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoTopBannerFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ImageBean> list) {
                List<? extends ImageBean> list2 = list;
                UserInfoTopBannerFragment userInfoTopBannerFragment = UserInfoTopBannerFragment.this;
                userInfoTopBannerFragment.vrahqpbl().ameqpsol.setVisibility(list2.size() <= 1 ? 4 : 0);
                userInfoTopBannerFragment.vrahqpbl().cmnpsoju.setDatas(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        icmykgfx icmykgfxVarVrahqpbl = vrahqpbl();
        icmykgfxVarVrahqpbl.cmnpsoju.setOnBannerListener(new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 15));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        icmykgfx icmykgfxVarVrahqpbl = vrahqpbl();
        icmykgfxVarVrahqpbl.rayksgxt.setBackground(new aknpgflt.vmkneqpo());
        this.vrmdykex = new cmdkheqj();
        vrahqpbl().cmnpsoju.setAdapter(this.vrmdykex);
        vrahqpbl().cmnpsoju.isAutoLoop(false);
        vrahqpbl().cmnpsoju.addBannerLifecycleObserver(this);
        icmykgfx icmykgfxVarVrahqpbl2 = vrahqpbl();
        icmykgfxVarVrahqpbl2.cmnpsoju.setIndicator(vrahqpbl().ameqpsol, false);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}