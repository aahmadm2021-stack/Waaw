package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.LuckyBagListResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.LuckyBagService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.lucky_bag.LuckyBagListViewModel;
import dkwegfbl.vmkneqpo;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.amdpsojb;
import rykwsojt.ivrdsojx;

public final class LuckyBagListDialogFragment extends BaseDialogFragment<amdpsojb> {
    public final cmnpsoju rayksgxt = new cmnpsoju(this);
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final LuckyBagAdapter adhwqgfj = new LuckyBagAdapter(new irckwqgf.vmkneqpo<Long>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment$mAdapter$1
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final Long invoke() {
            return Long.valueOf(this.rayksgxt.vrahqpbl().cmdkheqj());
        }
    });

    public static final class LuckyBagAdapter extends BaseBindingAdapter<LuckyBagListResponse, ivrdsojx> {
        public final irckwqgf.vmkneqpo<Long> iramdesf;

        public LuckyBagAdapter(irckwqgf.vmkneqpo<Long> nowSeconds) {
            cdhnwfbx.adhwqgfj(nowSeconds, "nowSeconds");
            this.iramdesf = nowSeconds;
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_item_lucky_bag_list, viewGroup, false);
            int i2 = R.id.cl_lucky_bag;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_lucky_bag, linearLayoutInflate) != null) {
                i2 = R.id.svga_lucky_bag_float;
                SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag_float, linearLayoutInflate);
                if (sVGAImageView2Icdkqoxt != null) {
                    i2 = R.id.tv_lucky_bag_time_out;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_time_out, linearLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        return new ivrdsojx(linearLayoutInflate, sVGAImageView2Icdkqoxt, textViewIcdkqoxt);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void irdyhqob(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj, List list) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            ivrdsojx ivrdsojxVar = (ivrdsojx) helper.ivramyku;
            LinearLayout linearLayout = ivrdsojxVar.vmkneqpo;
            irckwqgf.vmkneqpo<Long> vmkneqpoVar = this.iramdesf;
            linearLayout.setContentDescription((luckyBagListResponse == null || !luckyBagListResponse.isWaiting(vmkneqpoVar.invoke().longValue())) ? null : ivrdsojxVar.vmkneqpo.getContext().getString(R.string.voiceroom_lucky_bag_waiting, new Object[]{com.example.common.utils.cmykqsjt.rayksgxt(Long.valueOf(luckyBagListResponse.remainingSeconds(vmkneqpoVar.invoke().longValue())))}));
            ivrdsojxVar.ameqpsol.setText(com.example.common.utils.cmykqsjt.rayksgxt(Long.valueOf(luckyBagListResponse != null ? luckyBagListResponse.remainingSeconds(vmkneqpoVar.invoke().longValue()) : 0L)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            ivrdsojx ivrdsojxVar = (ivrdsojx) helper.ivramyku;
            ivrdsojxVar.cmnpsoju.post(new cmdkheqj(helper, 1));
            LinearLayout linearLayout = ivrdsojxVar.vmkneqpo;
            irckwqgf.vmkneqpo<Long> vmkneqpoVar = this.iramdesf;
            linearLayout.setContentDescription((luckyBagListResponse == null || !luckyBagListResponse.isWaiting(vmkneqpoVar.invoke().longValue())) ? null : linearLayout.getContext().getString(R.string.voiceroom_lucky_bag_waiting, new Object[]{com.example.common.utils.cmykqsjt.rayksgxt(Long.valueOf(luckyBagListResponse.remainingSeconds(vmkneqpoVar.invoke().longValue())))}));
            ivrdsojxVar.ameqpsol.setText(com.example.common.utils.cmykqsjt.rayksgxt(Long.valueOf(luckyBagListResponse != null ? luckyBagListResponse.remainingSeconds(vmkneqpoVar.invoke().longValue()) : 0L)));
        }
    }

    public static final class cmnpsoju implements kotlin.rayksgxt<LuckyBagListViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public LuckyBagListViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.LuckyBagListViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final LuckyBagListViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            LuckyBagListViewModel luckyBagListViewModel = this.rayksgxt;
            if (luckyBagListViewModel != null) {
                return luckyBagListViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(LuckyBagListViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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
        RecyclerView recyclerView = ((amdpsojb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        LuckyBagAdapter luckyBagAdapter = this.adhwqgfj;
        recyclerView.setAdapter(luckyBagAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) luckyBagAdapter).irdyhqob = new ikhwpfjl(this, 14);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_lucky_bag_list, viewGroup, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_lucky_bag;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_lucky_bag, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.tv_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                    return new amdpsojb(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        VoiceRoomService.cmnpsoju cmnpsojuVar = vrahqpbl().ivramyku;
        if (cmnpsojuVar != null) {
            ((LuckyBagService) cmnpsojuVar.rayksgxt(LuckyBagService.class)).vrmdykex();
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        LuckyBagListViewModel luckyBagListViewModelVrahqpbl = vrahqpbl();
        luckyBagListViewModelVrahqpbl.cmdkheqj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<LuckyBagListViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LuckyBagListViewModel.vmkneqpo vmkneqpoVar) {
                LuckyBagListViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo;
                LuckyBagListDialogFragment luckyBagListDialogFragment = LuckyBagListDialogFragment.this;
                if (z) {
                    FragmentManager parentFragmentManager = luckyBagListDialogFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo r9 = (LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo) it;
                    String luckBagId = r9.vmkneqpo;
                    cdhnwfbx.adhwqgfj(luckBagId, "luckBagId");
                    String type = r9.cmnpsoju;
                    cdhnwfbx.adhwqgfj(type, "type");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/lucky_bag_result").withString("luckBagId", luckBagId).withString("type", type).navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_voiceroom/dialog/lucky_bag_result");
                } else if (it instanceof LuckyBagListViewModel.vmkneqpo.cmnpsoju) {
                    FragmentManager parentFragmentManager2 = luckyBagListDialogFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                    String luckBagId2 = ((LuckyBagListViewModel.vmkneqpo.cmnpsoju) it).vmkneqpo;
                    cdhnwfbx.adhwqgfj(luckBagId2, "luckBagId");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/open_lucky_bag").withString("luckBagId", luckBagId2).navigation();
                    cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation2).show(parentFragmentManager2, "/module_voiceroom/dialog/open_lucky_bag");
                }
                luckyBagListDialogFragment.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends LuckyBagListResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends LuckyBagListResponse> list) {
                LuckyBagListDialogFragment.this.adhwqgfj.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends LuckyBagListResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends LuckyBagListResponse> list) {
                LuckyBagListDialogFragment.this.adhwqgfj.notifyItemRangeChanged(0, list.size(), "timedown");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) this.ivramyku.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r2) {
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strIvramyku = r2.ivramyku();
                if (strIvramyku == null) {
                    strIvramyku = "";
                }
                vmkneqpoVar.getClass();
                if (SeatsType.vmkneqpo.rayksgxt(strIvramyku)) {
                    LuckyBagListDialogFragment.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final LuckyBagListViewModel vrahqpbl() {
        return (LuckyBagListViewModel) this.rayksgxt.getValue();
    }
}