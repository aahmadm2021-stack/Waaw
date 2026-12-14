package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.showroom.ShowRoomInviteMicUserResponse;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.showroom.ui.adapter.SRInviteMicUserAdapter;
import com.showroom.ui.viewmodel.linkMic.SRHostInviteMicUserViewModel;
import dykhpgtu.ihpsofjb;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dnwesjlx;

public final class SRHostInviteMicUserDialog extends BaseDialogFragment<ihpsofjb> {
    public final SRInviteMicUserAdapter ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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

    public SRHostInviteMicUserDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRHostInviteMicUserDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRHostInviteMicUserViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostInviteMicUserDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.ivramyku = new SRInviteMicUserAdapter();
    }

    public final void bindData() {
        RecyclerView recyclerView = ((ihpsofjb) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        SRInviteMicUserAdapter sRInviteMicUserAdapter = this.ivramyku;
        recyclerView.setAdapter(sRInviteMicUserAdapter);
        if (((com.chad.library.adapter.base.vmkneqpo) sRInviteMicUserAdapter).myweqsfj == null) {
            sRInviteMicUserAdapter.rweobxtu(((ihpsofjb) ((BaseDialogFragment) this).mBinding).cmnpsoju, R.layout.view_sr_empty);
        }
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).ameqpsol.myweqsfj(true);
        SmartRefreshLayout smartRefreshLayout = ((ihpsofjb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        smartRefreshLayout.idwesgbx = new ameqpsol(this);
        smartRefreshLayout.rmkwqpsb(new ameqpsol(this));
        ((com.chad.library.adapter.base.vmkneqpo) sRInviteMicUserAdapter).rmdnweqx = new ameqpsol(this);
        SRHostInviteMicUserViewModel sRHostInviteMicUserViewModelIadhwegf = iadhwegf();
        sRHostInviteMicUserViewModelIadhwegf.ivramyku(sRHostInviteMicUserViewModelIadhwegf.vrmdykex);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_host_invite_mic_user, viewGroup, false);
        int i = R.id.rvInviteUser;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvInviteUser, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.srlInviteUser;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlInviteUser, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                i = R.id.tvTitle;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.vBackground;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vBackground, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.vDivider;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vDivider, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            return new ihpsofjb(viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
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

    public final SRHostInviteMicUserViewModel iadhwegf() {
        return (SRHostInviteMicUserViewModel) this.rayksgxt.getValue();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRHostInviteMicUserViewModel sRHostInviteMicUserViewModelIadhwegf = iadhwegf();
        sRHostInviteMicUserViewModelIadhwegf.adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<ShowRoomInviteMicUserResponse.User, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostInviteMicUserDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ShowRoomInviteMicUserResponse.User user) {
                String strValueOf;
                ShowRoomInviteMicUserResponse.User user2 = user;
                cdhnwfbx.adhwqgfj(user2, "user");
                SRHostInviteMicUserDialog sRHostInviteMicUserDialog = SRHostInviteMicUserDialog.this;
                SRInviteMicUserAdapter sRInviteMicUserAdapter = sRHostInviteMicUserDialog.ivramyku;
                List list = ((com.chad.library.adapter.base.vmkneqpo) sRInviteMicUserAdapter).neqsfblt;
                cdhnwfbx.ivramyku(list, "mAdapter.data");
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (cdhnwfbx.vmkneqpo(((ShowRoomInviteMicUserResponse.User) it.next()).rayksgxt(), user2.rayksgxt())) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    sRInviteMicUserAdapter.ivhgbltu(i);
                }
                String str = sRHostInviteMicUserDialog.iadhwegf().ikhwpfjl;
                if (str == null || (strValueOf = str.toString()) == null) {
                    strValueOf = String.valueOf(((com.chad.library.adapter.base.vmkneqpo) sRInviteMicUserAdapter).neqsfblt.size());
                }
                ((ihpsofjb) ((BaseDialogFragment) sRHostInviteMicUserDialog).mBinding).rayksgxt.setText(Html.fromHtml(sRHostInviteMicUserDialog.getString(R.string.showroom_text_invite_users_to_join, new Object[]{strValueOf})));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<dnwesjlx<ShowRoomInviteMicUserResponse.User>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostInviteMicUserDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<ShowRoomInviteMicUserResponse.User> dnwesjlxVar) {
                String strValueOf;
                dnwesjlx<ShowRoomInviteMicUserResponse.User> dnwesjlxVar2 = dnwesjlxVar;
                boolean z = dnwesjlxVar2.ameqpsol;
                SRHostInviteMicUserDialog sRHostInviteMicUserDialog = SRHostInviteMicUserDialog.this;
                SRInviteMicUserAdapter sRInviteMicUserAdapter = sRHostInviteMicUserDialog.ivramyku;
                if (z) {
                    sRInviteMicUserAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                } else {
                    sRInviteMicUserAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                }
                String str = sRHostInviteMicUserDialog.iadhwegf().ikhwpfjl;
                if (str == null || (strValueOf = str.toString()) == null) {
                    strValueOf = String.valueOf(dnwesjlxVar2.vmkneqpo.size());
                }
                ((ihpsofjb) ((BaseDialogFragment) sRHostInviteMicUserDialog).mBinding).rayksgxt.setText(Html.fromHtml(sRHostInviteMicUserDialog.getString(R.string.showroom_text_invite_users_to_join, new Object[]{strValueOf})));
                ((ihpsofjb) ((BaseDialogFragment) sRHostInviteMicUserDialog).mBinding).ameqpsol.ihpsofjb(true);
                ((ihpsofjb) ((BaseDialogFragment) sRHostInviteMicUserDialog).mBinding).ameqpsol.irdyhqob();
                if (!dnwesjlxVar2.rayksgxt) {
                    ((ihpsofjb) ((BaseDialogFragment) sRHostInviteMicUserDialog).mBinding).ameqpsol.rmdnweqx();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}