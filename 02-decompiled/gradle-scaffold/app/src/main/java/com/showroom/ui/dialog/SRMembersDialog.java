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
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.showroom.ui.adapter.SRMembersAdapter;
import com.showroom.ui.viewmodel.SRMembersViewModel;
import dykhpgtu.ivknsgbu;
import dykhpgtu.myweqsfj;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dnwesjlx;

public final class SRMembersDialog extends BaseDialogFragment<myweqsfj> {
    public boolean adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final kotlin.rayksgxt rayksgxt = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<SRMembersAdapter>() { // from class: com.showroom.ui.dialog.SRMembersDialog$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final SRMembersAdapter invoke() {
            return new SRMembersAdapter();
        }
    });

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

    public SRMembersDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.SRMembersDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRMembersViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRMembersDialog$special$$inlined$viewModels$default$2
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
    }

    public static void iadhwegf(SRMembersDialog sRMembersDialog, vmdkhoft.rayksgxt rayksgxtVar) {
        hnqsgjbt.adhwqgfj(((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).rayksgxt.cmnpsoju, false);
        ((SRMembersViewModel) sRMembersDialog.ivramyku.getValue()).ivramyku(0);
    }

    public static void vrahqpbl(SRMembersDialog sRMembersDialog, vmdkhoft.rayksgxt it) {
        cdhnwfbx.adhwqgfj(it, "it");
        hnqsgjbt.adhwqgfj(((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).rayksgxt.cmnpsoju, false);
        SRMembersViewModel sRMembersViewModel = (SRMembersViewModel) sRMembersDialog.ivramyku.getValue();
        sRMembersViewModel.ivramyku(sRMembersViewModel.ivramyku);
    }

    public final void bindData() {
        RecyclerView recyclerView = ((myweqsfj) ((BaseDialogFragment) this).mBinding).ivramyku;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(vcdkgjlt());
        hnqsgjbt.adhwqgfj(((myweqsfj) ((BaseDialogFragment) this).mBinding).rayksgxt.cmnpsoju, false);
        SmartRefreshLayout smartRefreshLayout = ((myweqsfj) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        smartRefreshLayout.idwesgbx = new com.showroom.ui.dialog.vmkneqpo(this);
        smartRefreshLayout.rmkwqpsb(new com.showroom.ui.dialog.vmkneqpo(this));
        ViewModelLazy viewModelLazy = this.ivramyku;
        ((SRMembersViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<dnwesjlx<ryheqgbt.vrmdykex.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRMembersDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<ryheqgbt.vrmdykex.vmkneqpo> dnwesjlxVar) {
                dnwesjlx<ryheqgbt.vrmdykex.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                if (dnwesjlxVar2 != null) {
                    SRMembersDialog sRMembersDialog = SRMembersDialog.this;
                    if (!sRMembersDialog.adhwqgfj) {
                        hnqsgjbt.adhwqgfj(((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).rayksgxt.cmnpsoju, dnwesjlxVar2.vmkneqpo.isEmpty());
                    }
                    if (dnwesjlxVar2.ameqpsol) {
                        sRMembersDialog.vcdkgjlt().vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        sRMembersDialog.vcdkgjlt().ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                    ((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).cmnpsoju.ihpsofjb(true);
                    ((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).cmnpsoju.irdyhqob();
                    if (!dnwesjlxVar2.rayksgxt) {
                        ((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).cmnpsoju.rmdnweqx();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((SRMembersViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRMembersDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(bool, Boolean.TRUE);
                SRMembersDialog sRMembersDialog = SRMembersDialog.this;
                sRMembersDialog.adhwqgfj = zVmkneqpo;
                if (zVmkneqpo) {
                    ConstraintLayout constraintLayout = ((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).rayksgxt.cmnpsoju;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                    hnqsgjbt.adhwqgfj(constraintLayout, false);
                } else {
                    Collection collection = ((com.chad.library.adapter.base.vmkneqpo) sRMembersDialog.vcdkgjlt()).neqsfblt;
                    if (collection == null || collection.isEmpty()) {
                        ConstraintLayout constraintLayout2 = ((myweqsfj) ((BaseDialogFragment) sRMembersDialog).mBinding).rayksgxt.cmnpsoju;
                        cdhnwfbx.ivramyku(constraintLayout2, "mBinding.viewEmpty.root");
                        hnqsgjbt.adhwqgfj(constraintLayout2, true);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) vcdkgjlt()).irdyhqob = new com.showroom.ui.dialog.vmkneqpo(this);
        ((myweqsfj) ((BaseDialogFragment) this).mBinding).cmnpsoju.vrmdykex();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_members, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.members_refresh_layout;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.members_refresh_layout, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                i = R.id.v_line;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_line, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.viewEmpty;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewEmpty, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        ivknsgbu ivknsgbuVarVmkneqpo = ivknsgbu.vmkneqpo(viewIcdkqoxt2);
                        i = R.id.voice_room_rv_dialog_members;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_dialog_members, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.voice_room_tv_dialog_members_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_members_title, constraintLayoutInflate) != null) {
                                return new myweqsfj(constraintLayoutInflate, smartRefreshLayoutIcdkqoxt, viewIcdkqoxt, ivknsgbuVarVmkneqpo, recyclerViewIcdkqoxt);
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

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol(), (int) (((double) com.example.common.utils.ikhwpfjl.cmnpsoju()) * 0.7d));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SRMembersAdapter vcdkgjlt() {
        return (SRMembersAdapter) this.rayksgxt.getValue();
    }

    public final void vknwsglu(FragmentManager fragmentManager) {
        super.show(fragmentManager, "SRMembersDialog");
    }
}