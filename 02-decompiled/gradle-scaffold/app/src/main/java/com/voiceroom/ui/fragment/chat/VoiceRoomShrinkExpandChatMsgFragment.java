package com.voiceroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.GradientMarqueeTextView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.BarrageTextAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.chat.VoiceRoomChatViewModel;
import com.voiceroom.widgets.VoiceRoomBaseMsgAvatar;
import irmyhnqs.ameqpsol;
import irmyhnqs.ivramyku;
import irmyhnqs.rayksgxt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.vamkpgfj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomShrinkExpandChatMsgFragment extends BaseFragment<vamkpgfj> implements ameqpsol, rayksgxt {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomChatViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomChatViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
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
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomChatViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkExpandChatMsgFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_twenty_text_chat, (ViewGroup) null, false);
        int i = R.id.bg_view_line;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_view_line, linearLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.fl_bubble;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_bubble, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tvAll;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAll, linearLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tvChat;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvChat, linearLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.tvGift;
                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGift, linearLayoutInflate);
                        if (textViewIcdkqoxt4 != null) {
                            i = R.id.tv_nickname;
                            GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_nickname, linearLayoutInflate);
                            if (gradientMarqueeTextViewIcdkqoxt != null) {
                                i = R.id.vrVoiceRoomAvatar;
                                VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vrVoiceRoomAvatar, linearLayoutInflate);
                                if (voiceRoomBaseMsgAvatarIcdkqoxt != null) {
                                    return new vamkpgfj(linearLayoutInflate, viewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, gradientMarqueeTextViewIcdkqoxt, voiceRoomBaseMsgAvatarIcdkqoxt);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i) {
        List listIvramyku = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
        ivramyku ivramykuVar = (ivramyku) rcmdsgjl.adhwqgfj(listIvramyku, ivramyku.class);
        if (ivramykuVar != null) {
            ivramykuVar.vhneqgbt(i);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomChatViewModel) this.ikhwpfjl.getValue()).ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new irckwqgf.rmykpgbt<BarrageTextAttachment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkExpandChatMsgFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BarrageTextAttachment barrageTextAttachment) {
                VoiceRoomInfoBean.User userRayksgxt;
                Integer numIhpsofjb;
                VoiceRoomInfoBean.User userRayksgxt2;
                VoiceRoomInfoBean.User userRayksgxt3;
                VoiceRoomInfoBean.User userRayksgxt4;
                VoiceRoomInfoBean.User userRayksgxt5;
                VoiceRoomInfoBean.User userRayksgxt6;
                VoiceRoomInfoBean.User userRayksgxt7;
                BarrageTextAttachment barrageTextAttachment2 = barrageTextAttachment;
                VoiceRoomShrinkExpandChatMsgFragment voiceRoomShrinkExpandChatMsgFragment = this.rayksgxt;
                vamkpgfj vamkpgfjVarVrahqpbl = voiceRoomShrinkExpandChatMsgFragment.vrahqpbl();
                com.voiceroom.bean.ameqpsol data = barrageTextAttachment2.getData();
                String avatar = (data == null || (userRayksgxt7 = data.rayksgxt()) == null) ? null : userRayksgxt7.getAvatar();
                com.voiceroom.bean.ameqpsol data2 = barrageTextAttachment2.getData();
                String strRayksgxt = (data2 == null || (userRayksgxt6 = data2.rayksgxt()) == null) ? null : userRayksgxt6.rayksgxt();
                com.voiceroom.bean.ameqpsol data3 = barrageTextAttachment2.getData();
                String strAdhwqgfj = (data3 == null || (userRayksgxt5 = data3.rayksgxt()) == null) ? null : userRayksgxt5.adhwqgfj();
                com.voiceroom.bean.ameqpsol data4 = barrageTextAttachment2.getData();
                Boolean boolIvramyku = (data4 == null || (userRayksgxt4 = data4.rayksgxt()) == null) ? null : userRayksgxt4.ivramyku();
                com.voiceroom.bean.ameqpsol data5 = barrageTextAttachment2.getData();
                vamkpgfjVarVrahqpbl.vrmdykex.setAvatar(new VoiceRoomBaseMsgAvatar.vmkneqpo(avatar, strRayksgxt, strAdhwqgfj, null, boolIvramyku, (data5 == null || (userRayksgxt3 = data5.rayksgxt()) == null) ? null : userRayksgxt3.irdyhqob()));
                vamkpgfj vamkpgfjVarVrahqpbl2 = voiceRoomShrinkExpandChatMsgFragment.vrahqpbl();
                com.voiceroom.bean.ameqpsol data6 = barrageTextAttachment2.getData();
                vamkpgfjVarVrahqpbl2.ikhwpfjl.setText((data6 == null || (userRayksgxt2 = data6.rayksgxt()) == null) ? null : userRayksgxt2.irdyhqob());
                GradientMarqueeTextView gradientMarqueeTextView = voiceRoomShrinkExpandChatMsgFragment.vrahqpbl().ikhwpfjl;
                cdhnwfbx.ivramyku(gradientMarqueeTextView, "mBinding.tvNickname");
                com.voiceroom.bean.ameqpsol data7 = barrageTextAttachment2.getData();
                hnqsgjbt.rayksgxt(gradientMarqueeTextView, (data7 == null || (userRayksgxt = data7.rayksgxt()) == null || (numIhpsofjb = userRayksgxt.ihpsofjb()) == null) ? null : numIhpsofjb.toString(), R.color.color_white);
                vamkpgfj vamkpgfjVarVrahqpbl3 = voiceRoomShrinkExpandChatMsgFragment.vrahqpbl();
                com.voiceroom.bean.ameqpsol data8 = barrageTextAttachment2.getData();
                vamkpgfjVarVrahqpbl3.ameqpsol.setText(acdywgoj.rayksgxt.rmykpgbt(": ", data8 != null ? data8.ameqpsol() : null));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // irmyhnqs.rayksgxt
    public final void myweqsfj() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(linearLayout, true);
    }

    @Override // irmyhnqs.ameqpsol
    public final void rcdeqgof() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.cmnpsoju(linearLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vamkpgfj vamkpgfjVarVrahqpbl = vrahqpbl();
        vamkpgfjVarVrahqpbl.rayksgxt.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 0));
        vamkpgfj vamkpgfjVarVrahqpbl2 = vrahqpbl();
        vamkpgfjVarVrahqpbl2.ivramyku.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 1));
        vamkpgfj vamkpgfjVarVrahqpbl3 = vrahqpbl();
        vamkpgfjVarVrahqpbl3.adhwqgfj.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 2));
        vamkpgfj vamkpgfjVarVrahqpbl4 = vrahqpbl();
        vamkpgfjVarVrahqpbl4.cmnpsoju.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 3));
        vamkpgfj vamkpgfjVarVrahqpbl5 = vrahqpbl();
        vamkpgfjVarVrahqpbl5.vrmdykex.setOnClickListener(new com.voiceroom.ui.fragment.chat.cmnpsoju(this, 4));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}