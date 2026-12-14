package com.wanxing.module_login.ui.fragment;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import cmyqfblx.cmdkheqj;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_login.ui.viewmodel.LoginBannerViewModel;
import icdyhqxu.vmkneqpo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.neqsfblt;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;

public abstract class AbstractBannerFragment<D, T extends icdyhqxu.vmkneqpo> extends BaseFragment<T> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(LoginBannerViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.fragment.AbstractBannerFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.fragment.AbstractBannerFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public boolean vrmdykex;

    public final void ircdkpjt() {
        LoginBannerViewModel loginBannerViewModel = (LoginBannerViewModel) this.ikhwpfjl.getValue();
        if (loginBannerViewModel.cmdkheqj != null) {
            try {
                synchronized (loginBannerViewModel.rmdnweqx) {
                    try {
                        Collection collection = (List) loginBannerViewModel.ikhwpfjl.rayksgxt();
                        ArrayList arrayListIvmyhnfx = collection != null ? neqsfblt.ivmyhnfx(collection) : new ArrayList();
                        cmdkheqj cmdkheqjVarRayksgxt = rachnptu.rayksgxt(arrayListIvmyhnfx);
                        Integer num = loginBannerViewModel.cmdkheqj;
                        if (num != null && cmdkheqjVarRayksgxt.adhwqgfj(num.intValue())) {
                            Integer num2 = loginBannerViewModel.cmdkheqj;
                            cdhnwfbx.ameqpsol(num2);
                            arrayListIvmyhnfx.remove(num2.intValue());
                            loginBannerViewModel.ikhwpfjl.ihpsofjb(arrayListIvmyhnfx);
                        }
                        Collection collection2 = (List) loginBannerViewModel.adhwqgfj.rayksgxt();
                        ArrayList arrayListIvmyhnfx2 = collection2 != null ? neqsfblt.ivmyhnfx(collection2) : new ArrayList();
                        cmdkheqj cmdkheqjVarRayksgxt2 = rachnptu.rayksgxt(arrayListIvmyhnfx2);
                        Integer num3 = loginBannerViewModel.cmdkheqj;
                        if (num3 != null && cmdkheqjVarRayksgxt2.adhwqgfj(num3.intValue())) {
                            Integer num4 = loginBannerViewModel.cmdkheqj;
                            cdhnwfbx.ameqpsol(num4);
                            arrayListIvmyhnfx2.remove(num4.intValue());
                            loginBannerViewModel.adhwqgfj.ihpsofjb(arrayListIvmyhnfx2);
                        }
                        Collection collection3 = (Collection) loginBannerViewModel.adhwqgfj.rayksgxt();
                        if (collection3 == null || collection3.isEmpty()) {
                            loginBannerViewModel.irdyhqob.ihpsofjb(Boolean.TRUE);
                        }
                        kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                Log.e(loginBannerViewModel.ivramyku, "删除banner时出现异常:" + e);
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public void onDestroyView() {
        this.vrmdykex = false;
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Class<D> clsVayhefxu;
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("json")) == null || (clsVayhefxu = vayhefxu()) == null) {
            return;
        }
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(viewLifecycleOwner), irayejlu.vmkneqpo, null, new AbstractBannerFragment$parseData$1$1$1(string, clsVayhefxu, this, null), 2);
    }

    public abstract Class<D> vayhefxu();

    public void irmysgfb() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public void vknwsglu() {
    }

    public void vakesoft(D d) {
    }
}