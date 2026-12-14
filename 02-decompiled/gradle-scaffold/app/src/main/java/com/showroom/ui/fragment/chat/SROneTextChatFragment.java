package com.showroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.GradientMarqueeTextView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.showroom.services.dispatcher.attachment.BarrageTextAttachment;
import com.showroom.ui.viewmodel.SRChatViewModel;
import com.showroom.ui.viewmodel.anim.irdyhqob;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.rcdeqgof;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SROneTextChatFragment extends BaseFragment<rcdeqgof> {
    public BarrageTextAttachment cmdkheqj;
    public ameqpsol irdyhqob;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRChatViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(irdyhqob.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment$special$$inlined$activityViewModels$default$4
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_one_text_chat, (ViewGroup) null, false);
        int i = R.id.funIcon;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.funIcon, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.showRoomIvOneTextChatAvatar;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomIvOneTextChatAvatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.showRoomLlOneTextChat;
                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomLlOneTextChat, constraintLayoutInflate);
                if (linearLayoutIcdkqoxt != null) {
                    i = R.id.showRoomTvOneTextChatAll;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomTvOneTextChatAll, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.showRoomTvOneTextChatChat;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomTvOneTextChatChat, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.showRoomTvOneTextChatContent;
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomTvOneTextChatContent, constraintLayoutInflate);
                            if (textViewIcdkqoxt3 != null) {
                                i = R.id.showRoomTvOneTextChatGift;
                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomTvOneTextChatGift, constraintLayoutInflate);
                                if (textViewIcdkqoxt4 != null) {
                                    i = R.id.showRoomTvOneTextChatNickname;
                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomTvOneTextChatNickname, constraintLayoutInflate);
                                    if (gradientMarqueeTextViewIcdkqoxt != null) {
                                        return new rcdeqgof(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, linearLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, gradientMarqueeTextViewIcdkqoxt);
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

    public final void ircdkpjt(int i) {
        List listIvramyku = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
        acnwqgtu.vmkneqpo vmkneqpoVar = (acnwqgtu.vmkneqpo) rcmdsgjl.adhwqgfj(listIvramyku, acnwqgtu.vmkneqpo.class);
        if (vmkneqpoVar != null) {
            vmkneqpoVar.iamhqsgx(i);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        ameqpsol ameqpsolVar = this.irdyhqob;
        if (ameqpsolVar != null) {
            ViewTreeObserver viewTreeObserver = ameqpsolVar.adhwqgfj;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(ameqpsolVar);
            }
            ameqpsolVar.adhwqgfj = null;
            ameqpsolVar.ivramyku = null;
            ameqpsolVar.rayksgxt = null;
        }
        this.irdyhqob = null;
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRChatViewModel) this.ikhwpfjl.getValue()).ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<BarrageTextAttachment, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BarrageTextAttachment barrageTextAttachment) {
                Integer numIhpsofjb;
                BarrageTextAttachment barrageTextAttachment2 = barrageTextAttachment;
                SROneTextChatFragment sROneTextChatFragment = SROneTextChatFragment.this;
                sROneTextChatFragment.cmdkheqj = barrageTextAttachment2;
                if (barrageTextAttachment2 == null) {
                    sROneTextChatFragment.vrahqpbl().rayksgxt.setVisibility(4);
                } else {
                    ivrckeoj.cmnpsoju data = barrageTextAttachment2.getData();
                    VoiceRoomInfoBean.User userAmeqpsol = data != null ? data.ameqpsol() : null;
                    ImageView imageView = sROneTextChatFragment.vrahqpbl().ameqpsol;
                    cdhnwfbx.ivramyku(imageView, "mBinding.showRoomIvOneTextChatAvatar");
                    float f = 32;
                    myweqsfj.cmdkheqj(imageView, StringExtKt.vrmdykex(userAmeqpsol != null ? userAmeqpsol.getAvatar() : null), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    sROneTextChatFragment.vrahqpbl().irdyhqob.setText(userAmeqpsol != null ? userAmeqpsol.irdyhqob() : null);
                    GradientMarqueeTextView gradientMarqueeTextView = sROneTextChatFragment.vrahqpbl().irdyhqob;
                    cdhnwfbx.ivramyku(gradientMarqueeTextView, "mBinding.showRoomTvOneTextChatNickname");
                    hnqsgjbt.rayksgxt(gradientMarqueeTextView, (userAmeqpsol == null || (numIhpsofjb = userAmeqpsol.ihpsofjb()) == null) ? null : numIhpsofjb.toString(), R.color.color_b1b1b1);
                    rcdeqgof rcdeqgofVarVrahqpbl = sROneTextChatFragment.vrahqpbl();
                    ivrckeoj.cmnpsoju data2 = barrageTextAttachment2.getData();
                    rcdeqgofVarVrahqpbl.ikhwpfjl.setText(data2 != null ? data2.cmnpsoju() : null);
                    sROneTextChatFragment.vrahqpbl().rayksgxt.setVisibility(0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rcdeqgof rcdeqgofVarVrahqpbl = vrahqpbl();
        final int i = 0;
        rcdeqgofVarVrahqpbl.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
        rcdeqgof rcdeqgofVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        rcdeqgofVarVrahqpbl2.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i2) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
        rcdeqgof rcdeqgofVarVrahqpbl3 = vrahqpbl();
        final int i3 = 2;
        rcdeqgofVarVrahqpbl3.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i3) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
        rcdeqgof rcdeqgofVarVrahqpbl4 = vrahqpbl();
        final int i4 = 3;
        rcdeqgofVarVrahqpbl4.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i4) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
        rcdeqgof rcdeqgofVarVrahqpbl5 = vrahqpbl();
        final int i5 = 4;
        rcdeqgofVarVrahqpbl5.vrmdykex.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i5) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
        rcdeqgof rcdeqgofVarVrahqpbl6 = vrahqpbl();
        final int i6 = 5;
        rcdeqgofVarVrahqpbl6.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.chat.vrmdykex
            public final /* synthetic */ SROneTextChatFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                ivrckeoj.cmnpsoju data;
                VoiceRoomInfoBean.User userAmeqpsol;
                String id;
                switch (i6) {
                    case 0:
                        SROneTextChatFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(0);
                        break;
                    case 1:
                        SROneTextChatFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(0);
                        break;
                    case 2:
                        SROneTextChatFragment this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt(0);
                        break;
                    case 3:
                        SROneTextChatFragment this$3 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ircdkpjt(1);
                        break;
                    case 4:
                        SROneTextChatFragment this$4 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$4, "this$0");
                        this$4.ircdkpjt(2);
                        break;
                    default:
                        SROneTextChatFragment this$5 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$5, "this$0");
                        BarrageTextAttachment barrageTextAttachment = this$5.cmdkheqj;
                        if (barrageTextAttachment != null && (data = barrageTextAttachment.getData()) != null && (userAmeqpsol = data.ameqpsol()) != null && (id = userAmeqpsol.getId()) != null) {
                            FragmentManager parentFragmentManager = this$5.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        ameqpsol ameqpsolVar = new ameqpsol(constraintLayout, new rmykpgbt<Rect, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SROneTextChatFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Rect rect) {
                Rect rect2 = rect;
                cdhnwfbx.adhwqgfj(rect2, "rect");
                com.example.common.basemvvm.cmnpsoju<Rect> cmnpsojuVar = ((irdyhqob) this.rayksgxt.vrmdykex.getValue()).adhwqgfj;
                if (!cdhnwfbx.vmkneqpo(cmnpsojuVar.rayksgxt(), rect2)) {
                    cmnpsojuVar.ihpsofjb(rect2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.irdyhqob = ameqpsolVar;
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