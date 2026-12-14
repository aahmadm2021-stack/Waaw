package com.wanxing.module_main.ui.dialog;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.viewpager.widget.ViewPager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.wanxing.module_main.ui.fragment.ShareFriendFragment;
import com.wanxing.module_main.ui.fragment.ShareRecentContactFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class ShareContactDialogFragment extends BaseDialogFragment<vradygfx.vrmdykex> {
    public final List<vmkneqpo> rayksgxt = rachnptu.adhwqgfj(new vmkneqpo(StringExtKt.rayksgxt(R.string.text_recent_contact), new ShareRecentContactFragment()), new vmkneqpo(StringExtKt.rayksgxt(R.string.text_Friends), new ShareFriendFragment()));
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.present.rmdnweqx.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.dialog.ShareContactDialogFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.dialog.ShareContactDialogFragment$special$$inlined$activityViewModels$default$2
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
        public final String vmkneqpo;

        public vmkneqpo(String title, Fragment fragment) {
            cdhnwfbx.adhwqgfj(title, "title");
            cdhnwfbx.adhwqgfj(fragment, "fragment");
            this.vmkneqpo = title;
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
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, vmkneqpoVar.vmkneqpo) && cdhnwfbx.vmkneqpo(this.cmnpsoju, vmkneqpoVar.cmnpsoju);
        }

        public final int hashCode() {
            return this.cmnpsoju.hashCode() + (this.vmkneqpo.hashCode() * 31);
        }

        public final String toString() {
            return "ShareContactTabData(title=" + this.vmkneqpo + ", fragment=" + this.cmnpsoju + ")";
        }
    }

    public final void bindData() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        boolean z = requireActivity().getWindow().getDecorView().findViewById(R.id.content) instanceof ViewGroup;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf = iadhwegf();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("roomId", "")) == null) {
            string = "";
        }
        rmdnweqxVarIadhwegf.ivramyku = string;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf2 = iadhwegf();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("roomName", "")) == null) {
            string2 = "";
        }
        rmdnweqxVarIadhwegf2.adhwqgfj = string2;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf3 = iadhwegf();
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("roomCover", "")) == null) {
            string3 = "";
        }
        rmdnweqxVarIadhwegf3.ikhwpfjl = string3;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf4 = iadhwegf();
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString("roomGameName", "")) == null) {
            string4 = "";
        }
        rmdnweqxVarIadhwegf4.vrmdykex = string4;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf5 = iadhwegf();
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string5 = arguments5.getString("roomGameIcon", "")) == null) {
            string5 = "";
        }
        rmdnweqxVarIadhwegf5.irdyhqob = string5;
        com.wanxing.module_main.present.rmdnweqx rmdnweqxVarIadhwegf6 = iadhwegf();
        Bundle arguments6 = getArguments();
        if (arguments6 != null && (string6 = arguments6.getString("micMode", "")) != null) {
            str = string6;
        }
        rmdnweqxVarIadhwegf6.cmdkheqj = str;
        ViewPager viewPager = ((vradygfx.vrmdykex) ((BaseDialogFragment) this).mBinding).ivramyku;
        FragmentManager childFragmentManager = getChildFragmentManager();
        cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
        Iterable iterable = this.rayksgxt;
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((vmkneqpo) it.next()).cmnpsoju);
        }
        viewPager.setAdapter(new rdynqpgu.rayksgxt(childFragmentManager, arrayList));
        ((vradygfx.vrmdykex) ((BaseDialogFragment) this).mBinding).ivramyku.setOffscreenPageLimit(iterable.size());
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(getContext());
        vmkneqpoVar.setAdapter(new vrdkhpbx(this));
        ((vradygfx.vrmdykex) ((BaseDialogFragment) this).mBinding).rayksgxt.setNavigator(vmkneqpoVar);
        vradygfx.vrmdykex vrmdykexVar = (vradygfx.vrmdykex) ((BaseDialogFragment) this).mBinding;
        vrmdykexVar.ivramyku.cmnpsoju(new vykhwqgb.ameqpsol(vrmdykexVar.rayksgxt));
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        return com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 600.0f);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.chat_dialog_fragment_share_to_contact, (ViewGroup) null, false);
        int i = R.id.bv_voice_room_share;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_share, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            ConstraintLayout constraintLayout = constraintLayoutInflate;
            i = R.id.line;
            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.mi_share_contact;
                MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_share_contact, constraintLayoutInflate);
                if (magicIndicatorIcdkqoxt != null) {
                    i = R.id.viewpager;
                    ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                    if (viewPagerIcdkqoxt != null) {
                        return new vradygfx.vrmdykex(viewIcdkqoxt, viewIcdkqoxt2, constraintLayout, viewPagerIcdkqoxt, magicIndicatorIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final com.wanxing.module_main.present.rmdnweqx iadhwegf() {
        return (com.wanxing.module_main.present.rmdnweqx) this.ivramyku.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}