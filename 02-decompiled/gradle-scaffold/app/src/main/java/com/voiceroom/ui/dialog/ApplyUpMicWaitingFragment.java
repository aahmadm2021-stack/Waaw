package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.DialogInterface;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.ApplyUpMicListResponse;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.ui.adapter.ApplyUpMicAdapter;
import com.voiceroom.ui.viewmodel.ApplyUpMicWaitingViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dnwesjlx;
import rykwsojt.cdykwstu;

public final class ApplyUpMicWaitingFragment extends BaseDialogFragment<cdykwstu> {
    public final ApplyUpMicAdapter adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ApplyUpMicWaitingFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(ApplyUpMicWaitingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.adhwqgfj = new ApplyUpMicAdapter();
    }

    public final void bindData() {
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) this.ivramyku.getValue()).adhwqgfj.rayksgxt();
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            dismissAllowingStateLoss();
            return;
        }
        iadhwegf().ivramyku = strVmnepjlt;
        RecyclerView recyclerView = ((cdykwstu) ((BaseDialogFragment) this).mBinding).rayksgxt;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        ApplyUpMicAdapter applyUpMicAdapter = this.adhwqgfj;
        recyclerView.setAdapter(applyUpMicAdapter);
        if (((com.chad.library.adapter.base.vmkneqpo) applyUpMicAdapter).myweqsfj == null) {
            applyUpMicAdapter.rweobxtu(((cdykwstu) ((BaseDialogFragment) this).mBinding).rayksgxt, R.layout.voiceroom_empty_with_pic);
            FrameLayout frameLayout = ((com.chad.library.adapter.base.vmkneqpo) applyUpMicAdapter).myweqsfj;
            if (frameLayout != null) {
                ImageView imageViewFindViewById = frameLayout.findViewById(R.id.imageview);
                ImageView imageView = imageViewFindViewById instanceof ImageView ? imageViewFindViewById : null;
                if (imageView != null) {
                    imageView.setImageResource(R.mipmap.voiceroom_apply_mic_list_empty);
                }
            }
        }
        SmartRefreshLayout smartRefreshLayout = ((cdykwstu) ((BaseDialogFragment) this).mBinding).ivramyku;
        smartRefreshLayout.idwesgbx = new ameqpsol(this);
        smartRefreshLayout.rmkwqpsb(new ameqpsol(this));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cdykwstu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ApplyUpMicWaitingFragment applyUpMicWaitingFragment = ApplyUpMicWaitingFragment.this;
                if (((cdykwstu) ((BaseDialogFragment) applyUpMicWaitingFragment).mBinding).ameqpsol.isSelected()) {
                    applyUpMicWaitingFragment.iadhwegf().adhwqgfj();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) applyUpMicAdapter).rmdnweqx = new ameqpsol(this);
        iadhwegf().ivramyku(0, null);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_apply_up_mic_waiting, viewGroup, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.iv_clear_list;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_clear_list, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.rv_waiting_member_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_waiting_member_list, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.srl_apply_up_mic_list;
                    SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_apply_up_mic_list, constraintLayoutInflate);
                    if (smartRefreshLayoutIcdkqoxt != null) {
                        i = R.id.tv_wait_list_count;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_wait_list_count, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.view;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new cdykwstu(viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final ApplyUpMicWaitingViewModel iadhwegf() {
        return (ApplyUpMicWaitingViewModel) this.rayksgxt.getValue();
    }

    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
        ((VoiceRoomViewModel) this.ivramyku.getValue()).irdyhqob.ihpsofjb(0);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        iadhwegf().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer it = num;
                ApplyUpMicWaitingFragment applyUpMicWaitingFragment = ApplyUpMicWaitingFragment.this;
                ((cdykwstu) ((BaseDialogFragment) applyUpMicWaitingFragment).mBinding).adhwqgfj.setText(Html.fromHtml(String.format(StringExtKt.rayksgxt(R.string.voiceroom_apply_mic_waiting_list), Arrays.copyOf(new Object[]{it}, 1))));
                TextView textView = ((cdykwstu) ((BaseDialogFragment) applyUpMicWaitingFragment).mBinding).ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                textView.setSelected(it.intValue() > 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<dnwesjlx<ApplyUpMicListResponse.User>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<ApplyUpMicListResponse.User> dnwesjlxVar) {
                dnwesjlx<ApplyUpMicListResponse.User> dnwesjlxVar2 = dnwesjlxVar;
                ApplyUpMicWaitingFragment applyUpMicWaitingFragment = ApplyUpMicWaitingFragment.this;
                ((cdykwstu) ((BaseDialogFragment) applyUpMicWaitingFragment).mBinding).ivramyku.ihpsofjb(true);
                ((cdykwstu) ((BaseDialogFragment) applyUpMicWaitingFragment).mBinding).ivramyku.irdyhqob();
                boolean z = dnwesjlxVar2.ameqpsol;
                ApplyUpMicAdapter applyUpMicAdapter = applyUpMicWaitingFragment.adhwqgfj;
                if (z) {
                    applyUpMicAdapter.vmnepjlt(dnwesjlxVar2.vmkneqpo);
                } else {
                    applyUpMicAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ApplyUpMicWaitingViewModel applyUpMicWaitingViewModelIadhwegf = iadhwegf();
        applyUpMicWaitingViewModelIadhwegf.vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                ApplyUpMicWaitingFragment.this.showLoading(Boolean.valueOf(bool.booleanValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}