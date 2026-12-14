package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.fragment.BaseLazyFragment;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.present.ConversationBasisPresenter;
import com.wanxing.module_main.ui.adapter.BottomSheetStyleConversationAdapter;
import java.util.Collection;
import java.util.List;
import vradygfx.ircmdwst;

public final class BasisConversationFragment extends BaseLazyFragment<ConversationBasisPresenter, ircmdwst> implements irmdqstu.rayksgxt {
    public final BottomSheetStyleConversationAdapter irdyhqob = new BottomSheetStyleConversationAdapter();
    public final MsgService cmdkheqj = (MsgService) NIMClient.getService(MsgService.class);
    public final adhwqgfj rmdnweqx = new adhwqgfj(this, 0);

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        SmartRefreshLayout smartRefreshLayoutInflate = layoutInflater.inflate(R.layout.module_char_fragment_basis_message_list, (ViewGroup) null, false);
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvMessageList, smartRefreshLayoutInflate);
        if (recyclerViewIcdkqoxt == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(smartRefreshLayoutInflate.getResources().getResourceName(R.id.rvMessageList)));
        }
        SmartRefreshLayout smartRefreshLayout = smartRefreshLayoutInflate;
        return new ircmdwst(smartRefreshLayout, recyclerViewIcdkqoxt, smartRefreshLayout);
    }

    public final void onDestroy() {
        super/*com.example.common.basemvp.fragment.BaseFragment*/.onDestroy();
        ((MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class)).observeRecentContact(this.rmdnweqx, false);
    }

    public final void vcdkgjlt() {
        ircmdwst ircmdwstVar = (ircmdwst) iadhwegf();
        ircmdwstVar.cmnpsoju.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView = ((ircmdwst) iadhwegf()).cmnpsoju;
        BottomSheetStyleConversationAdapter bottomSheetStyleConversationAdapter = this.irdyhqob;
        recyclerView.setAdapter(bottomSheetStyleConversationAdapter);
        bottomSheetStyleConversationAdapter.ivramyku(((ircmdwst) iadhwegf()).cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) bottomSheetStyleConversationAdapter).rmkwqpsb = true;
        bottomSheetStyleConversationAdapter.rweobxtu(((ircmdwst) iadhwegf()).cmnpsoju, R.layout.view_empty);
        ((com.chad.library.adapter.base.vmkneqpo) bottomSheetStyleConversationAdapter).irdyhqob = new ikhwpfjl(this);
        ((com.chad.library.adapter.base.vmkneqpo) bottomSheetStyleConversationAdapter).rmdnweqx = new ikhwpfjl(this);
        ((com.chad.library.adapter.base.vmkneqpo) bottomSheetStyleConversationAdapter).cmdkheqj = new com.voiceroom.ui.dialog.cmnpsoju(12);
        bottomSheetStyleConversationAdapter.iramdesf(new ikhwpfjl(this), ((ircmdwst) iadhwegf()).cmnpsoju);
        ((ircmdwst) iadhwegf()).ameqpsol.idwesgbx = new ikhwpfjl(this);
        ((ConversationBasisPresenter) mdkepoxu()).ameqpsol(true);
        ((MsgServiceObserve) NIMClient.getService(MsgServiceObserve.class)).observeRecentContact(this.rmdnweqx, true);
    }

    @Override // irmdqstu.rayksgxt
    public final void vmkneqpo(List list, boolean z, boolean z2) {
        BottomSheetStyleConversationAdapter bottomSheetStyleConversationAdapter = this.irdyhqob;
        if (z) {
            bottomSheetStyleConversationAdapter.vmnepjlt(list);
        } else if (list != null) {
            bottomSheetStyleConversationAdapter.ameqpsol((Collection) list);
        }
        ((ircmdwst) iadhwegf()).ameqpsol.ihpsofjb(true);
        if (z2) {
            bottomSheetStyleConversationAdapter.rachnptu();
        } else {
            bottomSheetStyleConversationAdapter.ircmdwst(true);
        }
    }

    public final ivrchsgj.vmkneqpo vrahqpbl() {
        return new ConversationBasisPresenter(this);
    }
}