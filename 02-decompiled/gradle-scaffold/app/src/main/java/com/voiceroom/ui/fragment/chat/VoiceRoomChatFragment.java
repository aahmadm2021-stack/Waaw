package com.voiceroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.VoiceRoomChatMsgDialog;
import com.voiceroom.ui.fragment.chat.enumStatus.ChatListStatus;
import com.voiceroom.ui.viewmodel.chat.VoiceRoomChatViewModel;
import com.voiceroom.ui.viewmodel.ircmdwst;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.rdyhnpjl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public class VoiceRoomChatFragment extends BaseFragment<rdyhnpjl> {
    public irceqotu.cmnpsoju ihpsofjb;
    public int ikhwpfjl;
    public irceqotu.rayksgxt vrdkhpbx;
    public boolean vrmdykex;
    public irceqotu.vmkneqpo vryhnwqf;
    public final ArrayList<Integer> irdyhqob = new ArrayList<>();
    public final com.voiceroom.ui.adapter.ameqpsol cmdkheqj = new com.voiceroom.ui.adapter.ameqpsol();
    public final rayksgxt rmdnweqx = new rayksgxt(this);
    public final ivramyku rmykpgbt = new ivramyku(this);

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

    public static final class cmnpsoju implements iyepoflx.vmkneqpo {
        public cmnpsoju() {
        }

        @Override // iyepoflx.vmkneqpo
        public final void cmnpsoju(VoiceRoomInfoBean.User user) {
            cdhnwfbx.adhwqgfj(user, "user");
            String id = user.getId();
            if (id != null) {
                FragmentManager parentFragmentManager = VoiceRoomChatFragment.this.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("VoiceRoomCardDialog");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "VoiceRoomCardDialog");
                }
            }
        }

        @Override // iyepoflx.vmkneqpo
        public final void vmkneqpo(VoiceRoomInfoBean.User user) {
            cdhnwfbx.adhwqgfj(user, "user");
            String id = user.getId();
            if (id != null) {
                FragmentManager parentFragmentManager = VoiceRoomChatFragment.this.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("VoiceRoomCardDialog");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "VoiceRoomCardDialog");
                }
            }
        }
    }

    public static final class ivramyku implements kotlin.rayksgxt<ircmdwst> {
        public final /* synthetic */ Fragment ivramyku;
        public ircmdwst rayksgxt;

        public ivramyku(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.ircmdwst, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final ircmdwst getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            ircmdwst ircmdwstVar = this.rayksgxt;
            if (ircmdwstVar != null) {
                return ircmdwstVar;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(ircmdwst.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment$special$$inlined$voiceRoomActivityViewModels$2$1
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

    public static final class rayksgxt implements kotlin.rayksgxt<VoiceRoomChatViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomChatViewModel rayksgxt;

        public rayksgxt(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.chat.VoiceRoomChatViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomChatViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomChatViewModel voiceRoomChatViewModel = this.rayksgxt;
            if (voiceRoomChatViewModel != null) {
                return voiceRoomChatViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomChatViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_chat, (ViewGroup) null, false);
        int i = R.id.voice_room_btn_voice_room_chat_has_more;
        Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_voice_room_chat_has_more, constraintLayoutInflate);
        if (buttonIcdkqoxt != null) {
            i = R.id.voice_room_mi_voice_room_chat;
            MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_mi_voice_room_chat, constraintLayoutInflate);
            if (magicIndicatorIcdkqoxt != null) {
                i = R.id.voice_room_rv_voice_room_chat;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_voice_room_chat, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    return new rdyhnpjl(constraintLayoutInflate, buttonIcdkqoxt, magicIndicatorIcdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        irceqotu.vmkneqpo vmkneqpoVar = this.vryhnwqf;
        if (vmkneqpoVar != null) {
            ViewTreeObserver viewTreeObserver = vmkneqpoVar.adhwqgfj;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(vmkneqpoVar);
            }
            vmkneqpoVar.adhwqgfj = null;
            vmkneqpoVar.ivramyku = null;
            vmkneqpoVar.rayksgxt = null;
        }
        this.vryhnwqf = null;
        irceqotu.cmnpsoju cmnpsojuVar = this.ihpsofjb;
        if (cmnpsojuVar == null) {
            cdhnwfbx.vrdkhpbx("mChatScrollController");
            throw null;
        }
        RecyclerView recyclerView = cmnpsojuVar.vmkneqpo;
        recyclerView.clearOnScrollListeners();
        recyclerView.setAdapter((RecyclerView.Adapter) null);
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) null);
        cmnpsojuVar.cmnpsoju.setOnClickListener((View.OnClickListener) null);
        cmnpsojuVar.cmnpsoju();
        irceqotu.rayksgxt rayksgxtVar = this.vrdkhpbx;
        if (rayksgxtVar != null) {
            rayksgxtVar.cmnpsoju.setNavigator(null);
        } else {
            cdhnwfbx.vrdkhpbx("mChatTabDelegate");
            throw null;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomChatViewModel) this.rmdnweqx.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<VoiceRoomChatViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:44:0x014a  */
            /* JADX WARN: Code duplicated, block: B:46:0x014e  */
            /* JADX WARN: Code duplicated, block: B:47:0x0155  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomChatViewModel.cmnpsoju cmnpsojuVar) {
                irceqotu.cmnpsoju cmnpsojuVar2;
                VoiceRoomChatViewModel.cmnpsoju cmnpsojuVar3 = cmnpsojuVar;
                int i = cmnpsojuVar3.vmkneqpo;
                VoiceRoomChatFragment voiceRoomChatFragment = VoiceRoomChatFragment.this;
                int i2 = voiceRoomChatFragment.ikhwpfjl;
                rayksgxt rayksgxtVar = voiceRoomChatFragment.rmdnweqx;
                if (i == i2) {
                    boolean z = voiceRoomChatFragment.vrmdykex;
                    boolean z2 = cmnpsojuVar3.rayksgxt;
                    if (!z || z2) {
                        ArrayList<vhwegflt.vmkneqpo<?>> arrayList = cmnpsojuVar3.cmnpsoju;
                        int size = arrayList.size();
                        ArrayList<vhwegflt.vmkneqpo<?>> arrayList2 = cmnpsojuVar3.ameqpsol;
                        int size2 = arrayList2.size();
                        com.voiceroom.ui.adapter.ameqpsol ameqpsolVar = voiceRoomChatFragment.cmdkheqj;
                        int size3 = ameqpsolVar.ivramyku.size();
                        StringBuilder sb = new StringBuilder("VoiceChat渲染消息，tab=");
                        sb.append(i);
                        sb.append("，full=");
                        sb.append(z2);
                        sb.append("，trim=");
                        boolean z3 = cmnpsojuVar3.vrmdykex;
                        sb.append(z3);
                        sb.append("，trimHead=");
                        int i3 = cmnpsojuVar3.irdyhqob;
                        com.voiceroom.ui.dialog.cmnpsoju.vryhnwqf(sb, i3, "，messageSize=", size, "，appendSize=");
                        sb.append(size2);
                        sb.append("，insertStart=");
                        int i4 = cmnpsojuVar3.ivramyku;
                        sb.append(i4);
                        sb.append("，insertCount=");
                        int i5 = cmnpsojuVar3.adhwqgfj;
                        sb.append(i5);
                        sb.append("，shouldScroll=");
                        boolean z4 = cmnpsojuVar3.ikhwpfjl;
                        sb.append(z4);
                        sb.append("，adapterBefore=");
                        sb.append(size3);
                        Log.d("VoiceRoomChat", sb.toString());
                        if (z2) {
                            voiceRoomChatFragment.vrmdykex = false;
                            int size4 = ameqpsolVar.ivramyku.size();
                            boolean z5 = z3 && i3 > 0 && size4 - i3 == arrayList.size();
                            ameqpsolVar.ikhwpfjl = false;
                            ameqpsolVar.ivramyku = arrayList;
                            if (z5) {
                                ameqpsolVar.notifyItemRangeRemoved(0, i3);
                                int size5 = ameqpsolVar.ivramyku.size();
                                StringBuilder sbIcdkqoxt = acdywgoj.rayksgxt.icdkqoxt(i3, size4, "VoiceChat裁剪刷新完成，trimHead=", "，adapterBefore=", "，adapterAfter=");
                                sbIcdkqoxt.append(size5);
                                Log.d("VoiceRoomChat", sbIcdkqoxt.toString());
                            } else {
                                ameqpsolVar.notifyDataSetChanged();
                                Log.d("VoiceRoomChat", acdywgoj.rayksgxt.irdyhqob(size4, ameqpsolVar.ivramyku.size(), "VoiceChat全量刷新完成，adapterBefore=", "，adapterAfter=", "，trimNotify=false"));
                            }
                            if (z4) {
                                irceqotu.cmnpsoju cmnpsojuVar4 = voiceRoomChatFragment.ihpsofjb;
                                if (cmnpsojuVar4 == null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                cmnpsojuVar4.ameqpsol(false);
                            }
                        } else if (i5 <= 0) {
                            if (z4) {
                                cmnpsojuVar2 = voiceRoomChatFragment.ihpsofjb;
                                if (cmnpsojuVar2 != null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                int i6 = irceqotu.cmnpsoju.adhwqgfj;
                                cmnpsojuVar2.ameqpsol(true);
                            }
                        } else if (i4 == ameqpsolVar.ivramyku.size() && i5 == arrayList2.size()) {
                            ameqpsolVar.ikhwpfjl = false;
                            ameqpsolVar.ivramyku.addAll(arrayList2);
                            ameqpsolVar.notifyItemRangeInserted(i4, i5);
                            acdywgoj.rayksgxt.akwqpsfx(ameqpsolVar.ivramyku.size(), "VoiceChat增量刷新完成，adapterAfter=", "VoiceRoomChat");
                            if (z4) {
                                cmnpsojuVar2 = voiceRoomChatFragment.ihpsofjb;
                                if (cmnpsojuVar2 != null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                int i7 = irceqotu.cmnpsoju.adhwqgfj;
                                cmnpsojuVar2.ameqpsol(true);
                            }
                        } else if (!voiceRoomChatFragment.vrmdykex) {
                            voiceRoomChatFragment.vrmdykex = true;
                            VoiceRoomChatViewModel voiceRoomChatViewModel = (VoiceRoomChatViewModel) rayksgxtVar.getValue();
                            int i8 = voiceRoomChatFragment.ikhwpfjl;
                            int i9 = VoiceRoomChatViewModel.irneqjbt;
                            voiceRoomChatViewModel.rachnptu(i8, false);
                        }
                    }
                } else if (!voiceRoomChatFragment.vrmdykex) {
                    voiceRoomChatFragment.vrmdykex = true;
                    VoiceRoomChatViewModel voiceRoomChatViewModel2 = (VoiceRoomChatViewModel) rayksgxtVar.getValue();
                    int i10 = voiceRoomChatFragment.ikhwpfjl;
                    int i11 = VoiceRoomChatViewModel.irneqjbt;
                    voiceRoomChatViewModel2.rachnptu(i10, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        com.voiceroom.ui.adapter.ameqpsol ameqpsolVar = this.cmdkheqj;
        ameqpsolVar.getClass();
        ameqpsolVar.adhwqgfj = cmnpsojuVar;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ArrayList<Integer> arrayList = this.irdyhqob;
        arrayList.clear();
        arrayList.add(R.string.voiceroom_text_all);
        arrayList.add(R.string.voiceroom_text_chat);
        arrayList.add(R.string.voiceroom_text_gift);
        RecyclerView recyclerView = vrahqpbl().rayksgxt;
        Button button = vrahqpbl().cmnpsoju;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        irceqotu.cmnpsoju cmnpsojuVar = new irceqotu.cmnpsoju(recyclerView, button, fragmentActivityRequireActivity);
        this.ihpsofjb = cmnpsojuVar;
        cmnpsojuVar.vmkneqpo(this.cmdkheqj);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
        boolean z = this instanceof VoiceRoomChatMsgDialog.ChatContentFragment;
        irceqotu.rayksgxt rayksgxtVar = new irceqotu.rayksgxt(fragmentActivityRequireActivity2, vrahqpbl().ameqpsol, arrayList, !z, new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                int iIntValue = ((Number) num).intValue();
                VoiceRoomChatFragment voiceRoomChatFragment = this.rayksgxt;
                voiceRoomChatFragment.ikhwpfjl = iIntValue;
                irceqotu.cmnpsoju cmnpsojuVar2 = voiceRoomChatFragment.ihpsofjb;
                if (cmnpsojuVar2 == null) {
                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                    throw null;
                }
                cmnpsojuVar2.rayksgxt = ChatListStatus.ivramyku;
                cmnpsojuVar2.cmnpsoju();
                ((VoiceRoomChatViewModel) voiceRoomChatFragment.rmdnweqx.getValue()).rachnptu(iIntValue, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.vrdkhpbx = rayksgxtVar;
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(rayksgxtVar.vmkneqpo);
        vmkneqpoVar.setAdapter(new irceqotu.ameqpsol(rayksgxtVar));
        MagicIndicator magicIndicator = rayksgxtVar.cmnpsoju;
        magicIndicator.setNavigator(vmkneqpoVar);
        hnqsgjbt.adhwqgfj(magicIndicator, rayksgxtVar.rayksgxt);
        irceqotu.rayksgxt rayksgxtVar2 = this.vrdkhpbx;
        if (rayksgxtVar2 == null) {
            cdhnwfbx.vrdkhpbx("mChatTabDelegate");
            throw null;
        }
        rayksgxtVar2.cmnpsoju.vmkneqpo(0);
        if (z) {
            return;
        }
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        irceqotu.vmkneqpo vmkneqpoVar2 = new irceqotu.vmkneqpo(constraintLayout, new rmykpgbt<Rect, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Rect rect) {
                Rect mRect = rect;
                cdhnwfbx.adhwqgfj(mRect, "mRect");
                ((ircmdwst) this.rayksgxt.rmykpgbt.getValue()).irdyhqob(mRect);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.vryhnwqf = vmkneqpoVar2;
        View view = vmkneqpoVar2.rayksgxt;
        if (view == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            vmkneqpoVar2.adhwqgfj = viewTreeObserver;
            viewTreeObserver.addOnGlobalLayoutListener(vmkneqpoVar2);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}