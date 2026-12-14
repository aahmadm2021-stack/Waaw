package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager.widget.ViewPager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.EmoticonsResponse;
import com.showroom.ui.fragment.ShowRoomEmoticonsFragment;
import com.showroom.ui.viewmodel.ShowRoomEmoticonsViewModel;
import dykhpgtu.cyhsoblu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class ShowRoomEmoticonsDialog extends BaseDialogFragment<cyhsoblu> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomEmoticonsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.ShowRoomEmoticonsDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.ShowRoomEmoticonsDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ArrayList<Fragment> ivramyku = new ArrayList<>();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cyhsoblu) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomEmoticonsDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomEmoticonsDialog.this.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
        ((ShowRoomEmoticonsViewModel) this.rayksgxt.getValue()).ivramyku();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.showroom_dialog_emoticons, (ViewGroup) null, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bottomLine;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
                i = R.id.cl_dialog;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog, constraintLayoutInflate) != null) {
                    i = R.id.cl_emoticons_list;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_emoticons_list, constraintLayoutInflate) != null) {
                        i = R.id.mi_emoticons_list;
                        MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_emoticons_list, constraintLayoutInflate);
                        if (magicIndicatorIcdkqoxt != null) {
                            i = R.id.view_out_side;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_out_side, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                i = R.id.vp_emoticons_list;
                                ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_emoticons_list, constraintLayoutInflate);
                                if (viewPagerIcdkqoxt != null) {
                                    return new cyhsoblu(viewIcdkqoxt, viewIcdkqoxt2, constraintLayoutInflate, viewPagerIcdkqoxt, magicIndicatorIcdkqoxt);
                                }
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

    public final void iadhwegf(FragmentManager fragmentManager) {
        super.show(fragmentManager, "ShowRoomEmoticonsDialog");
    }

    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter((iamdwpsu.vmkneqpo) null);
            this.ivramyku.clear();
            ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ameqpsol.setNavigator(null);
        } catch (Exception unused) {
        }
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol(), -1);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ShowRoomEmoticonsViewModel showRoomEmoticonsViewModel = (ShowRoomEmoticonsViewModel) viewModelLazy.getValue();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        showRoomEmoticonsViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomEmoticonsDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    ShowRoomEmoticonsDialog.this.dismissAllowingStateLoss();
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((ShowRoomEmoticonsViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<ArrayList<EmoticonsResponse>, cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomEmoticonsDialog.onViewCreated.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(ArrayList<EmoticonsResponse> arrayList) {
                ArrayList<EmoticonsResponse> list = arrayList;
                ShowRoomEmoticonsDialog showRoomEmoticonsDialog = ShowRoomEmoticonsDialog.this;
                ArrayList<Fragment> arrayList2 = showRoomEmoticonsDialog.ivramyku;
                arrayList2.clear();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "list");
                for (EmoticonsResponse emoticonsResponse : list) {
                    ShowRoomEmoticonsFragment.vmkneqpo vmkneqpoVar = ShowRoomEmoticonsFragment.cmdkheqj;
                    String id = emoticonsResponse.getId();
                    vmkneqpoVar.getClass();
                    ShowRoomEmoticonsFragment showRoomEmoticonsFragment = new ShowRoomEmoticonsFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("string_id", id);
                    showRoomEmoticonsFragment.setArguments(bundle2);
                    arrayList2.add(showRoomEmoticonsFragment);
                }
                ViewPager viewPager = ((cyhsoblu) ((BaseDialogFragment) showRoomEmoticonsDialog).mBinding).ivramyku;
                FragmentManager childFragmentManager = showRoomEmoticonsDialog.getChildFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                viewPager.setAdapter(new rdynqpgu.rayksgxt(childFragmentManager, arrayList2));
                vraepsgx.vmkneqpo vmkneqpoVar2 = new vraepsgx.vmkneqpo(showRoomEmoticonsDialog.getContext());
                vmkneqpoVar2.setAdjustMode(false);
                vmkneqpoVar2.setAdapter(new rmdnweqx(list, showRoomEmoticonsDialog));
                ((cyhsoblu) ((BaseDialogFragment) showRoomEmoticonsDialog).mBinding).ameqpsol.setNavigator(vmkneqpoVar2);
                ((cyhsoblu) ((BaseDialogFragment) showRoomEmoticonsDialog).mBinding).ivramyku.cmnpsoju(new com.showroom.widgets.rmykpgbt(((cyhsoblu) ((BaseDialogFragment) showRoomEmoticonsDialog).mBinding).ameqpsol));
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}