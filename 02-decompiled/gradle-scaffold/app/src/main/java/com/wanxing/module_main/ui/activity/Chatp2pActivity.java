package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.custommessage.NimCustomMsgUtils;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.playresource.ChatAnimTypeEnum;
import com.example.common.widget.playresource.PlayMp4SvgaResourceView;
import com.example.module_net.response.ChatGiftUnlockBean;
import com.example.module_net.response.UserBean;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.uinfo.UserService;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.helper.PrivateChatMessageRestrictionHelper;
import com.wanxing.module_main.present.Chatp2pPresent;
import com.wanxing.module_main.response.ChatMessageBean;
import com.wanxing.module_main.ui.attachments.GiftAttachment;
import com.wanxing.module_main.ui.attachments.UserInfoAttachment;
import com.wanxing.module_main.ui.dialog.ChatGiftUnlockDialog;
import com.wanxing.module_main.widgets.ChatQuickReplyView;
import com.wanxing.module_main.widgets.chatRecordAudio.view.RecordStatusBarView;
import com.wanxing.module_main.widgets.chatRecordAudio.view.RecordView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.ThreadMode;

public final class Chatp2pActivity extends BaseUIActivity<Chatp2pPresent, vradygfx.icdkqoxt> implements irmdqstu.ameqpsol {
    public static final /* synthetic */ int ircmdwst = 0;
    public cdyhsfjl.vmkneqpo cdhnwfbx;
    public com.wanxing.module_main.ui.dialog.ivramyku rachnptu;
    public String ihpsofjb = "";
    public Boolean vrdkhpbx = Boolean.FALSE;
    public final com.wanxing.module_main.ui.adapter.rayksgxt vryhnwqf = new com.wanxing.module_main.ui.adapter.rayksgxt();

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    @Override // irmdqstu.ameqpsol
    public final void adhwqgfj(iamdkhob.ivhgbltu ivhgbltuVar) {
        UserBean userBeanAmeqpsol;
        ((vradygfx.icdkqoxt) mdkepoxu()).myweqsfj.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{(ivhgbltuVar == null || (userBeanAmeqpsol = ivhgbltuVar.ameqpsol()) == null) ? null : userBeanAmeqpsol.getId()}, 1)));
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new Chatp2pPresent(this);
    }

    @Override // irmdqstu.ameqpsol
    public final void ameqpsol(boolean z, boolean z2) {
        if (z2) {
            ((vradygfx.icdkqoxt) mdkepoxu()).rmkwqpsb.setVisibility(z ? 0 : 8);
            ((vradygfx.icdkqoxt) mdkepoxu()).rayksgxt.setVisibility(8);
            if (z) {
                ((vradygfx.icdkqoxt) mdkepoxu()).rmkwqpsb.setOnClickListener(new irdyhqob(this, 0));
                return;
            }
            return;
        }
        ((vradygfx.icdkqoxt) mdkepoxu()).rayksgxt.setVisibility(z ? 0 : 8);
        ((vradygfx.icdkqoxt) mdkepoxu()).rmkwqpsb.setVisibility(8);
        if (z) {
            ((vradygfx.icdkqoxt) mdkepoxu()).rayksgxt.setOnClickListener(new irdyhqob(this, 1));
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void clearHistoryEvent(amwsgblx.vmkneqpo event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        if (event.vmkneqpo.equals(this.ihpsofjb)) {
            com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.vryhnwqf;
            ArrayList arrayList = rayksgxtVar.adhwqgfj;
            int size = arrayList.size();
            arrayList.clear();
            rayksgxtVar.notifyItemRangeRemoved(0, size);
        }
    }

    @Override // irmdqstu.ameqpsol
    public final void cmdkheqj(ChatMessageBean msg) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
        this.vryhnwqf.ikhwpfjl(msg);
    }

    @Override // irmdqstu.ameqpsol
    public final void cmnpsoju(long j) {
        this.vryhnwqf.adhwqgfj(j);
    }

    public final boolean iadhwegf() {
        return true;
    }

    @Override // irmdqstu.ameqpsol
    public final void ihpsofjb(int i) {
        ((vradygfx.icdkqoxt) mdkepoxu()).cmnpsoju.setHint(i);
    }

    @Override // irmdqstu.ameqpsol
    public final void ikhwpfjl(ArrayList arrayList) {
        this.vryhnwqf.vmkneqpo(arrayList);
        vayhefxu(true);
    }

    @Override // irmdqstu.ameqpsol
    public final void imynpbxt(GiftAttachment giftAttachment) {
        GiftAttachment.Data data;
        GiftAttachment.Gift giftCmnpsoju;
        ChatAnimTypeEnum chatAnimTypeEnum;
        if (getLifecycle().cmnpsoju() != Lifecycle.State.vrmdykex || (data = (GiftAttachment.Data) giftAttachment.rayksgxt.vmkneqpo()) == null || (giftCmnpsoju = data.cmnpsoju()) == null) {
            return;
        }
        String strVmkneqpo = giftCmnpsoju.vmkneqpo();
        ChatAnimTypeEnum.vmkneqpo vmkneqpoVar = ChatAnimTypeEnum.adhwqgfj;
        Integer numCmnpsoju = giftCmnpsoju.cmnpsoju();
        vmkneqpoVar.getClass();
        if (numCmnpsoju == null) {
            chatAnimTypeEnum = ChatAnimTypeEnum.ikhwpfjl;
        } else {
            ChatAnimTypeEnum[] chatAnimTypeEnumArrValues = ChatAnimTypeEnum.values();
            int length = chatAnimTypeEnumArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    chatAnimTypeEnum = null;
                    break;
                }
                ChatAnimTypeEnum chatAnimTypeEnum2 = chatAnimTypeEnumArrValues[i];
                if (numCmnpsoju.intValue() == chatAnimTypeEnum2.rayksgxt) {
                    chatAnimTypeEnum = chatAnimTypeEnum2;
                    break;
                }
                i++;
            }
            if (chatAnimTypeEnum == null) {
                chatAnimTypeEnum = ChatAnimTypeEnum.ikhwpfjl;
            }
        }
        ChatAnimTypeEnum chatAnimTypeEnum3 = chatAnimTypeEnum;
        if (chatAnimTypeEnum3 == ChatAnimTypeEnum.ikhwpfjl || strVmkneqpo == null) {
            return;
        }
        ((vradygfx.icdkqoxt) mdkepoxu()).cdhnwfbx.rayksgxt(new com.example.common.widget.playresource.vmkneqpo(strVmkneqpo, chatAnimTypeEnum3, (rayhgolt.cmnpsoju) null, 4, (kotlin.jvm.internal.rmykpgbt) null));
    }

    public final IMMessage ircdkpjt() {
        Object next;
        cmhnweqp.rayksgxt rayksgxtVar;
        Iterator it = this.vryhnwqf.adhwqgfj.iterator();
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

    public final void irmysgfb() {
        Postcard postcardIvramyku = cmpsfbxt.vrmdykex.ivramyku("/module_main/activity/otherUserIfo");
        String str = this.ihpsofjb;
        Postcard postcardWithString = postcardIvramyku.withString("userId", str != null ? StringExtKt.ivramyku(str) : null);
        iamdkhob.ivhgbltu ivhgbltuVar = ((Chatp2pPresent) rcdeqgof()).vrmdykex;
        postcardWithString.withSerializable("userBean", ivhgbltuVar != null ? ivhgbltuVar.ameqpsol() : null).navigation();
    }

    @Override // irmdqstu.ameqpsol
    public final void ivramyku(String str, ArrayList<ChatGiftUnlockBean> arrayList) {
        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar = ChatGiftUnlockDialog.vrmdykex;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        vmkneqpoVar.getClass();
        ChatGiftUnlockDialog.vmkneqpo.vmkneqpo(str, arrayList, supportFragmentManager);
    }

    public final void onDestroy() {
        super.onDestroy();
        ((vradygfx.icdkqoxt) mdkepoxu()).cdhnwfbx.vmkneqpo();
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void onFriendRelationChange(com.example.common.utils.custommessage.systemTask.cmnpsoju event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        String str = this.ihpsofjb;
        String strIvramyku = str != null ? StringExtKt.ivramyku(str) : null;
        vaynjbxu.cmnpsoju cmnpsojuVar = event.vmkneqpo;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(String.valueOf(cmnpsojuVar.cmnpsoju()), strIvramyku)) {
            String strVmkneqpo = cmnpsojuVar.vmkneqpo();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "BE_FOLLOWED")) {
                ((Chatp2pPresent) rcdeqgof()).ikhwpfjl();
            } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "BE_UNFOLLOWED")) {
                ((Chatp2pPresent) rcdeqgof()).ikhwpfjl();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onPause() {
        super/*com.trello.rxlifecycle3.components.support.RxAppCompatActivity*/.onPause();
        ((MsgService) NIMClient.getService(MsgService.class)).setChattingAccount(MsgService.MSG_CHATTING_ACCOUNT_NONE, SessionTypeEnum.P2P);
        com.example.common.utils.rcmdsgjl.vmkneqpo = false;
        rayknwst.rayksgxt.ameqpsol().adhwqgfj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super/*com.trello.rxlifecycle3.components.support.RxAppCompatActivity*/.onResume();
        ((MsgService) NIMClient.getService(MsgService.class)).setChattingAccount(this.ihpsofjb, SessionTypeEnum.P2P);
        com.example.common.utils.rcmdsgjl.vmkneqpo = true;
        ((Chatp2pPresent) rcdeqgof()).ikhwpfjl();
    }

    @Override // irmdqstu.ameqpsol
    public final void rayksgxt() {
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager, "supportFragmentManager", DialogFragment.class);
            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, DialogFragment.class.getName());
                return;
            }
            return;
        }
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager2, "supportFragmentManager", DialogFragment.class);
        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(supportFragmentManager2, DialogFragment.class.getName());
        }
    }

    public final void rkepsjbu() throws NullPointerException {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        if (this.ihpsofjb == null) {
            mdhnqpfx.ikhwpfjl.cmnpsoju(getString(R.string.text_chat_text_user_unknown));
            finish();
            return;
        }
        vrahqpbl(true);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        ((vradygfx.icdkqoxt) mdkepoxu()).vrmdykex.setSelected(false);
        hnqsgjbt.adhwqgfj(((vradygfx.icdkqoxt) mdkepoxu()).vryhnwqf, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vrdkhpbx, Boolean.TRUE));
        Chatp2pPresent chatp2pPresent = (Chatp2pPresent) rcdeqgof();
        String str = this.ihpsofjb;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(str);
        chatp2pPresent.ivramyku = str;
        Integer numVrmdykex = kotlin.text.cdhnwfbx.vrmdykex(StringExtKt.ivramyku(str));
        chatp2pPresent.irdyhqob = new PrivateChatMessageRestrictionHelper(numVrmdykex != null ? numVrmdykex.intValue() : 0);
        MsgServiceObserve msgServiceObserve = chatp2pPresent.rmykpgbt;
        msgServiceObserve.observeMsgStatus(chatp2pPresent.myweqsfj, true);
        msgServiceObserve.observeReceiveMessage(chatp2pPresent.icdkqoxt, true);
        msgServiceObserve.observeMessageReceipt(chatp2pPresent.rcmdsgjl, true);
        rayknepf.vmkneqpo.vrdkhpbx(NimCustomMsgUtils.vmkneqpo.vmkneqpo(new com.voiceroom.ui.viewmodel.game.vmkneqpo(chatp2pPresent, 7)), ((ivrchsgj.vmkneqpo) chatp2pPresent).cmnpsoju);
        RecyclerView recyclerView = ((vradygfx.icdkqoxt) mdkepoxu()).vrdkhpbx;
        recyclerView.setOnTouchListener(new com.example.common.utils.icdkqoxt(this, recyclerView));
        cdyhsfjl.vmkneqpo vmkneqpoVar = new cdyhsfjl.vmkneqpo();
        vmkneqpoVar.cmnpsoju = (InputMethodManager) getSystemService("input_method");
        vmkneqpoVar.vmkneqpo = ((vradygfx.icdkqoxt) mdkepoxu()).cmnpsoju;
        this.cdhnwfbx = vmkneqpoVar;
        float f = 32;
        com.example.common.utils.myweqsfj.ameqpsol(((vradygfx.icdkqoxt) mdkepoxu()).ivramyku, this.ihpsofjb, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        RecyclerView recyclerView2 = ((vradygfx.icdkqoxt) mdkepoxu()).vrdkhpbx;
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.vryhnwqf;
        recyclerView2.setAdapter(rayksgxtVar);
        SimpleItemAnimator itemAnimator = recyclerView2.getItemAnimator();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        itemAnimator.setSupportsChangeAnimations(false);
        ((vradygfx.icdkqoxt) mdkepoxu()).ihpsofjb.myweqsfj(false);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vradygfx.icdkqoxt) mdkepoxu()).cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vradygfx.icdkqoxt) mdkepoxu()).vryhnwqf.setOnItemClickListener(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str2) {
                String it = str2;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ((Chatp2pPresent) this.rayksgxt.rcdeqgof()).rmdnweqx(it);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vradygfx.icdkqoxt) mdkepoxu()).adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final Chatp2pActivity chatp2pActivity = this.rayksgxt;
                ((Chatp2pPresent) chatp2pActivity.rcdeqgof()).ivramyku(new irckwqgf.rmykpgbt<iamdkhob.ivhgbltu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$3.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(iamdkhob.ivhgbltu ivhgbltuVar) {
                        iamdkhob.ivhgbltu it2 = ivhgbltuVar;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatUserSetting").withString("chatAccount", chatp2pActivity.ihpsofjb).navigation();
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vradygfx.icdkqoxt) mdkepoxu()).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = Chatp2pActivity.ircmdwst;
                this.rayksgxt.irmysgfb();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vradygfx.icdkqoxt) mdkepoxu()).ihpsofjb.addOnLayoutChangeListener(new com.voiceroom.ui.fragment.pk.vmkneqpo(this, 2));
        ((vradygfx.icdkqoxt) mdkepoxu()).cmnpsoju.addTextChangedListener(new cmdkheqj(this));
        ((vradygfx.icdkqoxt) mdkepoxu()).cmnpsoju.setOnTouchListener(new com.showroom.ui.dialog.music.vmkneqpo(this, 3));
        ((vradygfx.icdkqoxt) mdkepoxu()).irdyhqob.setOnClickListener(new irdyhqob(this, 2));
        ((vradygfx.icdkqoxt) mdkepoxu()).ircmdwst.setOnClickListener(new irdyhqob(this, 3));
        ((vradygfx.icdkqoxt) mdkepoxu()).rcmdsgjl.setOnClickListener(new irdyhqob(this, 4));
        ((vradygfx.icdkqoxt) mdkepoxu()).ihpsofjb.idwesgbx = new vrmdykex(this);
        rayksgxtVar.ivramyku = new rmdnweqx(this, 0);
        ((vradygfx.icdkqoxt) mdkepoxu()).vrdkhpbx.addOnScrollListener(new rmykpgbt(this));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vradygfx.icdkqoxt) mdkepoxu()).ikhwpfjl, 1500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$14
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                Chatp2pActivity chatp2pActivity = this.rayksgxt;
                cdyhsfjl.vmkneqpo vmkneqpoVar2 = chatp2pActivity.cdhnwfbx;
                if (vmkneqpoVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mChatUiHelper");
                    throw null;
                }
                vmkneqpoVar2.cmnpsoju.hideSoftInputFromWindow(vmkneqpoVar2.vmkneqpo.getWindowToken(), 0);
                FragmentManager supportFragmentManager = chatp2pActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                String str2 = chatp2pActivity.ihpsofjb;
                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/send_gift", "receiveUser", str2 != null ? StringExtKt.ivramyku(str2) : null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vradygfx.icdkqoxt) mdkepoxu()).ameqpsol.setOnClickListener(new irdyhqob(this, 5));
        vradygfx.icdkqoxt icdkqoxtVar = (vradygfx.icdkqoxt) mdkepoxu();
        RecordStatusBarView recordStatusBarView = ((vradygfx.icdkqoxt) mdkepoxu()).rmdnweqx;
        RecordView recordView = icdkqoxtVar.rmykpgbt;
        recordStatusBarView.setOnCancelView(new rwefjblt.ivramyku(recordView, 15));
        recordView.ivramyku = recordStatusBarView;
        recordStatusBarView.setMaxDuration(recordView.adhwqgfj);
        ((vradygfx.icdkqoxt) mdkepoxu()).rmykpgbt.setRecordSuccessCallBack(new ihpsofjb(this));
        ((vradygfx.icdkqoxt) mdkepoxu()).vrmdykex.setOnCheckedChangeListener(new com.showroom.ui.dialog.linkMic.ivramyku(this, 2));
        ((Chatp2pPresent) rcdeqgof()).vrdkhpbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends ChatMessageBean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$18
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ChatMessageBean> list) {
                cmhnweqp.rayksgxt rayksgxtVar2;
                List<? extends ChatMessageBean> it = list;
                Chatp2pPresent chatp2pPresent2 = (Chatp2pPresent) this.rayksgxt.rcdeqgof();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                ChatMessageBean chatMessageBean = (ChatMessageBean) kotlin.collections.neqsfblt.vmnepjlt(it);
                if (chatMessageBean != null && (rayksgxtVar2 = chatMessageBean.rayksgxt) != null) {
                    IMMessage iMMessage = rayksgxtVar2.vmkneqpo;
                    String str2 = chatp2pPresent2.ivramyku;
                    if (str2 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mChatAccount");
                        throw null;
                    }
                    chatp2pPresent2.ihpsofjb.sendMessageReceipt(str2, iMMessage);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((Chatp2pPresent) rcdeqgof()).vryhnwqf.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$19
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str2) {
                ((vradygfx.icdkqoxt) this.rayksgxt.mdkepoxu()).icdkqoxt.setText(str2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((Chatp2pPresent) rcdeqgof()).cdhnwfbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.Chatp2pActivity$initListener$20
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                ((vradygfx.icdkqoxt) this.rayksgxt.mdkepoxu()).ihpsofjb.ihpsofjb(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((Chatp2pPresent) rcdeqgof()).ivramyku(null);
        Chatp2pPresent chatp2pPresent2 = (Chatp2pPresent) rcdeqgof();
        UserService userService = (UserService) NIMClient.getService(UserService.class);
        String str2 = chatp2pPresent2.ivramyku;
        if (str2 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mChatAccount");
            throw null;
        }
        NimUserInfo userInfo = userService.getUserInfo(str2);
        if (userInfo != null) {
            chatp2pPresent2.vryhnwqf.ihpsofjb(userInfo.getName());
        } else {
            UserService userService2 = (UserService) NIMClient.getService(UserService.class);
            String str3 = chatp2pPresent2.ivramyku;
            if (str3 == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mChatAccount");
                throw null;
            }
            userService2.fetchUserInfo(kotlin.collections.cdhnwfbx.cmnpsoju(str3)).setCallback(new rwefjblt.ivramyku(chatp2pPresent2, 12));
        }
        ((Chatp2pPresent) rcdeqgof()).rayksgxt(ircdkpjt());
    }

    @Override // irmdqstu.ameqpsol
    public final void rmdnweqx(ChatMessageBean chatMessageBean) {
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.vryhnwqf;
        int iIndexOf = rayksgxtVar.adhwqgfj.indexOf(chatMessageBean);
        if (iIndexOf > 0) {
            rayksgxtVar.rayksgxt(chatMessageBean);
        }
        if (iIndexOf != 0) {
            rayksgxtVar.cmnpsoju(kotlin.collections.rachnptu.ikhwpfjl(chatMessageBean));
        }
    }

    public final void vayhefxu(boolean z) {
        int size = this.vryhnwqf.adhwqgfj.size();
        if (size > 0) {
            size--;
        }
        if (z) {
            ((vradygfx.icdkqoxt) mdkepoxu()).vrdkhpbx.smoothScrollToPosition(size);
        } else {
            ((vradygfx.icdkqoxt) mdkepoxu()).vrdkhpbx.scrollToPosition(size);
        }
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_chat_activity_chatp2p, (ViewGroup) null, false);
        int i = R.id.cl_bottom_layout;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_bottom_layout, constraintLayoutInflate) != null) {
            i = R.id.click_to_say;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.click_to_say, constraintLayoutInflate) != null) {
                i = R.id.edt_input_text;
                AppCompatEditText appCompatEditTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_input_text, constraintLayoutInflate);
                if (appCompatEditTextIcdkqoxt != null) {
                    i = R.id.fl_call_video;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_call_video, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.he_prohibited_speaking;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.he_prohibited_speaking, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            i = R.id.iv_avatar;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, constraintLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i = R.id.iv_more_setting;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_more_setting, constraintLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i = R.id.iv_send_gift;
                                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_send_gift, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt4 != null) {
                                        i = R.id.iv_send_mode;
                                        CheckBox checkBoxIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_send_mode, constraintLayoutInflate);
                                        if (checkBoxIcdkqoxt != null) {
                                            i = R.id.iv_send_text;
                                            ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_send_text, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt5 != null) {
                                                i = R.id.iv_title_back;
                                                ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_title_back, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt6 != null) {
                                                    i = R.id.record_status_view;
                                                    RecordStatusBarView recordStatusBarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.record_status_view, constraintLayoutInflate);
                                                    if (recordStatusBarViewIcdkqoxt != null) {
                                                        i = R.id.record_view;
                                                        RecordView recordViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.record_view, constraintLayoutInflate);
                                                        if (recordViewIcdkqoxt != null) {
                                                            i = R.id.refresh_layout;
                                                            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.refresh_layout, constraintLayoutInflate);
                                                            if (smartRefreshLayoutIcdkqoxt != null) {
                                                                i = R.id.rv_msg;
                                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_msg, constraintLayoutInflate);
                                                                if (recyclerViewIcdkqoxt != null) {
                                                                    i = R.id.rv_quick_reply;
                                                                    ChatQuickReplyView chatQuickReplyViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_quick_reply, constraintLayoutInflate);
                                                                    if (chatQuickReplyViewIcdkqoxt != null) {
                                                                        i = R.id.svga_img;
                                                                        PlayMp4SvgaResourceView playMp4SvgaResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_img, constraintLayoutInflate);
                                                                        if (playMp4SvgaResourceViewIcdkqoxt != null) {
                                                                            i = R.id.title_bar_bottom_line;
                                                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar_bottom_line, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt2 != null) {
                                                                                i = R.id.tv_income_tips;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_income_tips, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_send_image;
                                                                                    ImageView imageViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_image, constraintLayoutInflate);
                                                                                    if (imageViewIcdkqoxt7 != null) {
                                                                                        i = R.id.tv_send_take_photo;
                                                                                        ImageView imageViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_take_photo, constraintLayoutInflate);
                                                                                        if (imageViewIcdkqoxt8 != null) {
                                                                                            i = R.id.tv_user_id;
                                                                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutInflate);
                                                                                            if (textViewIcdkqoxt != null) {
                                                                                                i = R.id.tv_user_nickname;
                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_nickname, constraintLayoutInflate);
                                                                                                if (marqueeTextViewIcdkqoxt != null) {
                                                                                                    i = R.id.you_prohibited_speaking;
                                                                                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.you_prohibited_speaking, constraintLayoutInflate);
                                                                                                    if (viewIcdkqoxt3 != null) {
                                                                                                        return new vradygfx.icdkqoxt(constraintLayoutInflate, appCompatEditTextIcdkqoxt, imageViewIcdkqoxt, viewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, checkBoxIcdkqoxt, imageViewIcdkqoxt5, imageViewIcdkqoxt6, recordStatusBarViewIcdkqoxt, recordViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, recyclerViewIcdkqoxt, chatQuickReplyViewIcdkqoxt, playMp4SvgaResourceViewIcdkqoxt, viewIcdkqoxt2, imageViewIcdkqoxt7, imageViewIcdkqoxt8, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, viewIcdkqoxt3);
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

    @Override // irmdqstu.ameqpsol
    public final void vrdkhpbx(ArrayList arrayList) {
        com.wanxing.module_main.ui.adapter.rayksgxt rayksgxtVar = this.vryhnwqf;
        if (!rayksgxtVar.adhwqgfj.isEmpty()) {
            rayksgxtVar.cmnpsoju(arrayList);
            return;
        }
        rayksgxtVar.cmnpsoju(arrayList);
        if (rayksgxtVar.adhwqgfj.isEmpty()) {
            return;
        }
        vayhefxu(false);
    }
}