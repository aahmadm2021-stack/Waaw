package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.fragment.BaseLazyFragment;
import com.example.common.event.UnreadMineEvent;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.model.RecentContact;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.present.ConversationPresenter;
import com.wanxing.module_main.ui.adapter.ConversationAdapter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import vradygfx.rcmdsgjl;

public final class ConversationFragment extends BaseLazyFragment<ConversationPresenter, rcmdsgjl> implements irmdqstu.ivramyku {
    public final ConversationAdapter irdyhqob = new ConversationAdapter();
    public final MsgService cmdkheqj = (MsgService) NIMClient.getService(MsgService.class);
    public final adhwqgfj rmdnweqx = new adhwqgfj(this, 1);

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void conversationStickyChangeEvent(amwsgblx.cmnpsoju event) {
        Object next;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "conversationAdapter.data");
        Iterator it = iterable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((cmhnweqp.ameqpsol) next).vmkneqpo.getContactId(), event.cmnpsoju));
        cmhnweqp.ameqpsol ameqpsolVar = (cmhnweqp.ameqpsol) next;
        boolean z = event.vmkneqpo;
        if (ameqpsolVar == null) {
            RecentContact recentContactCreateEmptyRecentContact = this.cmdkheqj.createEmptyRecentContact(event.cmnpsoju, event.ameqpsol, 0L, System.currentTimeMillis(), false);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(recentContactCreateEmptyRecentContact, "msgService.createEmptyRe…is(), false\n            )");
            ameqpsolVar = new cmhnweqp.ameqpsol(recentContactCreateEmptyRecentContact, z);
        }
        ameqpsolVar.cmnpsoju = z;
        dkqsgfxu(ameqpsolVar);
    }

    public final void dkqsgfxu(cmhnweqp.ameqpsol ameqpsolVar) {
        ConversationAdapter conversationAdapter = this.irdyhqob;
        if (((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt.isEmpty()) {
            conversationAdapter.cmnpsoju(ameqpsolVar);
            return;
        }
        List list = ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "conversationAdapter.data");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((cmhnweqp.ameqpsol) it.next()).vmkneqpo.getContactId(), ameqpsolVar.vmkneqpo.getContactId())) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            conversationAdapter.ivhgbltu(i);
        }
        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "conversationAdapter.data");
        Iterator it2 = iterable.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            if (((cmhnweqp.ameqpsol) it2.next()).cmnpsoju) {
                i2++;
            }
        }
        boolean z = ameqpsolVar.cmnpsoju;
        RecentContact recentContact = ameqpsolVar.vmkneqpo;
        if (z) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (recentContact.getTime() > ((cmhnweqp.ameqpsol) ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt.get(i3)).vmkneqpo.getTime()) {
                    conversationAdapter.vmkneqpo(i3, ameqpsolVar);
                    return;
                }
            }
            conversationAdapter.vmkneqpo(i2, ameqpsolVar);
            return;
        }
        int size = ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt.size();
        while (i2 < size) {
            if (recentContact.getTime() > ((cmhnweqp.ameqpsol) ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).neqsfblt.get(i2)).vmkneqpo.getTime()) {
                conversationAdapter.vmkneqpo(i2, ameqpsolVar);
                return;
            }
            i2++;
        }
        conversationAdapter.cmnpsoju(ameqpsolVar);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_char_fragment_message_list, (ViewGroup) null, false);
        int i = R.id.fl_msg_menu;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_msg_menu, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_char_head_interaction;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_char_head_interaction, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.iv_char_head_notification;
                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_char_head_notification, constraintLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.iv_char_head_top_official_message;
                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_char_head_top_official_message, constraintLayoutInflate);
                    if (imageViewIcdkqoxt4 != null) {
                        i = R.id.pointer_view;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pointer_view, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            i = R.id.rvMessageList;
                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvMessageList, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt != null) {
                                i = R.id.search;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.search, constraintLayoutInflate) != null) {
                                    i = R.id.srlMessageList;
                                    SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlMessageList, constraintLayoutInflate);
                                    if (smartRefreshLayoutIcdkqoxt != null) {
                                        i = R.id.status_main_chat;
                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.status_main_chat, constraintLayoutInflate);
                                        if (viewIcdkqoxt2 != null) {
                                            i = R.id.tv_char_head_interaction;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_char_head_interaction, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_char_head_notification;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_char_head_notification, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_char_head_top_official_message;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_char_head_top_official_message, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.tv_title_msg;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title_msg, constraintLayoutInflate) != null) {
                                                            return new rcmdsgjl(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, viewIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                                        }
                                                    }
                                                }
                                            }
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

    public final void onDestroy() {
        super/*com.example.common.basemvp.fragment.BaseFragment*/.onDestroy();
        ((MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class)).observeRecentContact(this.rmdnweqx, false);
    }

    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            UnreadMineEvent.ameqpsol();
        }
    }

    public final void vcdkgjlt() {
        rcmdsgjl rcmdsgjlVar = (rcmdsgjl) iadhwegf();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        RecyclerView recyclerView = rcmdsgjlVar.ikhwpfjl;
        recyclerView.setLayoutManager(linearLayoutManager);
        ConversationAdapter conversationAdapter = this.irdyhqob;
        recyclerView.setAdapter(conversationAdapter);
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        int color = Color.parseColor("#FFFFFF");
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        int iVmkneqpo = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        int iVmkneqpo2 = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 0.5f);
        int color2 = Color.parseColor("#E5E5E5");
        Context contextRequireContext3 = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 18.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        conversationAdapter.ivramyku(((rcmdsgjl) iadhwegf()).ikhwpfjl);
        conversationAdapter.rweobxtu(((rcmdsgjl) iadhwegf()).ikhwpfjl, R.layout.view_empty);
        rcmdsgjl rcmdsgjlVar2 = (rcmdsgjl) iadhwegf();
        rcmdsgjlVar2.ivramyku.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(15));
        rcmdsgjl rcmdsgjlVar3 = (rcmdsgjl) iadhwegf();
        rcmdsgjlVar3.ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(16));
        rcmdsgjl rcmdsgjlVar4 = (rcmdsgjl) iadhwegf();
        rcmdsgjlVar4.rayksgxt.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(14));
        ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).irdyhqob = new rmykpgbt(this);
        ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).rmdnweqx = new rmykpgbt(this);
        rcmdsgjl rcmdsgjlVar5 = (rcmdsgjl) iadhwegf();
        rcmdsgjlVar5.cmnpsoju.setOnClickListener(new rmdnweqx(this, 2));
        ((com.chad.library.adapter.base.vmkneqpo) conversationAdapter).cmdkheqj = new com.voiceroom.ui.dialog.cmnpsoju(12);
        ((rcmdsgjl) iadhwegf()).vrmdykex.idwesgbx = new rmykpgbt(this);
        rcmdsgjl rcmdsgjlVar6 = (rcmdsgjl) iadhwegf();
        rcmdsgjlVar6.vrmdykex.rmkwqpsb(new rmykpgbt(this));
        ((ConversationPresenter) mdkepoxu()).ameqpsol(true);
        ((MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class)).observeRecentContact(this.rmdnweqx, true);
        vryhnwqf vryhnwqfVar = new vryhnwqf(2, this);
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.ihpsofjb.adhwqgfj(this, vryhnwqfVar);
    }

    public final boolean vknwsglu() {
        return true;
    }

    @Override // irmdqstu.ivramyku
    public final void vmkneqpo(List list, boolean z, boolean z2) {
        ConversationAdapter conversationAdapter = this.irdyhqob;
        if (z) {
            conversationAdapter.vmnepjlt(list);
        } else if (list != null) {
            conversationAdapter.ameqpsol((Collection) list);
        }
        ((rcmdsgjl) iadhwegf()).vrmdykex.ihpsofjb(true);
        ((rcmdsgjl) iadhwegf()).vrmdykex.irdyhqob();
    }

    public final ivrchsgj.vmkneqpo vrahqpbl() {
        return new ConversationPresenter(this);
    }
}