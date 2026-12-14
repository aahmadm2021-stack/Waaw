package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.module_net.response.ChatGiftUnlockBean;
import com.example.module_net.response.UserBean;
import com.ss.bytertc.engine.type.UserMessageSendResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import vradygfx.cdhnwfbx;

public final class ChatGiftUnlockDialog extends BaseDialogFragment<cdhnwfbx> {
    public static final vmkneqpo vrmdykex = new vmkneqpo(null);
    public String adhwqgfj;
    public List<ChatGiftUnlockBean> ikhwpfjl;
    public final GiftAdapter rayksgxt = new GiftAdapter();
    public final kotlin.rayksgxt ivramyku = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.wanxing.module_main.present.ameqpsol>() { // from class: com.wanxing.module_main.ui.dialog.ChatGiftUnlockDialog$viewModel$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final com.wanxing.module_main.present.ameqpsol invoke() {
            return new icmykgfx(this.rayksgxt).vmkneqpo(com.wanxing.module_main.present.ameqpsol.class);
        }
    });

    public static final class GiftAdapter extends com.chad.library.adapter.base.vmkneqpo<ChatGiftUnlockBean, ivykpsjb.cmnpsoju> {
        public ChatGiftUnlockBean iramdesf;

        public GiftAdapter() {
            super(R.layout.chat_item_gift_unlock);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju helper, Object obj) {
            ChatGiftUnlockBean chatGiftUnlockBean = (ChatGiftUnlockBean) obj;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            ((RecyclerView.ViewHolder) helper).itemView.setSelected(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(chatGiftUnlockBean, this.iramdesf));
            helper.cmnpsoju(R.id.tv_gift_price).setText(chatGiftUnlockBean != null ? chatGiftUnlockBean.vmkneqpo() : null);
            ImageView imageViewCmnpsoju = helper.cmnpsoju(R.id.iv_gift);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(imageViewCmnpsoju, "helper.getView<ImageView>(R.id.iv_gift)");
            myweqsfj.rmykpgbt(imageViewCmnpsoju, chatGiftUnlockBean != null ? chatGiftUnlockBean.getIcon() : null, iramdesf.vmkneqpo(UserMessageSendResult.USER_MESSAGE_SEND_RESULT_SERVER_PARAMS_NOT_SET), iramdesf.vmkneqpo(98), 0);
        }
    }

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }

        public static void vmkneqpo(String str, ArrayList arrayList, FragmentManager fragmentManager) {
            ChatGiftUnlockDialog chatGiftUnlockDialog = new ChatGiftUnlockDialog();
            Bundle bundle = new Bundle();
            bundle.putString("key_chat_user_id", str);
            bundle.putSerializable("key_gifts", arrayList);
            chatGiftUnlockDialog.setArguments(bundle);
            chatGiftUnlockDialog.show(fragmentManager, (String) null);
        }
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.adhwqgfj = arguments.getString("key_chat_user_id");
            ArrayList serializable = arguments.getSerializable("key_gifts");
            ArrayList arrayList = serializable instanceof ArrayList ? serializable : null;
            this.ikhwpfjl = arrayList != null ? kotlin.collections.neqsfblt.cmykqsjt(arrayList, 2) : null;
        }
        if (this.adhwqgfj == null || this.ikhwpfjl == null) {
            dismiss();
            mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_unknown_error));
            return;
        }
        RecyclerView recyclerView = ((cdhnwfbx) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
        GiftAdapter giftAdapter = this.rayksgxt;
        recyclerView.setAdapter(giftAdapter);
        final int i = 0;
        ((cdhnwfbx) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.vmkneqpo
            public final /* synthetic */ ChatGiftUnlockDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ChatGiftUnlockDialog chatGiftUnlockDialog = this.ivramyku;
                switch (i) {
                    case 0:
                        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar = ChatGiftUnlockDialog.vrmdykex;
                        ChatGiftUnlockBean chatGiftUnlockBean = chatGiftUnlockDialog.rayksgxt.iramdesf;
                        if (chatGiftUnlockBean != null) {
                            String str = chatGiftUnlockDialog.adhwqgfj;
                            if (str != null) {
                                com.wanxing.module_main.present.ameqpsol ameqpsolVar = (com.wanxing.module_main.present.ameqpsol) chatGiftUnlockDialog.ivramyku.getValue();
                                String id = chatGiftUnlockBean.getId();
                                if (id == null) {
                                    id = "";
                                }
                                ameqpsolVar.rayksgxt(str, id);
                            }
                        } else {
                            mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_send_gift_null_tips));
                        }
                        break;
                    default:
                        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar2 = ChatGiftUnlockDialog.vrmdykex;
                        chatGiftUnlockDialog.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((cdhnwfbx) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.vmkneqpo
            public final /* synthetic */ ChatGiftUnlockDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ChatGiftUnlockDialog chatGiftUnlockDialog = this.ivramyku;
                switch (i2) {
                    case 0:
                        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar = ChatGiftUnlockDialog.vrmdykex;
                        ChatGiftUnlockBean chatGiftUnlockBean = chatGiftUnlockDialog.rayksgxt.iramdesf;
                        if (chatGiftUnlockBean != null) {
                            String str = chatGiftUnlockDialog.adhwqgfj;
                            if (str != null) {
                                com.wanxing.module_main.present.ameqpsol ameqpsolVar = (com.wanxing.module_main.present.ameqpsol) chatGiftUnlockDialog.ivramyku.getValue();
                                String id = chatGiftUnlockBean.getId();
                                if (id == null) {
                                    id = "";
                                }
                                ameqpsolVar.rayksgxt(str, id);
                            }
                        } else {
                            mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_send_gift_null_tips));
                        }
                        break;
                    default:
                        ChatGiftUnlockDialog.vmkneqpo vmkneqpoVar2 = ChatGiftUnlockDialog.vrmdykex;
                        chatGiftUnlockDialog.dismiss();
                        break;
                }
            }
        });
        kotlin.rayksgxt rayksgxtVar = this.ivramyku;
        ((com.wanxing.module_main.present.ameqpsol) rayksgxtVar.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.ChatGiftUnlockDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    ChatGiftUnlockDialog.this.dismiss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) giftAdapter).irdyhqob = new com.wanxing.module_main.ui.dialog.cmnpsoju(this, 0);
        ((com.wanxing.module_main.present.ameqpsol) rayksgxtVar.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.ChatGiftUnlockDialog.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    vmkneqpo vmkneqpoVar = ChatGiftUnlockDialog.vrmdykex;
                    ChatGiftUnlockDialog chatGiftUnlockDialog = ChatGiftUnlockDialog.this;
                    ((com.wanxing.module_main.present.ameqpsol) chatGiftUnlockDialog.ivramyku.getValue()).ikhwpfjl.ihpsofjb(Boolean.FALSE);
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager childFragmentManager = chatGiftUnlockDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = chatGiftUnlockDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                    chatGiftUnlockDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        List<ChatGiftUnlockBean> list = this.ikhwpfjl;
        giftAdapter.iramdesf = list != null ? (ChatGiftUnlockBean) kotlin.collections.neqsfblt.rmkwqpsb(list) : null;
        giftAdapter.vmnepjlt(this.ikhwpfjl);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_chat_gift_unlock, (ViewGroup) null, false);
        int i = R.id.cl_dialog;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog, constraintLayoutInflate) != null) {
            i = R.id.iv_end_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_end_bg, constraintLayoutInflate) != null) {
                i = R.id.rv_gift;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_gift, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.tv_cancel;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_send_gift;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_gift, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.tv_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                return new cdhnwfbx(constraintLayoutInflate, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}