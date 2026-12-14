package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.NavigationBarHeightView;
import com.google.android.material.tabs.TabLayout;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.net.retrofit.bean.showroom.SRQueueChatResult;
import com.showroom.services.ServiceManager;
import com.showroom.services.dispatcher.attachment.SRCancelMicAttachment;
import com.showroom.services.dispatcher.attachment.SRRequestMicConnectAttachment;
import com.showroom.services.ivhgbltu;
import com.showroom.ui.adapter.linkMic.ConnectionRequestAdapter;
import com.showroom.ui.viewmodel.linkMic.SRHostConnectionRequestViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import dykhpgtu.cmdkheqj;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class SRHostConnectionRequestDialog extends BaseDialogFragment<cmdkheqj> {
    public final ViewModelLazy adhwqgfj;
    public final String cmdkheqj;
    public final ConnectionRequestAdapter ikhwpfjl;
    public boolean irdyhqob;
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public String rayksgxt;
    public ConnectionPage vrmdykex;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ConnectionPage {
        public static final /* synthetic */ ConnectionPage[] ivramyku;
        public static final ConnectionPage rayksgxt;

        static {
            ConnectionPage connectionPage = new ConnectionPage("WAITING_LIST", 0);
            rayksgxt = connectionPage;
            ivramyku = new ConnectionPage[]{connectionPage, new ConnectionPage("SETTING", 1)};
        }

        public ConnectionPage() {
            throw null;
        }

        public static ConnectionPage valueOf(String str) {
            return (ConnectionPage) Enum.valueOf(ConnectionPage.class, str);
        }

        public static ConnectionPage[] values() {
            return (ConnectionPage[]) ivramyku.clone();
        }
    }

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

    public SRHostConnectionRequestDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRHostConnectionRequestViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog$special$$inlined$viewModels$default$2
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
        this.ikhwpfjl = new ConnectionRequestAdapter();
        this.vrmdykex = ConnectionPage.rayksgxt;
        this.cmdkheqj = "SRHostRequestDir";
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        TabLayout tabLayout = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).vrmdykex;
        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.showroom_text_waiting_list, new Object[]{"0"})), true);
        TabLayout tabLayout2 = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).vrmdykex;
        tabLayout2.addTab(tabLayout2.newTab().setText(R.string.showroom_text_setting));
        ((cmdkheqj) ((BaseDialogFragment) this).mBinding).vrmdykex.addOnTabSelectedListener(new com.showroom.ui.dialog.linkMic.vmkneqpo(this));
        vcdkgjlt();
        RecyclerView recyclerView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ConnectionRequestAdapter connectionRequestAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(connectionRequestAdapter);
        mdkepoxu("init");
        connectionRequestAdapter.iramdesf = new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                SRHostConnectionRequestDialog sRHostConnectionRequestDialog = SRHostConnectionRequestDialog.this;
                boolean z = ((SRLinkMicViewModel) sRHostConnectionRequestDialog.ivramyku.getValue()).ircmdwst.rayksgxt() instanceof SRLinkMicViewModel.vmkneqpo.ameqpsol;
                Log.d("连麦判定", String.valueOf(z));
                if (z) {
                    ikhwpfjl.cmnpsoju(sRHostConnectionRequestDialog.getString(R.string.showroom_text_connect_not_supported));
                } else {
                    sRHostConnectionRequestDialog.iadhwegf().irdyhqob(str2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        connectionRequestAdapter.idynwqps = new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                SRHostConnectionRequestDialog.this.iadhwegf().cmdkheqj(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        connectionRequestAdapter.imykhjxu = new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                SRHostConnectionRequestDialog sRHostConnectionRequestDialog = SRHostConnectionRequestDialog.this;
                SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) sRHostConnectionRequestDialog.ivramyku.getValue();
                if (str2 == null) {
                    str2 = "";
                }
                sRLinkMicViewModel.rachnptu.ihpsofjb(new SRLinkMicViewModel.cmnpsoju.ameqpsol(str2));
                sRHostConnectionRequestDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        hnqsgjbt.ameqpsol(((cmdkheqj) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostConnectionRequestDialog sRHostConnectionRequestDialog = SRHostConnectionRequestDialog.this;
                FragmentActivity fragmentActivityRequireActivity = sRHostConnectionRequestDialog.requireActivity();
                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, -1);
                vrmdykexVar.irdyhqob(sRHostConnectionRequestDialog.getString(R.string.showroom_text_clear_all_title));
                vrmdykexVar.adhwqgfj(sRHostConnectionRequestDialog.getString(R.string.showroom_text_ignore_current_connect_requests));
                vrmdykexVar.irdyhqob = new cmnpsoju(sRHostConnectionRequestDialog);
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_connecton_request, viewGroup, false);
        int i = R.id.barrierBottom;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrierBottom, constraintLayoutInflate) != null) {
            i = R.id.butClear;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butClear, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.clWaitingListPage;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clWaitingListPage, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.fcvAudienceConnection;
                    FragmentContainerView fragmentContainerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fcvAudienceConnection, constraintLayoutInflate);
                    if (fragmentContainerViewIcdkqoxt != null) {
                        i = R.id.ivViolation;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivViolation, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.navWaitingList;
                            NavigationBarHeightView navigationBarHeightViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.navWaitingList, constraintLayoutInflate);
                            if (navigationBarHeightViewIcdkqoxt != null) {
                                i = R.id.rvWaitingList;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvWaitingList, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tabConnection;
                                    TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tabConnection, constraintLayoutInflate);
                                    if (tabLayoutIcdkqoxt != null) {
                                        i = R.id.tvViolationTips;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvViolationTips, constraintLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            return new cmdkheqj(constraintLayoutInflate, textViewIcdkqoxt, constraintLayoutIcdkqoxt, fragmentContainerViewIcdkqoxt, imageViewIcdkqoxt, navigationBarHeightViewIcdkqoxt, recyclerViewIcdkqoxt, tabLayoutIcdkqoxt, textViewIcdkqoxt2);
                                        }
                                    }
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

    public final SRHostConnectionRequestViewModel iadhwegf() {
        return (SRHostConnectionRequestViewModel) this.adhwqgfj.getValue();
    }

    public final void mdkepoxu(String str) {
        String str2 = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).vmkneqpo.getLayoutDirection() == 1 ? "RTL" : "LTR";
        String str3 = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ikhwpfjl.getLayoutDirection() == 1 ? "RTL" : "LTR";
        String str4 = getResources().getConfiguration().getLayoutDirection() == 1 ? "RTL" : "LTR";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" dialog=");
        sb.append(str2);
        sb.append(" list=");
        sb.append(str3);
        Log.d(this.cmdkheqj, acdywgoj.rayksgxt.ircmdwst(sb, " context=", str4));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRHostConnectionRequestViewModel sRHostConnectionRequestViewModelIadhwegf = iadhwegf();
        sRHostConnectionRequestViewModelIadhwegf.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                SRHostConnectionRequestDialog.this.showLoading(bool2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<SRQueueChatResult, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostConnectionRequestDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRQueueChatResult sRQueueChatResult) {
                ArrayList arrayList;
                List listVmkneqpo;
                Iterable iterableVmkneqpo;
                List listVmkneqpo2;
                List listVmkneqpo3;
                List listVmkneqpo4;
                SRQueueChatResult sRQueueChatResult2 = sRQueueChatResult;
                int size = 0;
                boolean z = ((sRQueueChatResult2 == null || (listVmkneqpo4 = sRQueueChatResult2.vmkneqpo()) == null) ? 0 : listVmkneqpo4.size()) > 0;
                SRHostConnectionRequestDialog sRHostConnectionRequestDialog = SRHostConnectionRequestDialog.this;
                sRHostConnectionRequestDialog.irdyhqob = z;
                ((SRLinkMicViewModel) sRHostConnectionRequestDialog.ivramyku.getValue()).ircmdwst(Integer.valueOf((sRQueueChatResult2 == null || (listVmkneqpo3 = sRQueueChatResult2.vmkneqpo()) == null) ? 0 : listVmkneqpo3.size()));
                TabLayout.Tab tabAt = ((cmdkheqj) ((BaseDialogFragment) sRHostConnectionRequestDialog).mBinding).vrmdykex.getTabAt(0);
                if (tabAt != null) {
                    if (sRQueueChatResult2 != null && (listVmkneqpo2 = sRQueueChatResult2.vmkneqpo()) != null) {
                        size = listVmkneqpo2.size();
                    }
                    tabAt.setText(sRHostConnectionRequestDialog.getString(R.string.showroom_text_waiting_list, new Object[]{String.valueOf(size)}));
                }
                sRHostConnectionRequestDialog.vcdkgjlt();
                if (sRQueueChatResult2 == null || (iterableVmkneqpo = sRQueueChatResult2.vmkneqpo()) == null) {
                    arrayList = EmptyList.rayksgxt;
                } else {
                    Iterable iterable = iterableVmkneqpo;
                    arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SRCommonVideoChat) it.next()).cmdkheqj());
                    }
                }
                Log.d(sRHostConnectionRequestDialog.cmdkheqj, cmpsfbxt.vrmdykex.irdyhqob(arrayList, "data ranks="));
                if (sRQueueChatResult2 == null || (listVmkneqpo = sRQueueChatResult2.vmkneqpo()) == null) {
                    listVmkneqpo = EmptyList.rayksgxt;
                }
                sRHostConnectionRequestDialog.ikhwpfjl.vmnepjlt(listVmkneqpo);
                ((cmdkheqj) ((BaseDialogFragment) sRHostConnectionRequestDialog).mBinding).ikhwpfjl.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(sRHostConnectionRequestDialog, 13));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRHostConnectionRequestViewModel sRHostConnectionRequestViewModelIadhwegf2 = iadhwegf();
        String str = this.rayksgxt;
        if (str == null) {
            str = sRHostConnectionRequestViewModelIadhwegf2.ivramyku;
        }
        sRHostConnectionRequestViewModelIadhwegf2.ivramyku = str;
        final SRHostConnectionRequestViewModel sRHostConnectionRequestViewModelIadhwegf3 = iadhwegf();
        final int i = 0;
        io.reactivex.disposables.cmnpsoju cmnpsojuVarCmnpsoju = ((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).adhwqgfj.cmnpsoju(new amdyhsgb.ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.vmkneqpo
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i) {
                    case 0:
                        SRHostConnectionRequestViewModel this$0 = sRHostConnectionRequestViewModelIadhwegf3;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCommonVideoChat data = ((SRRequestMicConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numRayksgxt = data.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt != null ? numRayksgxt.toString() : null, this$0.ivramyku)) {
                                this$0.ikhwpfjl();
                                break;
                            }
                        }
                        break;
                    default:
                        SRHostConnectionRequestViewModel this$1 = sRHostConnectionRequestViewModelIadhwegf3;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        SRCommonVideoChat data2 = ((SRCancelMicAttachment) obj).getData();
                        if (data2 != null) {
                            Integer numRayksgxt2 = data2.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, this$1.ivramyku)) {
                                this$1.ikhwpfjl();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = sRHostConnectionRequestViewModelIadhwegf3.rayksgxt;
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarCmnpsoju, vmkneqpoVar);
        final int i2 = 1;
        rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).irdyhqob.cmnpsoju(new amdyhsgb.ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.vmkneqpo
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i2) {
                    case 0:
                        SRHostConnectionRequestViewModel this$0 = sRHostConnectionRequestViewModelIadhwegf3;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCommonVideoChat data = ((SRRequestMicConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numRayksgxt = data.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt != null ? numRayksgxt.toString() : null, this$0.ivramyku)) {
                                this$0.ikhwpfjl();
                                break;
                            }
                        }
                        break;
                    default:
                        SRHostConnectionRequestViewModel this$1 = sRHostConnectionRequestViewModelIadhwegf3;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        SRCommonVideoChat data2 = ((SRCancelMicAttachment) obj).getData();
                        if (data2 != null) {
                            Integer numRayksgxt2 = data2.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, this$1.ivramyku)) {
                                this$1.ikhwpfjl();
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        iadhwegf().ikhwpfjl();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vcdkgjlt() {
        boolean z = false;
        boolean z2 = this.vrmdykex == ConnectionPage.rayksgxt;
        ConstraintLayout constraintLayout = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ameqpsol;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.clWaitingListPage");
        hnqsgjbt.adhwqgfj(constraintLayout, z2);
        RecyclerView recyclerView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        cdhnwfbx.ivramyku(recyclerView, "mBinding.rvWaitingList");
        hnqsgjbt.adhwqgfj(recyclerView, z2);
        ImageView imageView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ivramyku;
        cdhnwfbx.ivramyku(imageView, "mBinding.ivViolation");
        hnqsgjbt.adhwqgfj(imageView, z2 && !this.irdyhqob);
        TextView textView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).irdyhqob;
        cdhnwfbx.ivramyku(textView, "mBinding.tvViolationTips");
        hnqsgjbt.adhwqgfj(textView, z2 && !this.irdyhqob);
        TextView textView2 = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        cdhnwfbx.ivramyku(textView2, "mBinding.butClear");
        if (z2 && this.irdyhqob) {
            z = true;
        }
        hnqsgjbt.adhwqgfj(textView2, z);
        FragmentContainerView fragmentContainerView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).rayksgxt;
        cdhnwfbx.ivramyku(fragmentContainerView, "mBinding.fcvAudienceConnection");
        hnqsgjbt.adhwqgfj(fragmentContainerView, !z2);
        NavigationBarHeightView navigationBarHeightView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).adhwqgfj;
        cdhnwfbx.ivramyku(navigationBarHeightView, "mBinding.navWaitingList");
        hnqsgjbt.adhwqgfj(navigationBarHeightView, z2);
    }
}