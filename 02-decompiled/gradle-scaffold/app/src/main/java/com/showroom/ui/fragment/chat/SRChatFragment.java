package com.showroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmyqfblx.vryhnwqf;
import com.example.common.utils.hnqsgjbt;
import com.showroom.ui.viewmodel.SRChatViewModel;
import com.showroom.ui.viewmodel.anim.irdyhqob;
import com.showroom.widgets.ShowRoomRecyclerView;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.cmhnepox;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class SRChatFragment extends BaseFragment<cmhnepox> {
    public static final vmkneqpo cdhnwfbx = new vmkneqpo(null);
    public com.showroom.ui.fragment.chat.ameqpsol ihpsofjb;
    public SRChatScrollController rmdnweqx;
    public ikhwpfjl rmykpgbt;
    public int vrdkhpbx;
    public boolean vryhnwqf;
    public final ArrayList<Integer> ikhwpfjl = new ArrayList<>();
    public final ivywesgo.ivramyku vrmdykex = new ivywesgo.ivramyku();
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRChatViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy cmdkheqj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(irdyhqob.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$special$$inlined$activityViewModels$default$4
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public ameqpsol(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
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

    public static final class cmnpsoju {
        public cmnpsoju() {
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_chat, (ViewGroup) null, false);
        int i = R.id.showRoomBtnShowRoomChatHasMore;
        Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomBtnShowRoomChatHasMore, constraintLayoutInflate);
        if (buttonIcdkqoxt != null) {
            i = R.id.showRoomIvChatExpandFold;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomIvChatExpandFold, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.showRoomMiShowRoomChat;
                MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomMiShowRoomChat, constraintLayoutInflate);
                if (magicIndicatorIcdkqoxt != null) {
                    i = R.id.showRoomRvShowRoomChat;
                    ShowRoomRecyclerView showRoomRecyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomRvShowRoomChat, constraintLayoutInflate);
                    if (showRoomRecyclerViewIcdkqoxt != null) {
                        i = R.id.showRoomVChatExpandBg;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomVChatExpandBg, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            return new cmhnepox(constraintLayoutInflate, buttonIcdkqoxt, imageViewIcdkqoxt, magicIndicatorIcdkqoxt, showRoomRecyclerViewIcdkqoxt, viewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        com.showroom.ui.fragment.chat.ameqpsol ameqpsolVar = this.ihpsofjb;
        if (ameqpsolVar != null) {
            ViewTreeObserver viewTreeObserver = ameqpsolVar.adhwqgfj;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(ameqpsolVar);
            }
            ameqpsolVar.adhwqgfj = null;
            ameqpsolVar.ivramyku = null;
            ameqpsolVar.rayksgxt = null;
        }
        this.ihpsofjb = null;
        SRChatScrollController sRChatScrollController = this.rmdnweqx;
        if (sRChatScrollController == null) {
            cdhnwfbx.vrdkhpbx("mChatScrollController");
            throw null;
        }
        RecyclerView recyclerView = sRChatScrollController.vmkneqpo;
        recyclerView.removeOnScrollListener(sRChatScrollController.ivramyku);
        recyclerView.setAdapter((RecyclerView.Adapter) null);
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) null);
        sRChatScrollController.cmnpsoju.setOnClickListener((View.OnClickListener) null);
        sRChatScrollController.vmkneqpo();
        ikhwpfjl ikhwpfjlVar = this.rmykpgbt;
        if (ikhwpfjlVar == null) {
            cdhnwfbx.vrdkhpbx("mChatTabDelegate");
            throw null;
        }
        ikhwpfjlVar.cmnpsoju.setNavigator(null);
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRChatViewModel) this.irdyhqob.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<SRChatViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRChatViewModel.vmkneqpo vmkneqpoVar) {
                SRChatScrollController sRChatScrollController;
                SRChatViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                int i = vmkneqpoVar2.vmkneqpo;
                SRChatFragment sRChatFragment = SRChatFragment.this;
                int i2 = sRChatFragment.vrdkhpbx;
                ViewModelLazy viewModelLazy = sRChatFragment.irdyhqob;
                if (i == i2) {
                    boolean z = sRChatFragment.vryhnwqf;
                    boolean z2 = vmkneqpoVar2.rayksgxt;
                    if (!z || z2) {
                        ivywesgo.ivramyku ivramykuVar = sRChatFragment.vrmdykex;
                        boolean z3 = vmkneqpoVar2.ikhwpfjl;
                        if (z2) {
                            sRChatFragment.vryhnwqf = false;
                            int size = ivramykuVar.ivramyku.size();
                            boolean z4 = vmkneqpoVar2.vrmdykex;
                            Collection chatMessageList = vmkneqpoVar2.cmnpsoju;
                            int i3 = vmkneqpoVar2.irdyhqob;
                            boolean z5 = z4 && i3 > 0 && size - i3 == chatMessageList.size();
                            cdhnwfbx.adhwqgfj(chatMessageList, "chatMessageList");
                            ivramykuVar.ikhwpfjl = false;
                            ivramykuVar.ivramyku = kotlin.collections.neqsfblt.ivmyhnfx(chatMessageList);
                            if (z5) {
                                ivramykuVar.ikhwpfjl = true;
                                ivramykuVar.notifyItemRangeRemoved(0, i3);
                                sRChatFragment.vrahqpbl().ivramyku.getRecycledViewPool().clear();
                            } else {
                                ivramykuVar.notifyDataSetChanged();
                            }
                            if (z3) {
                                SRChatScrollController sRChatScrollController2 = sRChatFragment.rmdnweqx;
                                if (sRChatScrollController2 == null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                sRChatScrollController2.cmnpsoju(false);
                            }
                        } else {
                            int i4 = vmkneqpoVar2.adhwqgfj;
                            if (i4 > 0) {
                                int size2 = ivramykuVar.ivramyku.size();
                                int i5 = vmkneqpoVar2.ivramyku;
                                if (i5 == size2) {
                                    Collection collection = vmkneqpoVar2.ameqpsol;
                                    if (i4 == collection.size()) {
                                        ivramykuVar.ikhwpfjl = false;
                                        ivramykuVar.ivramyku.addAll(collection);
                                        ivramykuVar.notifyItemRangeInserted(i5, i4);
                                        if (z3) {
                                            sRChatScrollController = sRChatFragment.rmdnweqx;
                                            if (sRChatScrollController != null) {
                                                cdhnwfbx.vrdkhpbx("mChatScrollController");
                                                throw null;
                                            }
                                            int i6 = SRChatScrollController.adhwqgfj;
                                            sRChatScrollController.cmnpsoju(true);
                                        }
                                    }
                                }
                                if (!sRChatFragment.vryhnwqf) {
                                    sRChatFragment.vryhnwqf = true;
                                    ((SRChatViewModel) viewModelLazy.getValue()).vryhnwqf(sRChatFragment.vrdkhpbx, false);
                                }
                            } else if (z3) {
                                sRChatScrollController = sRChatFragment.rmdnweqx;
                                if (sRChatScrollController != null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                int i7 = SRChatScrollController.adhwqgfj;
                                sRChatScrollController.cmnpsoju(true);
                            }
                        }
                    }
                } else if (!sRChatFragment.vryhnwqf) {
                    sRChatFragment.vryhnwqf = true;
                    ((SRChatViewModel) viewModelLazy.getValue()).vryhnwqf(sRChatFragment.vrdkhpbx, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        ivywesgo.ivramyku ivramykuVar = this.vrmdykex;
        ivramykuVar.getClass();
        ivramykuVar.adhwqgfj = cmnpsojuVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00cb  */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        boolean z;
        ArrayList<Integer> arrayList = this.ikhwpfjl;
        arrayList.clear();
        arrayList.add(R.string.text_all);
        arrayList.add(R.string.text_chat);
        arrayList.add(R.string.text_gift);
        ShowRoomRecyclerView showRoomRecyclerView = vrahqpbl().ivramyku;
        Button button = vrahqpbl().cmnpsoju;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        SRChatScrollController sRChatScrollController = new SRChatScrollController(showRoomRecyclerView, button, contextRequireContext);
        this.rmdnweqx = sRChatScrollController;
        ivywesgo.ivramyku adapter = this.vrmdykex;
        cdhnwfbx.adhwqgfj(adapter, "adapter");
        LinearLayoutManager linearLayoutManager = sRChatScrollController.ameqpsol;
        RecyclerView recyclerView = sRChatScrollController.vmkneqpo;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(adapter);
        recyclerView.addOnScrollListener(sRChatScrollController.ivramyku);
        sRChatScrollController.cmnpsoju.setOnClickListener(new ivramyku(sRChatScrollController, 0));
        Context contextRequireContext2 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        ikhwpfjl ikhwpfjlVar = new ikhwpfjl(contextRequireContext2, vrahqpbl().rayksgxt, arrayList, true, new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                int iIntValue = ((Number) num).intValue();
                SRChatFragment sRChatFragment = this.rayksgxt;
                sRChatFragment.vrdkhpbx = iIntValue;
                SRChatScrollController sRChatScrollController2 = sRChatFragment.rmdnweqx;
                if (sRChatScrollController2 == null) {
                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                    throw null;
                }
                sRChatScrollController2.rayksgxt = SRChatScrollController.ChatListStatus.ivramyku;
                sRChatScrollController2.vmkneqpo();
                ((SRChatViewModel) sRChatFragment.irdyhqob.getValue()).vryhnwqf(iIntValue, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.rmykpgbt = ikhwpfjlVar;
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(ikhwpfjlVar.vmkneqpo);
        vmkneqpoVar.setAdapter(new adhwqgfj(ikhwpfjlVar));
        MagicIndicator magicIndicator = ikhwpfjlVar.cmnpsoju;
        magicIndicator.setNavigator(vmkneqpoVar);
        hnqsgjbt.adhwqgfj(magicIndicator, ikhwpfjlVar.rayksgxt);
        Bundle arguments = getArguments();
        int iCmnpsoju = arguments != null ? vryhnwqf.cmnpsoju(arguments.getInt("default_tab", 0), 0, rachnptu.ivramyku(arrayList)) : 0;
        this.vrdkhpbx = iCmnpsoju;
        ikhwpfjl ikhwpfjlVar2 = this.rmykpgbt;
        if (ikhwpfjlVar2 == null) {
            cdhnwfbx.vrdkhpbx("mChatTabDelegate");
            throw null;
        }
        ikhwpfjlVar2.cmnpsoju.vmkneqpo(iCmnpsoju);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("can_collapse");
        }
        vrahqpbl().ameqpsol.setVisibility(z ? 0 : 8);
        vrahqpbl().adhwqgfj.setVisibility(z ? 0 : 8);
        vrahqpbl().ameqpsol.setOnClickListener(new ivramyku(this, 1));
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        com.showroom.ui.fragment.chat.ameqpsol ameqpsolVar = new com.showroom.ui.fragment.chat.ameqpsol(constraintLayout, new rmykpgbt<Rect, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Rect rect) {
                Rect rect2 = rect;
                cdhnwfbx.adhwqgfj(rect2, "rect");
                com.example.common.basemvvm.cmnpsoju<Rect> cmnpsojuVar = ((irdyhqob) this.rayksgxt.cmdkheqj.getValue()).adhwqgfj;
                if (!cdhnwfbx.vmkneqpo(cmnpsojuVar.rayksgxt(), rect2)) {
                    cmnpsojuVar.ihpsofjb(rect2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.ihpsofjb = ameqpsolVar;
        View view = ameqpsolVar.rayksgxt;
        if (view == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            ameqpsolVar.adhwqgfj = viewTreeObserver;
            viewTreeObserver.addOnGlobalLayoutListener(ameqpsolVar);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}