package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.request.ikhwpfjl;
import com.example.common.utils.log.L;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.showroom.MicMode;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.services.ServiceManager;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.cmykqsjt;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class ShowRoomListFragment extends BaseFragment<cmykqsjt> {
    public static final vmkneqpo rmdnweqx = new vmkneqpo(null);
    public final ViewModelLazy cmdkheqj = androidx.fragment.app.cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.ShowRoomListFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.ShowRoomListFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public SRCommonRoomInfoBean ikhwpfjl;
    public MicMode irdyhqob;
    public boolean vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.fragment_showroom_list, (ViewGroup) null, false);
        int i = R.id.cover;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cover, frameLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.roomFrameLayout;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.roomFrameLayout, frameLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                return new cmykqsjt(frameLayoutInflate, imageViewIcdkqoxt, frameLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt() {
        try {
            MicMode micModeVmkneqpo = this.irdyhqob;
            Integer numCmnpsoju = null;
            if (micModeVmkneqpo == null) {
                MicMode.vmkneqpo vmkneqpoVar = MicMode.ivramyku;
                SRCommonRoomInfoBean sRCommonRoomInfoBean = this.ikhwpfjl;
                String strVrmdykex = sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.vrmdykex() : null;
                vmkneqpoVar.getClass();
                micModeVmkneqpo = MicMode.vmkneqpo.vmkneqpo(strVrmdykex);
            }
            if (micModeVmkneqpo.vmkneqpo()) {
                numCmnpsoju = R.mipmap.bg_sr_multi_person;
            } else {
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = this.ikhwpfjl;
                if (sRCommonRoomInfoBean2 != null) {
                    numCmnpsoju = sRCommonRoomInfoBean2.cmnpsoju();
                }
            }
            com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).irdyhqob().anwgbxtu(numCmnpsoju).icmdnblx(new ikhwpfjl().ikhwpfjl().irdyhqob().cmdkheqj().rkepsjbu(500, 1138).vrmdykex(com.bumptech.glide.load.engine.vrmdykex.cmnpsoju).irneqjbt(true).idynwqps(rcmkpflx.vmkneqpo.vmkneqpo, Boolean.TRUE)).acyesfbt(vrahqpbl().cmnpsoju);
            this.vrmdykex = false;
        } catch (Exception e) {
            L.rayksgxt("ShowRoomListFragment", new Object[]{"Load image error: cover", e});
        }
    }

    public final void irmysgfb() {
        L.ameqpsol("ShowRoomListFragment", "onCleanCover");
        try {
            com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).ihpsofjb(vrahqpbl().cmnpsoju);
            vrahqpbl().cmnpsoju.setImageDrawable((Drawable) null);
            this.vrmdykex = true;
        } catch (Exception e) {
            L.rayksgxt("ShowRoomListFragment", new Object[]{"Clear bitmap error: cover", e});
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        vrahqpbl().ameqpsol.removeAllViews();
        irmysgfb();
    }

    public final void ryqsgofu(SRCommonRoomInfoBean sRCommonRoomInfoBean, boolean z, ShowRoomFragment showRoomFragment) throws RuntimeException {
        this.ikhwpfjl = sRCommonRoomInfoBean;
        this.irdyhqob = null;
        ircdkpjt();
        if (z) {
            vayhefxu(showRoomFragment);
            vakesoft(showRoomFragment);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((vrmdykex) this.cmdkheqj.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ShowRoomListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                SRCommonRoomInfoBean sRCommonRoomInfoBeanVmkneqpo;
                MicMode micMode2 = micMode;
                if (micMode2 != null) {
                    vmkneqpo vmkneqpoVar = ShowRoomListFragment.rmdnweqx;
                    ShowRoomListFragment showRoomListFragment = ShowRoomListFragment.this;
                    SREnterRoomBean sREnterRoomBean = ((vrmdykex) showRoomListFragment.cmdkheqj.getValue()).cdhnwfbx;
                    String id = (sREnterRoomBean == null || (sRCommonRoomInfoBeanVmkneqpo = sREnterRoomBean.vmkneqpo()) == null) ? null : sRCommonRoomInfoBeanVmkneqpo.getId();
                    SRCommonRoomInfoBean sRCommonRoomInfoBean = showRoomListFragment.ikhwpfjl;
                    if (cdhnwfbx.vmkneqpo(id, sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.getId() : null)) {
                        showRoomListFragment.irdyhqob = micMode2;
                        showRoomListFragment.ircdkpjt();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void vakesoft(ShowRoomFragment showRoomFragment) {
        View view;
        String id;
        SRCommonRoomInfoBean sRCommonRoomInfoBean = this.ikhwpfjl;
        L.ameqpsol("ShowRoomListFragment", "onLoadNewData   id:" + (sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.getId() : null));
        if (showRoomFragment == null || (view = showRoomFragment.getView()) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        vrahqpbl().ameqpsol.addView(view);
        final SRCommonRoomInfoBean sRCommonRoomInfoBean2 = this.ikhwpfjl;
        L.vmkneqpo(showRoomFragment.ikhwpfjl, "onLoadNewData");
        ShowRoomViewModel showRoomViewModel = (ShowRoomViewModel) showRoomFragment.vrmdykex.getValue();
        if (sRCommonRoomInfoBean2 == null || (id = sRCommonRoomInfoBean2.getId()) == null) {
            id = "";
        }
        showRoomViewModel.ivramyku(id);
        List listIvramyku = showRoomFragment.getChildFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "childFragmentManager.fragments");
        rcmdsgjl.ivramyku(listIvramyku, iacmhnbl.cmnpsoju.class, new rmykpgbt<iacmhnbl.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ShowRoomFragment$dispatchLoadNewData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iacmhnbl.cmnpsoju cmnpsojuVar) {
                iacmhnbl.cmnpsoju lifecycle = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(lifecycle, "lifecycle");
                lifecycle.ivhgbltu(sRCommonRoomInfoBean2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final void vayhefxu(ShowRoomFragment showRoomFragment) throws RuntimeException {
        View view;
        SRCommonRoomInfoBean sRCommonRoomInfoBean = this.ikhwpfjl;
        L.ameqpsol("ShowRoomListFragment", "onCleanOldData  id:" + (sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.getId() : null));
        if (showRoomFragment == null || (view = showRoomFragment.getView()) == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        L.vmkneqpo(showRoomFragment.ikhwpfjl, "onCleanOldData");
        ((ShowRoomViewModel) showRoomFragment.vrmdykex.getValue()).rayksgxt.rayksgxt();
        ServiceManager.rayksgxt();
        List listIvramyku = showRoomFragment.getChildFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "childFragmentManager.fragments");
        rcmdsgjl.ivramyku(listIvramyku, iacmhnbl.cmnpsoju.class, ShowRoomFragment$dispatchCleanOldData$1.rayksgxt);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        this.ikhwpfjl = (SRCommonRoomInfoBean) (arguments != null ? arguments.getSerializable("listItem") : null);
        ircdkpjt();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}