package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.basemvp.fragment.BaseLazyFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.custommessage.NimCustomMsgUtils;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.icdkqoxt;
import com.example.common.utils.rcmdsgjl;
import com.example.module_net.response.ChatGiftUnlockBean;
import com.example.module_net.response.UserBean;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.helper.PrivateChatMessageRestrictionHelper;
import com.wanxing.module_main.present.BasisChatp2pPresent;
import com.wanxing.module_main.response.ChatMessageBean;
import com.wanxing.module_main.ui.attachments.UserInfoAttachment;
import com.wanxing.module_main.ui.dialog.ChatGiftUnlockDialog;
import iamdkhob.ivhgbltu;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import vradygfx.rmkwqpsb;

public final class BasisChatp2pFragment extends BaseLazyFragment<BasisChatp2pPresent, rmkwqpsb> implements irmdqstu.cmnpsoju {
    public final com.wanxing.module_main.ui.adapter.rayksgxt irdyhqob = new com.wanxing.module_main.ui.adapter.rayksgxt();
    public String cmdkheqj = "";

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public /* synthetic */ class vmkneqpo {
        public static final /* synthetic */ int[] vmkneqpo;

        static {
            int[] iArr = new int[MsgTypeEnum.values().length];
            try {
                iArr[MsgTypeEnum.image.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MsgTypeEnum.nrtc_netcall.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MsgTypeEnum.audio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MsgTypeEnum.video.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MsgTypeEnum.location.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MsgTypeEnum.file.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MsgTypeEnum.custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            vmkneqpo = iArr;
        }
    }

    @Override // irmdqstu.cmnpsoju
    public final void ameqpsol(boolean z, boolean z2) {
        String string;
        Editable text;
        boolean z3 = false;
        boolean z4 = z && !z2;
        boolean z5 = z && z2;
        boolean z6 = z4 || z5;
        ((rmkwqpsb) iadhwegf()).cmnpsoju.setEnabled(!z6);
        rmkwqpsb rmkwqpsbVar = (rmkwqpsb) iadhwegf();
        if (!z6 && (text = ((rmkwqpsb) iadhwegf()).cmnpsoju.getText()) != null && text.length() > 0) {
            z3 = true;
        }
        rmkwqpsbVar.adhwqgfj.setEnabled(z3);
        rmkwqpsb rmkwqpsbVar2 = (rmkwqpsb) iadhwegf();
        if (z4) {
            string = getString(R.string.text_blocked_this_user);
        } else {
            string = z5 ? getString(R.string.text_you_have_been_blocked) : getString(R.string.text_chat_input_hint);
        }
        rmkwqpsbVar2.cmnpsoju.setHint(string);
        View view = ((rmkwqpsb) iadhwegf()).ikhwpfjl;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(view, "mBinding.youProhibitedSpeaking");
        hnqsgjbt.adhwqgfj(view, z4);
        View view2 = ((rmkwqpsb) iadhwegf()).ameqpsol;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(view2, "mBinding.heProhibitedSpeaking");
        hnqsgjbt.adhwqgfj(view2, z5);
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void clearHistoryEvent(amwsgblx.vmkneqpo event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        if (event.vmkneqpo.equals(this.cmdkheqj)) {
            com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.irdyhqob;
            ArrayList arrayList = rayksgxtVar.adhwqgfj;
            int size = arrayList.size();
            arrayList.clear();
            rayksgxtVar.notifyItemRangeRemoved(0, size);
        }
    }

    @Override // irmdqstu.cmnpsoju
    public final void cmdkheqj(ChatMessageBean chatMessageBean) {
        this.irdyhqob.ikhwpfjl(chatMessageBean);
    }

    @Override // irmdqstu.cmnpsoju
    public final void cmnpsoju(long j) {
        this.irdyhqob.adhwqgfj(j);
    }

    public final IMMessage dkqsgfxu() {
        Object next;
        cmhnweqp.rayksgxt rayksgxtVar;
        Iterator it = this.irdyhqob.adhwqgfj.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ChatMessageBean) next).rayksgxt.vmkneqpo.getAttachment() instanceof UserInfoAttachment);
        ChatMessageBean chatMessageBean = (ChatMessageBean) next;
        if (chatMessageBean == null || (rayksgxtVar = chatMessageBean.rayksgxt) == null) {
            return null;
        }
        return rayksgxtVar.vmkneqpo;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_chat_fragment_chat_p2p_basis, (ViewGroup) null, false);
        int i = R.id.edt_input_text;
        AppCompatEditText appCompatEditTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_input_text, constraintLayoutInflate);
        if (appCompatEditTextIcdkqoxt != null) {
            i = R.id.fl_bottom_layout;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_bottom_layout, constraintLayoutInflate) != null) {
                i = R.id.he_prohibited_speaking;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.he_prohibited_speaking, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.iv_send_emoji;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_send_emoji, constraintLayoutInflate) != null) {
                        i = R.id.ll_bottom_layout;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_bottom_layout, constraintLayoutInflate) != null) {
                            i = R.id.refresh_layout;
                            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.refresh_layout, constraintLayoutInflate);
                            if (smartRefreshLayoutIcdkqoxt != null) {
                                i = R.id.rv_msg;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_msg, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tv_send_text;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_text, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.you_prohibited_speaking;
                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.you_prohibited_speaking, constraintLayoutInflate);
                                        if (viewIcdkqoxt2 != null) {
                                            return new rmkwqpsb(constraintLayoutInflate, appCompatEditTextIcdkqoxt, viewIcdkqoxt, smartRefreshLayoutIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, viewIcdkqoxt2);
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

    @Override // irmdqstu.cmnpsoju
    public final void ihpsofjb(int i) {
        ((rmkwqpsb) iadhwegf()).cmnpsoju.setHint(i);
    }

    @Override // irmdqstu.cmnpsoju
    public final void ikhwpfjl(ArrayList arrayList) {
        this.irdyhqob.vmkneqpo(arrayList);
        irmysgfb(true);
    }

    public final void ircdkpjt() {
        Postcard postcardIvramyku = cmpsfbxt.vrmdykex.ivramyku("/module_main/activity/otherUserIfo");
        String str = this.cmdkheqj;
        Postcard postcardWithString = postcardIvramyku.withString("userId", str != null ? StringExtKt.ivramyku(str) : null);
        ivhgbltu ivhgbltuVar = ((BasisChatp2pPresent) mdkepoxu()).vrmdykex;
        postcardWithString.withSerializable("userBean", ivhgbltuVar != null ? ivhgbltuVar.ameqpsol() : null).navigation();
    }

    public final void irmysgfb(boolean z) {
        int size = this.irdyhqob.adhwqgfj.size();
        if (size > 0) {
            size--;
        }
        if (z) {
            ((rmkwqpsb) iadhwegf()).ivramyku.smoothScrollToPosition(size);
        } else {
            ((rmkwqpsb) iadhwegf()).ivramyku.scrollToPosition(size);
        }
    }

    @Override // irmdqstu.cmnpsoju
    public final void ivramyku(String str, ArrayList<ChatGiftUnlockBean> arrayList) {
        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar = ChatGiftUnlockDialog.vrmdykex;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
        vmkneqpoVar.getClass();
        ChatGiftUnlockDialog.vmkneqpo.vmkneqpo(str, arrayList, parentFragmentManager);
    }

    @Override // irmdqstu.cmnpsoju
    public final void mdeqsofl(boolean z) {
        ((rmkwqpsb) iadhwegf()).rayksgxt.ihpsofjb(z);
    }

    public final void onCreate(Bundle bundle) {
        super/*com.example.common.basemvp.fragment.BaseFragment*/.onCreate(bundle);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        if (this.cmdkheqj.length() == 0) {
            mdhnqpfx.ikhwpfjl.cmnpsoju(getString(R.string.text_chat_text_user_unknown));
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void onFriendRelationChange(com.example.common.utils.custommessage.systemTask.cmnpsoju event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        String str = this.cmdkheqj;
        String strIvramyku = str != null ? StringExtKt.ivramyku(str) : null;
        vaynjbxu.cmnpsoju cmnpsojuVar = event.vmkneqpo;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(String.valueOf(cmnpsojuVar.cmnpsoju()), strIvramyku)) {
            String strVmkneqpo = cmnpsojuVar.vmkneqpo();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "BE_FOLLOWED") ? true : kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "BE_UNFOLLOWED")) {
                ((BasisChatp2pPresent) mdkepoxu()).ivramyku();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        super/*com.trello.rxlifecycle3.components.support.RxFragment*/.onPause();
        ((MsgService) NIMClient.getService(MsgService.class)).setChattingAccount(MsgService.MSG_CHATTING_ACCOUNT_ALL, SessionTypeEnum.P2P);
        rcmdsgjl.vmkneqpo = false;
        rayknwst.rayksgxt.ameqpsol().adhwqgfj();
    }

    public void onResume() {
        super.onResume();
        ((MsgService) NIMClient.getService(MsgService.class)).setChattingAccount(this.cmdkheqj, SessionTypeEnum.P2P);
        rcmdsgjl.vmkneqpo = true;
        ((BasisChatp2pPresent) mdkepoxu()).ivramyku();
    }

    @Override // irmdqstu.cmnpsoju
    public final void rayksgxt() {
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                return;
            }
            return;
        }
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager2, DialogFragment.class.getName());
        }
    }

    @Override // irmdqstu.cmnpsoju
    public final void rmdnweqx(ChatMessageBean chatMessageBean) {
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.irdyhqob;
        int iIndexOf = rayksgxtVar.adhwqgfj.indexOf(chatMessageBean);
        if (iIndexOf > 0) {
            rayksgxtVar.rayksgxt(chatMessageBean);
        }
        if (iIndexOf != 0) {
            rayksgxtVar.cmnpsoju(kotlin.collections.rachnptu.ikhwpfjl(chatMessageBean));
        }
    }

    public final void vcdkgjlt() {
        FragmentActivity activity = getActivity();
        RecyclerView recyclerView = ((rmkwqpsb) iadhwegf()).ivramyku;
        recyclerView.setOnTouchListener(new icdkqoxt(activity, recyclerView));
        RecyclerView recyclerView2 = ((rmkwqpsb) iadhwegf()).ivramyku;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.irdyhqob;
        recyclerView2.setAdapter(rayksgxtVar);
        SimpleItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        itemAnimator.setSupportsChangeAnimations(false);
        BasisChatp2pPresent basisChatp2pPresent = (BasisChatp2pPresent) mdkepoxu();
        String chatAccount = this.cmdkheqj;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(chatAccount, "chatAccount");
        basisChatp2pPresent.ivramyku = chatAccount;
        Integer numVrmdykex = kotlin.text.cdhnwfbx.vrmdykex(StringExtKt.ivramyku(chatAccount));
        basisChatp2pPresent.irdyhqob = new PrivateChatMessageRestrictionHelper(numVrmdykex != null ? numVrmdykex.intValue() : 0);
        MsgServiceObserve msgServiceObserve = basisChatp2pPresent.rmykpgbt;
        msgServiceObserve.observeMsgStatus(basisChatp2pPresent.ircmdwst, true);
        msgServiceObserve.observeReceiveMessage(basisChatp2pPresent.rcmdsgjl, true);
        msgServiceObserve.observeMessageReceipt(basisChatp2pPresent.rachnptu, true);
        basisChatp2pPresent.ivramyku();
        rayknepf.vmkneqpo.vrdkhpbx(NimCustomMsgUtils.vmkneqpo.vmkneqpo(new com.voiceroom.ui.viewmodel.game.vmkneqpo(basisChatp2pPresent, 6)), ((ivrchsgj.vmkneqpo) basisChatp2pPresent).cmnpsoju);
        ((BasisChatp2pPresent) mdkepoxu()).rayksgxt(null);
        ((rmkwqpsb) iadhwegf()).rayksgxt.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.wanxing.module_main.ui.fragment.vmkneqpo
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BasisChatp2pFragment this$0 = this.rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                if (i4 < i8) {
                    com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar2 = this$0.irdyhqob;
                    if (rayksgxtVar2.adhwqgfj.isEmpty()) {
                        return;
                    }
                    ((rmkwqpsb) this$0.iadhwegf()).ivramyku.smoothScrollToPosition(rayksgxtVar2.adhwqgfj.size() - 1);
                }
            }
        });
        ((rmkwqpsb) iadhwegf()).adhwqgfj.setEnabled(false);
        ((rmkwqpsb) iadhwegf()).cmnpsoju.addTextChangedListener(new ameqpsol(this));
        ((rmkwqpsb) iadhwegf()).adhwqgfj.setOnClickListener(new rmdnweqx(this, 3));
        ((rmkwqpsb) iadhwegf()).cmnpsoju.setOnTouchListener(new View.OnTouchListener() { // from class: com.wanxing.module_main.ui.fragment.cmnpsoju
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                BasisChatp2pFragment this$0 = this.rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                if (motionEvent.getAction() != 0 || !((BasisChatp2pPresent) this$0.mdkepoxu()).cmdkheqj.ivramyku) {
                    return false;
                }
                mdhnqpfx.ikhwpfjl.cmnpsoju(((BasisChatp2pPresent) this$0.mdkepoxu()).cmdkheqj.adhwqgfj);
                return true;
            }
        });
        ((rmkwqpsb) iadhwegf()).ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(12));
        ((rmkwqpsb) iadhwegf()).ikhwpfjl.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(13));
        ((rmkwqpsb) iadhwegf()).rayksgxt.idwesgbx = new cdhnwfbx(this, 2);
        rayksgxtVar.ivramyku = new rayksgxt(this);
        ((rmkwqpsb) iadhwegf()).ivramyku.addOnScrollListener(new ivramyku(this));
        ((BasisChatp2pPresent) mdkepoxu()).vrdkhpbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends ChatMessageBean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.BasisChatp2pFragment$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ChatMessageBean> list) {
                cmhnweqp.rayksgxt rayksgxtVar2;
                List<? extends ChatMessageBean> it = list;
                BasisChatp2pPresent basisChatp2pPresent2 = (BasisChatp2pPresent) this.rayksgxt.mdkepoxu();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                ChatMessageBean chatMessageBean = (ChatMessageBean) kotlin.collections.neqsfblt.vmnepjlt(it);
                if (chatMessageBean != null && (rayksgxtVar2 = chatMessageBean.rayksgxt) != null) {
                    IMMessage iMMessage = rayksgxtVar2.vmkneqpo;
                    String str = basisChatp2pPresent2.ivramyku;
                    if (str == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mChatAccount");
                        throw null;
                    }
                    basisChatp2pPresent2.ihpsofjb.sendMessageReceipt(str, iMMessage);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        BasisChatp2pPresent basisChatp2pPresent2 = (BasisChatp2pPresent) mdkepoxu();
        IMMessage iMMessageDkqsgfxu = dkqsgfxu();
        QueryDirectionEnum queryDirectionEnum = QueryDirectionEnum.QUERY_OLD;
        basisChatp2pPresent2.ihpsofjb.queryMessageListEx(iMMessageDkqsgfxu == null ? (IMMessage) basisChatp2pPresent2.cdhnwfbx.getValue() : iMMessageDkqsgfxu, queryDirectionEnum, basisChatp2pPresent2.adhwqgfj, true).setCallback(new com.wanxing.module_main.present.cmnpsoju(basisChatp2pPresent2, iMMessageDkqsgfxu, 0));
    }

    public final ivrchsgj.vmkneqpo vrahqpbl() {
        return new BasisChatp2pPresent(this);
    }

    @Override // irmdqstu.cmnpsoju
    public final void vrdkhpbx(ArrayList arrayList) {
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.irdyhqob;
        if (!rayksgxtVar.adhwqgfj.isEmpty()) {
            rayksgxtVar.cmnpsoju(arrayList);
            return;
        }
        rayksgxtVar.cmnpsoju(arrayList);
        if (rayksgxtVar.adhwqgfj.isEmpty()) {
            return;
        }
        irmysgfb(false);
    }
}