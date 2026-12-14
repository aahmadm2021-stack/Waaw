package com.voiceroom.ui.dialog.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.ui.fragment.pk.VoiceRoomPKRedBlueRakingFragment;
import com.voiceroom.ui.fragment.pk.VoiceRoomPKRedRankingFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.widgets.ihpsofjb;
import com.voiceroom.widgets.pk.VoiceRoomPkRakingViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.acdnwqpo;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPKRankingDialog extends BaseDialogFragment<acdnwqpo> {
    public String rayksgxt = "BLUE";
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRankingDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRankingDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo {
        public final Fragment cmnpsoju;
        public final int vmkneqpo;

        public vmkneqpo(int i, Fragment fragment) {
            cdhnwfbx.adhwqgfj(fragment, "fragment");
            this.vmkneqpo = i;
            this.cmnpsoju = fragment;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof vmkneqpo)) {
                return false;
            }
            vmkneqpo vmkneqpoVar = (vmkneqpo) obj;
            return this.vmkneqpo == vmkneqpoVar.vmkneqpo && cdhnwfbx.vmkneqpo(this.cmnpsoju, vmkneqpoVar.cmnpsoju);
        }

        public final int hashCode() {
            return this.cmnpsoju.hashCode() + (Integer.hashCode(this.vmkneqpo) * 31);
        }

        public final String toString() {
            return "PageBean(titleId=" + this.vmkneqpo + ", fragment=" + this.cmnpsoju + ")";
        }
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ViewModelLazy viewModelLazy = this.ivramyku;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
        vmkneqpo vmkneqpoVar = new vmkneqpo(R.string.voiceroom_text_blue, new VoiceRoomPKRedBlueRakingFragment(voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null));
        VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
        Iterable iterableAdhwqgfj = rachnptu.adhwqgfj(new vmkneqpo(R.string.voiceroom_text_red, new VoiceRoomPKRedRankingFragment(voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null)), vmkneqpoVar);
        ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ivramyku.setOffscreenPageLimit(iterableAdhwqgfj.size());
        VoiceRoomPkRakingViewPager voiceRoomPkRakingViewPager = ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ivramyku;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
        Iterable iterable = iterableAdhwqgfj;
        ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((vmkneqpo) it.next()).cmnpsoju);
        }
        voiceRoomPkRakingViewPager.setAdapter(new rdynqpgu.rayksgxt(childFragmentManager, arrayList));
        vraepsgx.vmkneqpo vmkneqpoVar2 = new vraepsgx.vmkneqpo(getContext());
        vmkneqpoVar2.setAdjustMode(false);
        vmkneqpoVar2.setAdapter(new cmnpsoju(iterableAdhwqgfj, this));
        ((acdnwqpo) ((BaseDialogFragment) this).mBinding).rayksgxt.setNavigator(vmkneqpoVar2);
        acdnwqpo acdnwqpoVar = (acdnwqpo) ((BaseDialogFragment) this).mBinding;
        acdnwqpoVar.ivramyku.cmnpsoju(new ihpsofjb(acdnwqpoVar.rayksgxt));
        String str = this.rayksgxt;
        if (cdhnwfbx.vmkneqpo(str, "BLUE")) {
            ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ivramyku.setCurrentItem(1);
        } else if (cdhnwfbx.vmkneqpo(str, "RED")) {
            ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ivramyku.setCurrentItem(0);
        }
        acdnwqpo acdnwqpoVar2 = (acdnwqpo) ((BaseDialogFragment) this).mBinding;
        acdnwqpoVar2.rayksgxt.vmkneqpo(acdnwqpoVar2.ivramyku.getCurrentItem());
        ((acdnwqpo) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new com.voiceroom.ui.dialog.pk.vmkneqpo(this, 0));
        ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(4));
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_locale_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_pk_ranking, viewGroup, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.iv_voice_room_pk_ranking_del;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_pk_ranking_del, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_voice_room_pk_ranking_more;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_pk_ranking_more, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.tab_view;
                    MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tab_view, constraintLayoutInflate);
                    if (magicIndicatorIcdkqoxt != null) {
                        i = R.id.view_voice_room_pk_ranking;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_pk_ranking, constraintLayoutInflate) != null) {
                            i = R.id.viewpager;
                            VoiceRoomPkRakingViewPager voiceRoomPkRakingViewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                            if (voiceRoomPkRakingViewPagerIcdkqoxt != null) {
                                return new acdnwqpo(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, magicIndicatorIcdkqoxt, voiceRoomPkRakingViewPagerIcdkqoxt);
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

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}