package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.example.common.basemvp.fragment.BaseLazyFragment;
import com.net.retrofit.http.RetrofitManager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.present.NotificationListPresent;
import com.wanxing.module_main.ui.adapter.ChatNotificationListAdapter;
import iamdkhob.icdkqoxt;
import java.util.Collection;
import java.util.List;

public final class ChatNotificationListFragment extends BaseLazyFragment<NotificationListPresent, vradygfx.irdyhqob> implements irmdqstu.irdyhqob {
    public static final vmkneqpo ihpsofjb = new vmkneqpo(null);
    public String irdyhqob;
    public boolean rmykpgbt;
    public final ChatNotificationListAdapter cmdkheqj = new ChatNotificationListAdapter();
    public int rmdnweqx = -1;

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }

        public static ChatNotificationListFragment vmkneqpo(int i) {
            ChatNotificationListFragment chatNotificationListFragment = new ChatNotificationListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("tabType", i);
            chatNotificationListFragment.setArguments(bundle);
            return chatNotificationListFragment;
        }
    }

    @Override // irmdqstu.irdyhqob
    public final void anwgbxtu(icdkqoxt.cmnpsoju cmnpsojuVar) {
        ChatNotificationListAdapter chatNotificationListAdapter = this.cmdkheqj;
        int iIndexOf = ((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).neqsfblt.indexOf(cmnpsojuVar);
        if (iIndexOf < 0 || iIndexOf >= ((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).neqsfblt.size()) {
            return;
        }
        chatNotificationListAdapter.notifyItemChanged(iIndexOf);
    }

    @Override // irmdqstu.irdyhqob
    public final void cmhnepox(List<icdkqoxt.cmnpsoju> list, boolean z) {
        ChatNotificationListAdapter chatNotificationListAdapter = this.cmdkheqj;
        if (z) {
            chatNotificationListAdapter.rachnptu();
        } else {
            chatNotificationListAdapter.ircmdwst(true);
        }
        if (list != null) {
            chatNotificationListAdapter.ameqpsol((Collection) list);
        }
    }

    public final void dkqsgfxu() {
        if (this.rmykpgbt) {
            return;
        }
        this.rmykpgbt = true;
        NotificationListPresent notificationListPresent = (NotificationListPresent) mdkepoxu();
        rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().rmysgjbx(this.rmdnweqx), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), ((ivrchsgj.vmkneqpo) notificationListPresent).cmnpsoju);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        FrameLayout frameLayoutInflate = getLayoutInflater().inflate(R.layout.chat_fragment_notification_list, (ViewGroup) null, false);
        int i = R.id.recycler_view;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recycler_view, frameLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.refresh_layout;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.refresh_layout, frameLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                return new vradygfx.irdyhqob(frameLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // irmdqstu.irdyhqob
    public final void icmdnblx(List list) {
        ((vradygfx.irdyhqob) iadhwegf()).ameqpsol.ihpsofjb(true);
        ChatNotificationListAdapter chatNotificationListAdapter = this.cmdkheqj;
        chatNotificationListAdapter.vmnepjlt(list);
        if (((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).myweqsfj == null) {
            chatNotificationListAdapter.rweobxtu(((vradygfx.irdyhqob) iadhwegf()).cmnpsoju, R.layout.view_empty);
        }
    }

    @Override // irmdqstu.irdyhqob
    public final void iykwgfbx(String msg) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
        ((vradygfx.irdyhqob) iadhwegf()).ameqpsol.ihpsofjb(true);
        mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
        ChatNotificationListAdapter chatNotificationListAdapter = this.cmdkheqj;
        if (((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).myweqsfj == null) {
            chatNotificationListAdapter.rweobxtu(((vradygfx.irdyhqob) iadhwegf()).cmnpsoju, R.layout.view_empty);
        }
    }

    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            dkqsgfxu();
        }
    }

    @Override // irmdqstu.irdyhqob
    public final void rcdynqst(String msg) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
        this.cmdkheqj.rcmdsgjl();
        mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
    }

    public void setUserVisibleHint(boolean z) {
        super/*androidx.fragment.app.Fragment*/.setUserVisibleHint(z);
        if (z && isResumed()) {
            dkqsgfxu();
        }
    }

    public final void vcdkgjlt() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.rmdnweqx = arguments.getInt("tabType", -1);
        }
        vradygfx.irdyhqob irdyhqobVar = (vradygfx.irdyhqob) iadhwegf();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        RecyclerView recyclerView = irdyhqobVar.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        ChatNotificationListAdapter chatNotificationListAdapter = this.cmdkheqj;
        recyclerView.setAdapter(chatNotificationListAdapter);
        SimpleItemAnimator itemAnimator = recyclerView.getItemAnimator();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        itemAnimator.setSupportsChangeAnimations(false);
        if (this.rmdnweqx == 1) {
            int color = Color.parseColor("#FFFFFF");
            com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            vmkneqpoVar.getClass();
            int iVmkneqpo = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
            int iVmkneqpo2 = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 1.0f);
            int color2 = Color.parseColor("#E5E5E5");
            Context contextRequireContext3 = requireContext();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
            recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 12.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
            ViewGroup.MarginLayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.setMarginStart(com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f));
            }
            if (layoutParams != null) {
                layoutParams.setMarginEnd(com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f));
            }
        }
        chatNotificationListAdapter.ivramyku(((vradygfx.irdyhqob) iadhwegf()).cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).rmkwqpsb = true;
        ((vradygfx.irdyhqob) iadhwegf()).ameqpsol.idwesgbx = new cmdkheqj(this);
        chatNotificationListAdapter.iramdesf(new cmdkheqj(this), ((vradygfx.irdyhqob) iadhwegf()).cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).irdyhqob = new cmdkheqj(this);
        ((com.chad.library.adapter.base.vmkneqpo) chatNotificationListAdapter).rmdnweqx = new cmdkheqj(this);
        ((vradygfx.irdyhqob) iadhwegf()).ameqpsol.vrmdykex();
    }

    public final ivrchsgj.vmkneqpo vrahqpbl() {
        return new NotificationListPresent(this);
    }
}