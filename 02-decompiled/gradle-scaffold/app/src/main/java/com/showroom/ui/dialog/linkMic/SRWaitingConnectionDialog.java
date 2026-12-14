package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.net.retrofit.bean.showroom.SRQueueChatResult;
import com.showroom.ui.adapter.linkMic.WaitingConnectionAdapter;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import dykhpgtu.keqpflxu;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRWaitingConnectionDialog extends BaseDialogFragment<keqpflxu> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRWaitingConnectionDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRWaitingConnectionDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final WaitingConnectionAdapter ivramyku = new WaitingConnectionAdapter();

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

    public final void bindData() {
        RecyclerView recyclerView = ((keqpflxu) ((BaseDialogFragment) this).mBinding).adhwqgfj;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.ivramyku);
        hnqsgjbt.ameqpsol(((keqpflxu) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRWaitingConnectionDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ((SRLinkMicViewModel) SRWaitingConnectionDialog.this.rayksgxt.getValue()).ihpsofjb();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_waiting_connecton, viewGroup, false);
        int i = R.id.isVideo;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.isVideo, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.item;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.item, constraintLayoutInflate) != null) {
                i = R.id.ivAvatar;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivAvatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.ivRecallIcon;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivRecallIcon, constraintLayoutInflate) != null) {
                        i = R.id.ivViolation;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivViolation, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.onRecall;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.onRecall, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                i = R.id.rvWaitingList;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvWaitingList, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tvIndex;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvIndex, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.tvRecall;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvRecall, constraintLayoutInflate) != null) {
                                            i = R.id.tvTime;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTime, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tvTitle;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    i = R.id.tvUserName;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvUserName, constraintLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i = R.id.tvViolationTips;
                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvViolationTips, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt4 != null) {
                                                            i = R.id.vTopLine;
                                                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vTopLine, constraintLayoutInflate);
                                                            if (viewIcdkqoxt3 != null) {
                                                                return new keqpflxu(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, viewIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt, textViewIcdkqoxt4, viewIcdkqoxt3);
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

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.rayksgxt;
        SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) viewModelLazy.getValue();
        sRLinkMicViewModel.rmkwqpsb.ihpsofjb(Boolean.FALSE);
        SRLinkMicViewModel sRLinkMicViewModel2 = (SRLinkMicViewModel) viewModelLazy.getValue();
        sRLinkMicViewModel2.rmkwqpsb.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRWaitingConnectionDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    SRWaitingConnectionDialog.this.dismissAllowingStateLoss();
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((SRLinkMicViewModel) viewModelLazy.getValue()).myweqsfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<SRQueueChatResult, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRWaitingConnectionDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(SRQueueChatResult sRQueueChatResult) {
                List listVmkneqpo;
                List listVmkneqpo2;
                String strCmdkheqj;
                String strIvramyku;
                Boolean boolVryhnwqf;
                CharSequence charSequenceRmykpgbt;
                List listVmkneqpo3;
                SRQueueChatResult sRQueueChatResult2 = sRQueueChatResult;
                SRWaitingConnectionDialog sRWaitingConnectionDialog = SRWaitingConnectionDialog.this;
                ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).irdyhqob.setText(Html.fromHtml(String.format(StringExtKt.rayksgxt(R.string.showroom_text_waiting_connect), Arrays.copyOf(new Object[]{(sRQueueChatResult2 == null || (listVmkneqpo3 = sRQueueChatResult2.vmkneqpo()) == null) ? "0" : Integer.valueOf(listVmkneqpo3.size())}, 1))));
                if (sRQueueChatResult2 != null) {
                    TextView textView = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).ikhwpfjl;
                    SRCommonVideoChat sRCommonVideoChatCmnpsoju = sRQueueChatResult2.cmnpsoju();
                    if (sRCommonVideoChatCmnpsoju == null || (strCmdkheqj = sRCommonVideoChatCmnpsoju.cmdkheqj()) == null) {
                        strCmdkheqj = " - ";
                    }
                    textView.setText(strCmdkheqj);
                    MarqueeTextView marqueeTextView = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).cmdkheqj;
                    SRCommonVideoChat sRCommonVideoChatCmnpsoju2 = sRQueueChatResult2.cmnpsoju();
                    CharSequence charSequence = "";
                    if (sRCommonVideoChatCmnpsoju2 == null || (strIvramyku = sRCommonVideoChatCmnpsoju2.ivramyku()) == null) {
                        strIvramyku = "";
                    }
                    marqueeTextView.setText(strIvramyku);
                    ImageView imageView = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).ameqpsol;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivAvatar");
                    SRCommonVideoChat sRCommonVideoChatCmnpsoju3 = sRQueueChatResult2.cmnpsoju();
                    float f = 48;
                    myweqsfj.cmdkheqj(imageView, sRCommonVideoChatCmnpsoju3 != null ? sRCommonVideoChatCmnpsoju3.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    TextView textView2 = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).vrmdykex;
                    SRCommonVideoChat sRCommonVideoChatCmnpsoju4 = sRQueueChatResult2.cmnpsoju();
                    if (sRCommonVideoChatCmnpsoju4 != null && (charSequenceRmykpgbt = sRCommonVideoChatCmnpsoju4.rmykpgbt()) != null) {
                        charSequence = charSequenceRmykpgbt;
                    }
                    textView2.setText(charSequence);
                    View view = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).cmnpsoju;
                    SRCommonVideoChat sRCommonVideoChatCmnpsoju5 = sRQueueChatResult2.cmnpsoju();
                    view.setSelected((sRCommonVideoChatCmnpsoju5 == null || (boolVryhnwqf = sRCommonVideoChatCmnpsoju5.vryhnwqf()) == null) ? false : boolVryhnwqf.booleanValue());
                }
                boolean z = ((sRQueueChatResult2 == null || (listVmkneqpo2 = sRQueueChatResult2.vmkneqpo()) == null) ? 0 : listVmkneqpo2.size()) > 0;
                ImageView imageView2 = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView2, "mBinding.ivViolation");
                boolean z2 = !z;
                hnqsgjbt.adhwqgfj(imageView2, z2);
                TextView textView3 = ((keqpflxu) ((BaseDialogFragment) sRWaitingConnectionDialog).mBinding).rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView3, "mBinding.tvViolationTips");
                hnqsgjbt.adhwqgfj(textView3, z2);
                if (sRQueueChatResult2 == null || (listVmkneqpo = sRQueueChatResult2.vmkneqpo()) == null) {
                    listVmkneqpo = EmptyList.rayksgxt;
                }
                sRWaitingConnectionDialog.ivramyku.vmnepjlt(listVmkneqpo);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((SRLinkMicViewModel) viewModelLazy.getValue()).irdyhqob();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}