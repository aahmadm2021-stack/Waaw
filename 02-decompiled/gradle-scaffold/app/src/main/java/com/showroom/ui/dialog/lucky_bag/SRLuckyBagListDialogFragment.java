package com.showroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.cmykqsjt;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.LuckyBagListResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.showroom.ui.viewmodel.floating.SRLuckyBagListViewModel;
import com.showroom.utils.ameqpsol;
import dykhpgtu.acdnwqpo;
import dykhpgtu.rmysgjbx;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;

public final class SRLuckyBagListDialogFragment extends BaseDialogFragment<acdnwqpo> {
    public final cmnpsoju rayksgxt = new cmnpsoju(this);
    public final LuckyBagAdapter ivramyku = new LuckyBagAdapter();

    public static final class LuckyBagAdapter extends BaseBindingAdapter<LuckyBagListResponse, rmysgjbx> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.showroom_item_lucky_bag_list, viewGroup, false);
            int i2 = R.id.cl_lucky_bag;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_lucky_bag, constraintLayoutInflate) != null) {
                i2 = R.id.svga_lucky_bag_float;
                SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag_float, constraintLayoutInflate);
                if (sVGAImageView2Icdkqoxt != null) {
                    i2 = R.id.tv_lucky_bag_time_out;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_time_out, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        return new rmysgjbx(constraintLayoutInflate, sVGAImageView2Icdkqoxt, textViewIcdkqoxt);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void irdyhqob(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj, List list) {
            Long endTimestamp;
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            ((rmysgjbx) helper.ivramyku).ameqpsol.setText(cmykqsjt.rayksgxt(Long.valueOf((luckyBagListResponse == null || (endTimestamp = luckyBagListResponse.getEndTimestamp()) == null) ? 0L : endTimestamp.longValue())));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            Long endTimestamp;
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            rmysgjbx rmysgjbxVar = (rmysgjbx) helper.ivramyku;
            SVGAImageView2 sVGAImageView2 = rmysgjbxVar.cmnpsoju;
            cdhnwfbx.ivramyku(sVGAImageView2, "helper.binding.svgaLuckyBagFloat");
            ameqpsol.vmkneqpo(sVGAImageView2, "voiceroom_lucky_bag.svga");
            rmysgjbxVar.ameqpsol.setText(cmykqsjt.rayksgxt(Long.valueOf((luckyBagListResponse == null || (endTimestamp = luckyBagListResponse.getEndTimestamp()) == null) ? 0L : endTimestamp.longValue())));
        }
    }

    public static final class cmnpsoju implements rayksgxt<SRLuckyBagListViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRLuckyBagListViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.showroom.ui.viewmodel.floating.SRLuckyBagListViewModel, com.showroom.ui.viewmodel.showroom.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SRLuckyBagListViewModel getValue() {
            SRLuckyBagListViewModel sRLuckyBagListViewModel = this.rayksgxt;
            if (sRLuckyBagListViewModel != null) {
                return sRLuckyBagListViewModel;
            }
            Fragment fragment = this.ivramyku;
            cmhnepox viewModelStore = fragment.getViewModelStore();
            ?? r0 = (com.showroom.ui.viewmodel.showroom.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SRLuckyBagListViewModel.class);
            r0.ivramyku();
            this.rayksgxt = r0;
            return r0;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt function) {
            cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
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

    public final void bindData() {
        RecyclerView recyclerView = ((acdnwqpo) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        LuckyBagAdapter luckyBagAdapter = this.ivramyku;
        recyclerView.setAdapter(luckyBagAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) luckyBagAdapter).irdyhqob = new ikhwpfjl(this, 1);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.showroom_fragment_lucky_bag_list, viewGroup, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_lucky_bag;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_lucky_bag, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.tv_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                    return new acdnwqpo(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void setLiveDataObserve(ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        cmnpsoju cmnpsojuVar = this.rayksgxt;
        ((SRLuckyBagListViewModel) cmnpsojuVar.getValue()).ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends LuckyBagListResponse>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.lucky_bag.SRLuckyBagListDialogFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends LuckyBagListResponse> list) {
                SRLuckyBagListDialogFragment.this.ivramyku.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((SRLuckyBagListViewModel) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends LuckyBagListResponse>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.lucky_bag.SRLuckyBagListDialogFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends LuckyBagListResponse> list) {
                SRLuckyBagListDialogFragment.this.ivramyku.notifyItemRangeChanged(0, list.size(), "timedown");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRLuckyBagListViewModel sRLuckyBagListViewModel = (SRLuckyBagListViewModel) cmnpsojuVar.getValue();
        sRLuckyBagListViewModel.vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<SRLuckyBagListViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.lucky_bag.SRLuckyBagListDialogFragment.setLiveDataObserve.3
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRLuckyBagListViewModel.vmkneqpo vmkneqpoVar) {
                SRLuckyBagListViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                if (!(it instanceof SRLuckyBagListViewModel.vmkneqpo.C٠٠٢٥vmkneqpo)) {
                    boolean z = it instanceof SRLuckyBagListViewModel.vmkneqpo.cmnpsoju;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}