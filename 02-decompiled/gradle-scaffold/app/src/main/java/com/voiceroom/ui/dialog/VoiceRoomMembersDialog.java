package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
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
import com.example.common.widget.VoiceRoomUserMedalView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomMembersAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomMembersViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cdykwstu;
import rykwsojt.vrwepgxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomMembersDialog extends BaseDialogFragment<vrwepgxt> {
    public final cmnpsoju adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final kotlin.rayksgxt rayksgxt = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<VoiceRoomMembersAdapter>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final VoiceRoomMembersAdapter invoke() {
            return new VoiceRoomMembersAdapter();
        }
    });

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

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

    public VoiceRoomMembersDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomMembersViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog$special$$inlined$viewModels$default$2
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
        this.adhwqgfj = new cmnpsoju(this);
    }

    public static void iadhwegf(View view) {
        if (view instanceof VoiceRoomUserMedalView) {
            ((VoiceRoomUserMedalView) view).vmkneqpo();
            return;
        }
        if (view instanceof ImageView) {
            com.example.common.utils.myweqsfj.cmnpsoju((ImageView) view);
        } else {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb((ViewGroup) view).iterator();
            while (true) {
                keqpflxu keqpflxuVar = it;
                if (!keqpflxuVar.hasNext()) {
                    return;
                } else {
                    iadhwegf((View) keqpflxuVar.next());
                }
            }
        }
    }

    public final void bindData() {
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(requireActivity()));
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(mdkepoxu());
        mdkepoxu().rweobxtu(((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku, R.layout.voiceroom_empty_no_list);
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.rmkwqpsb(new ircmdwst(this));
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.idwesgbx = new ircmdwst(this);
        ((com.chad.library.adapter.base.vmkneqpo) mdkepoxu()).irdyhqob = new ircmdwst(this);
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.vrmdykex();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_members, viewGroup, false);
        int i = R.id.bv_online_member;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_online_member, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.members_refresh_layout;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.members_refresh_layout, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                i = R.id.v_line;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_line, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.voice_room_rv_dialog_members;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_dialog_members, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.voice_room_tv_dialog_members_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_members_title, constraintLayoutInflate) != null) {
                            return new vrwepgxt(constraintLayoutInflate, viewIcdkqoxt, smartRefreshLayoutIcdkqoxt, viewIcdkqoxt2, recyclerViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomMembersAdapter mdkepoxu() {
        return (VoiceRoomMembersAdapter) this.rayksgxt.getValue();
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol(), (int) (((double) com.example.common.utils.ikhwpfjl.cmnpsoju()) * 0.7d));
    }

    public final void onDestroyView() {
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.ihpsofjb(true);
        ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.irdyhqob();
        SmartRefreshLayout smartRefreshLayout = ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ameqpsol;
        smartRefreshLayout.idwesgbx = new com.voiceroom.ui.dialog.cmnpsoju(2);
        smartRefreshLayout.rmkwqpsb(new com.voiceroom.ui.dialog.cmnpsoju(3));
        keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb(((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku).iterator();
        while (true) {
            keqpflxu keqpflxuVar = it;
            if (!keqpflxuVar.hasNext()) {
                ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter((RecyclerView.Adapter) null);
                ((vrwepgxt) ((BaseDialogFragment) this).mBinding).ivramyku.getRecycledViewPool().clear();
                ((com.chad.library.adapter.base.vmkneqpo) mdkepoxu()).irdyhqob = null;
                mdkepoxu().vmnepjlt((List) null);
                super.onDestroyView();
                return;
            }
            iadhwegf((View) keqpflxuVar.next());
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((VoiceRoomMembersViewModel) this.ivramyku.getValue()).ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends cdykwstu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends cdykwstu> list) {
                List<? extends cdykwstu> list2 = list;
                Collection collection = (Collection) list2;
                VoiceRoomMembersDialog voiceRoomMembersDialog = VoiceRoomMembersDialog.this;
                if (collection != null && !collection.isEmpty()) {
                    voiceRoomMembersDialog.mdkepoxu().vmnepjlt(list2);
                }
                ((vrwepgxt) ((BaseDialogFragment) voiceRoomMembersDialog).mBinding).ameqpsol.ihpsofjb(true);
                ((vrwepgxt) ((BaseDialogFragment) voiceRoomMembersDialog).mBinding).ameqpsol.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) this.adhwqgfj.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomMembersDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                List<? extends VoiceRoomInfoBean.MicInfo> it = list;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                ArrayList arrayList = new ArrayList();
                Iterator it2 = ((Iterable) it).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    VoiceRoomInfoBean.User userIvramyku = ((VoiceRoomInfoBean.MicInfo) it2.next()).ivramyku();
                    String id = userIvramyku != null ? userIvramyku.getId() : null;
                    if (id != null) {
                        arrayList.add(id);
                    }
                }
                VoiceRoomMembersAdapter voiceRoomMembersAdapterMdkepoxu = VoiceRoomMembersDialog.this.mdkepoxu();
                Set list2 = kotlin.collections.neqsfblt.hnqsgjbt(arrayList);
                voiceRoomMembersAdapterMdkepoxu.getClass();
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(list2, "list");
                HashSet hashSet = new HashSet();
                HashSet<String> other = voiceRoomMembersAdapterMdkepoxu.iramdesf;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(other, "other");
                Set setMdeqsofl = kotlin.collections.neqsfblt.mdeqsofl(list2);
                setMdeqsofl.removeAll(other);
                hashSet.addAll(setMdeqsofl);
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(other, "<this>");
                Set setMdeqsofl2 = kotlin.collections.neqsfblt.mdeqsofl(other);
                setMdeqsofl2.removeAll(list2);
                hashSet.addAll(setMdeqsofl2);
                other.clear();
                other.addAll(list2);
                Iterable data = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomMembersAdapterMdkepoxu).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(data, "data");
                int i = 0;
                for (Object obj : data) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
                        throw null;
                    }
                    if (kotlin.collections.neqsfblt.rachnptu(hashSet, ((cdykwstu) obj).rmdnweqx())) {
                        voiceRoomMembersAdapterMdkepoxu.notifyItemChanged(i, voiceRoomMembersAdapterMdkepoxu.idynwqps);
                    }
                    i = i2;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}