package com.voiceroom.ui.fragment.chat;

import android.R;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import cmyqfblx.vryhnwqf;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.fragment.chat.enumStatus.ChatListStatus;
import com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomFloatingButtonFragment;
import com.voiceroom.ui.viewmodel.chat.VoiceRoomChatViewModel;
import com.voiceroom.ui.viewmodel.ircmdwst;
import irceqotu.adhwqgfj;
import irceqotu.ikhwpfjl;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.rchnweps;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomExpandChatMsgFragment extends BaseFragment<rchnweps> implements irmyhnqs.vmkneqpo {
    public static final vmkneqpo myweqsfj = new vmkneqpo(null);
    public int cdhnwfbx;
    public adhwqgfj ihpsofjb;
    public boolean ircmdwst;
    public boolean rachnptu;
    public irceqotu.cmnpsoju rmykpgbt;
    public irceqotu.vmkneqpo vrdkhpbx;
    public ikhwpfjl vryhnwqf;
    public final String ikhwpfjl = "ChatMsgFloatingButtonFragment";
    public final ArrayList<Integer> vrmdykex = new ArrayList<>();
    public final com.voiceroom.ui.adapter.ameqpsol irdyhqob = new com.voiceroom.ui.adapter.ameqpsol();
    public final rayksgxt cmdkheqj = new rayksgxt(this);
    public final ivramyku rmdnweqx = new ivramyku(this);
    public final com.voiceroom.ui.fragment.chat.vmkneqpo rcmdsgjl = new com.voiceroom.ui.fragment.chat.vmkneqpo(this, 2);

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
                FragmentManager parentFragmentManager = VoiceRoomExpandChatMsgFragment.this.getParentFragmentManager();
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
                FragmentManager parentFragmentManager = VoiceRoomExpandChatMsgFragment.this.getParentFragmentManager();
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment$special$$inlined$voiceRoomActivityViewModels$2$1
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_expand_chat_msg, (ViewGroup) null, false);
        int i = R.id.blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.iv_close;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.voice_room_btn_voice_room_chat_has_more;
                Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_voice_room_chat_has_more, constraintLayoutInflate);
                if (buttonIcdkqoxt != null) {
                    i = R.id.voice_room_floating_button;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_floating_button, constraintLayoutInflate) != null) {
                        i = R.id.voice_room_mi_voice_room_chat;
                        MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_mi_voice_room_chat, constraintLayoutInflate);
                        if (magicIndicatorIcdkqoxt != null) {
                            i = R.id.voice_room_rv_voice_room_chat;
                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_voice_room_chat, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt != null) {
                                return new rchnweps(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, buttonIcdkqoxt, magicIndicatorIcdkqoxt, recyclerViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // irmyhnqs.vmkneqpo
    public final void icmykgfx(irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        if (this.ircmdwst) {
            return;
        }
        this.ircmdwst = true;
        vrahqpbl().vmkneqpo.removeCallbacks(this.rcmdsgjl);
        vrahqpbl().vmkneqpo.animate().cancel();
        if (!isAdded() || getView() == null || !vrahqpbl().vmkneqpo.isAttachedToWindow()) {
            ((VoiceRoomShrinkChatMsgFragment$hideTwentyChatMsg$1) vmkneqpoVar).invoke();
            return;
        }
        int height = vrahqpbl().vmkneqpo.getHeight();
        vrahqpbl().vmkneqpo.animate().alpha(0.0f).translationY(height >= 1 ? height : 1).setDuration(400L).withEndAction(new com.netease.nimlib.net.trace.vmkneqpo(23, this, vmkneqpoVar)).start();
    }

    public final void ircdkpjt() {
        List listIvramyku = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
        irmyhnqs.ivramyku ivramykuVar = (irmyhnqs.ivramyku) rcmdsgjl.adhwqgfj(listIvramyku, irmyhnqs.ivramyku.class);
        if (ivramykuVar != null) {
            ivramykuVar.idywqpfx();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        rchnweps rchnwepsVarVrahqpbl = vrahqpbl();
        rchnwepsVarVrahqpbl.vmkneqpo.removeCallbacks(this.rcmdsgjl);
        vrahqpbl().vmkneqpo.animate().cancel();
        this.ircmdwst = false;
        vrahqpbl().vmkneqpo.setAlpha(1.0f);
        vrahqpbl().vmkneqpo.setTranslationY(0.0f);
        super.onDestroyView();
        try {
            ircmdwst ircmdwstVar = (ircmdwst) this.rmdnweqx.getValue();
            Rect rect = ircmdwstVar.ikhwpfjl;
            if (rect != null) {
                ircmdwstVar.irdyhqob(rect);
            }
            ikhwpfjl ikhwpfjlVar = this.vryhnwqf;
            if (ikhwpfjlVar == null) {
                cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
                throw null;
            }
            ikhwpfjlVar.vmkneqpo();
            this.vrmdykex.clear();
            irceqotu.cmnpsoju cmnpsojuVar = this.rmykpgbt;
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
            adhwqgfj adhwqgfjVar = this.ihpsofjb;
            if (adhwqgfjVar == null) {
                cdhnwfbx.vrdkhpbx("mChatTabDelegate");
                throw null;
            }
            adhwqgfjVar.cmnpsoju.setNavigator(null);
            irceqotu.vmkneqpo vmkneqpoVar = this.vrdkhpbx;
            if (vmkneqpoVar != null) {
                ViewTreeObserver viewTreeObserver = vmkneqpoVar.adhwqgfj;
                if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(vmkneqpoVar);
                }
                vmkneqpoVar.adhwqgfj = null;
                vmkneqpoVar.ivramyku = null;
                vmkneqpoVar.rayksgxt = null;
            }
            this.vrdkhpbx = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomChatViewModel) this.cmdkheqj.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<VoiceRoomChatViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment.setLiveDataObserve.1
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
                VoiceRoomExpandChatMsgFragment voiceRoomExpandChatMsgFragment = VoiceRoomExpandChatMsgFragment.this;
                int i2 = voiceRoomExpandChatMsgFragment.cdhnwfbx;
                rayksgxt rayksgxtVar = voiceRoomExpandChatMsgFragment.cmdkheqj;
                if (i == i2) {
                    boolean z = voiceRoomExpandChatMsgFragment.rachnptu;
                    boolean z2 = cmnpsojuVar3.rayksgxt;
                    if (!z || z2) {
                        ArrayList<vhwegflt.vmkneqpo<?>> arrayList = cmnpsojuVar3.cmnpsoju;
                        int size = arrayList.size();
                        ArrayList<vhwegflt.vmkneqpo<?>> arrayList2 = cmnpsojuVar3.ameqpsol;
                        int size2 = arrayList2.size();
                        com.voiceroom.ui.adapter.ameqpsol ameqpsolVar = voiceRoomExpandChatMsgFragment.irdyhqob;
                        int size3 = ameqpsolVar.ivramyku.size();
                        StringBuilder sb = new StringBuilder("TwentyChat渲染消息，tab=");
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
                            voiceRoomExpandChatMsgFragment.rachnptu = false;
                            int size4 = ameqpsolVar.ivramyku.size();
                            boolean z5 = z3 && i3 > 0 && size4 - i3 == arrayList.size();
                            ameqpsolVar.ikhwpfjl = false;
                            ameqpsolVar.ivramyku = arrayList;
                            if (z5) {
                                ameqpsolVar.notifyItemRangeRemoved(0, i3);
                                int size5 = ameqpsolVar.ivramyku.size();
                                StringBuilder sbIcdkqoxt = acdywgoj.rayksgxt.icdkqoxt(i3, size4, "TwentyChat裁剪刷新完成，trimHead=", "，adapterBefore=", "，adapterAfter=");
                                sbIcdkqoxt.append(size5);
                                Log.d("VoiceRoomChat", sbIcdkqoxt.toString());
                            } else {
                                ameqpsolVar.notifyDataSetChanged();
                                Log.d("VoiceRoomChat", acdywgoj.rayksgxt.irdyhqob(size4, ameqpsolVar.ivramyku.size(), "TwentyChat全量刷新完成，adapterBefore=", "，adapterAfter=", "，trimNotify=false"));
                            }
                            if (z4) {
                                irceqotu.cmnpsoju cmnpsojuVar4 = voiceRoomExpandChatMsgFragment.rmykpgbt;
                                if (cmnpsojuVar4 == null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                cmnpsojuVar4.ameqpsol(false);
                            }
                        } else if (i5 <= 0) {
                            if (z4) {
                                cmnpsojuVar2 = voiceRoomExpandChatMsgFragment.rmykpgbt;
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
                            acdywgoj.rayksgxt.akwqpsfx(ameqpsolVar.ivramyku.size(), "TwentyChat增量刷新完成，adapterAfter=", "VoiceRoomChat");
                            if (z4) {
                                cmnpsojuVar2 = voiceRoomExpandChatMsgFragment.rmykpgbt;
                                if (cmnpsojuVar2 != null) {
                                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                                    throw null;
                                }
                                int i7 = irceqotu.cmnpsoju.adhwqgfj;
                                cmnpsojuVar2.ameqpsol(true);
                            }
                        } else if (!voiceRoomExpandChatMsgFragment.rachnptu) {
                            voiceRoomExpandChatMsgFragment.rachnptu = true;
                            VoiceRoomChatViewModel voiceRoomChatViewModel = (VoiceRoomChatViewModel) rayksgxtVar.getValue();
                            int i8 = voiceRoomExpandChatMsgFragment.cdhnwfbx;
                            int i9 = VoiceRoomChatViewModel.irneqjbt;
                            voiceRoomChatViewModel.rachnptu(i8, false);
                        }
                    }
                } else if (!voiceRoomExpandChatMsgFragment.rachnptu) {
                    voiceRoomExpandChatMsgFragment.rachnptu = true;
                    VoiceRoomChatViewModel voiceRoomChatViewModel2 = (VoiceRoomChatViewModel) rayksgxtVar.getValue();
                    int i10 = voiceRoomExpandChatMsgFragment.cdhnwfbx;
                    int i11 = VoiceRoomChatViewModel.irneqjbt;
                    voiceRoomChatViewModel2.rachnptu(i10, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rchnweps rchnwepsVarVrahqpbl = vrahqpbl();
        rchnwepsVarVrahqpbl.ameqpsol.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 5));
        View viewFindViewById = vrahqpbl().vmkneqpo.findViewById(R.id.voice_room_mi_voice_room_chat);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(7));
        }
        View viewFindViewById2 = vrahqpbl().vmkneqpo.findViewById(R.id.voice_room_rv_voice_room_chat);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(7));
        }
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        com.voiceroom.ui.adapter.ameqpsol ameqpsolVar = this.irdyhqob;
        ameqpsolVar.getClass();
        ameqpsolVar.adhwqgfj = cmnpsojuVar;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws IllegalArgumentException {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        com.voiceroom.ui.fragment.chat.vmkneqpo vmkneqpoVar = this.rcmdsgjl;
        constraintLayout.removeCallbacks(vmkneqpoVar);
        vrahqpbl().vmkneqpo.animate().cancel();
        vrahqpbl().vmkneqpo.setAlpha(0.0f);
        vrahqpbl().vmkneqpo.setTranslationY(0.0f);
        vrahqpbl().vmkneqpo.post(vmkneqpoVar);
        ConstraintLayout constraintLayout2 = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout2, "mBinding.root");
        this.vryhnwqf = new ikhwpfjl(constraintLayout2, new irckwqgf.vmkneqpo<ViewGroup>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment$initView$1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ViewGroup invoke() {
                Window window;
                View decorView;
                FragmentActivity activity = this.rayksgxt.getActivity();
                if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return null;
                }
                return decorView.findViewById(R.id.content);
            }
        });
        ArrayList<Integer> arrayList = this.vrmdykex;
        arrayList.clear();
        arrayList.add(R.string.voiceroom_text_all);
        arrayList.add(R.string.voiceroom_text_chat);
        arrayList.add(R.string.voiceroom_text_gift);
        RecyclerView recyclerView = vrahqpbl().adhwqgfj;
        Button button = vrahqpbl().rayksgxt;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        irceqotu.cmnpsoju cmnpsojuVar = new irceqotu.cmnpsoju(recyclerView, button, fragmentActivityRequireActivity);
        this.rmykpgbt = cmnpsojuVar;
        cmnpsojuVar.vmkneqpo(this.irdyhqob);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
        adhwqgfj adhwqgfjVar = new adhwqgfj(fragmentActivityRequireActivity2, vrahqpbl().ivramyku, arrayList, new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                int iIntValue = ((Number) num).intValue();
                VoiceRoomExpandChatMsgFragment voiceRoomExpandChatMsgFragment = this.rayksgxt;
                voiceRoomExpandChatMsgFragment.cdhnwfbx = iIntValue;
                irceqotu.cmnpsoju cmnpsojuVar2 = voiceRoomExpandChatMsgFragment.rmykpgbt;
                if (cmnpsojuVar2 == null) {
                    cdhnwfbx.vrdkhpbx("mChatScrollController");
                    throw null;
                }
                cmnpsojuVar2.rayksgxt = ChatListStatus.ivramyku;
                cmnpsojuVar2.cmnpsoju();
                ((VoiceRoomChatViewModel) voiceRoomExpandChatMsgFragment.cmdkheqj.getValue()).rachnptu(iIntValue, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.ihpsofjb = adhwqgfjVar;
        vraepsgx.vmkneqpo vmkneqpoVar2 = new vraepsgx.vmkneqpo(adhwqgfjVar.vmkneqpo);
        vmkneqpoVar2.setAdapter(new irceqotu.ivramyku(adhwqgfjVar));
        MagicIndicator magicIndicator = adhwqgfjVar.cmnpsoju;
        magicIndicator.setNavigator(vmkneqpoVar2);
        hnqsgjbt.adhwqgfj(magicIndicator, true);
        Bundle arguments = getArguments();
        int iCmnpsoju = vryhnwqf.cmnpsoju(arguments != null ? arguments.getInt("default_tab", 0) : 0, 0, arrayList.size() - 1);
        this.cdhnwfbx = iCmnpsoju;
        adhwqgfj adhwqgfjVar2 = this.ihpsofjb;
        if (adhwqgfjVar2 == null) {
            cdhnwfbx.vrdkhpbx("mChatTabDelegate");
            throw null;
        }
        adhwqgfjVar2.cmnpsoju.vmkneqpo(iCmnpsoju);
        ConstraintLayout constraintLayout3 = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout3, "mBinding.root");
        irceqotu.vmkneqpo vmkneqpoVar3 = new irceqotu.vmkneqpo(constraintLayout3, new rmykpgbt<Rect, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomExpandChatMsgFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Rect rect) {
                Rect rect2 = rect;
                cdhnwfbx.adhwqgfj(rect2, "rect");
                VoiceRoomExpandChatMsgFragment.vmkneqpo vmkneqpoVar4 = VoiceRoomExpandChatMsgFragment.myweqsfj;
                ircmdwst ircmdwstVar = (ircmdwst) this.rayksgxt.rmdnweqx.getValue();
                Rect rect3 = new Rect(rect2);
                ircmdwstVar.ikhwpfjl = rect3;
                ircmdwstVar.irdyhqob(rect3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.vrdkhpbx = vmkneqpoVar3;
        View view = vmkneqpoVar3.rayksgxt;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                vmkneqpoVar3.adhwqgfj = viewTreeObserver;
                viewTreeObserver.addOnGlobalLayoutListener(vmkneqpoVar3);
            }
        }
        ircmdwst ircmdwstVar = (ircmdwst) this.rmdnweqx.getValue();
        Rect rect = ircmdwstVar.ikhwpfjl;
        if (rect != null) {
            ircmdwstVar.irdyhqob(rect);
        }
        vrahqpbl().vmkneqpo.post(new com.voiceroom.ui.fragment.chat.vmkneqpo(this, 1));
        FragmentManager childFragmentManager = getChildFragmentManager();
        String str = this.ikhwpfjl;
        Fragment fragmentIvhgbltu = childFragmentManager.ivhgbltu(str);
        if (fragmentIvhgbltu != null) {
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            childFragmentManager2.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar4 = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
            vmkneqpoVar4.rachnptu(fragmentIvhgbltu);
            vmkneqpoVar4.vrdkhpbx();
        }
        FragmentManager childFragmentManager3 = getChildFragmentManager();
        childFragmentManager3.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar5 = new androidx.fragment.app.vmkneqpo(childFragmentManager3);
        vmkneqpoVar5.vrmdykex(str, R.id.voice_room_floating_button, VoiceRoomFloatingButtonFragment.class);
        vmkneqpoVar5.vrdkhpbx();
        ikhwpfjl ikhwpfjlVar = this.vryhnwqf;
        if (ikhwpfjlVar != null) {
            ikhwpfjlVar.vmkneqpo();
        } else {
            cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
            throw null;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}