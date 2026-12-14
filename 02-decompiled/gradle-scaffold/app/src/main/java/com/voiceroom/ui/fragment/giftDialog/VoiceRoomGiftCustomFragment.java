package com.voiceroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.SpanUtil;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.imynwpfb;
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import dkwegfbl.vmkneqpo;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.cmdkhqlt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftCustomFragment extends BaseFragment<cmdkhqlt> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);

    public static final class cmnpsoju implements rayksgxt<VoiceRoomGiftViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomGiftViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomGiftViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomGiftViewModel voiceRoomGiftViewModel = this.rayksgxt;
            if (voiceRoomGiftViewModel != null) {
                return voiceRoomGiftViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomGiftViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftCustomFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r1;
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_gift_custom, (ViewGroup) null, false);
        int i = R.id.iv_gift_cover;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_cover, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.svga_gift_cover_board;
            SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_gift_cover_board, constraintLayoutInflate);
            if (sVGAImageView2Icdkqoxt != null) {
                i = R.id.tv_gift_desc;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_desc, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_gift_user_name;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_user_name, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.view_bg;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_bg, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            return new cmdkhqlt(constraintLayoutInflate, imageViewIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            vrahqpbl().ameqpsol.irdyhqob(true);
            vrahqpbl().ameqpsol.setImageDrawable((Drawable) null);
        } catch (Exception unused) {
        }
        try {
            myweqsfj.cmnpsoju(vrahqpbl().cmnpsoju);
        } catch (Exception unused2) {
        }
        try {
            ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.rmykpgbt(this);
        } catch (Exception unused3) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomGiftBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftCustomFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean voiceRoomGiftBean) {
                ArrayList arrayListCmnpsoju;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO;
                VoiceRoomGiftBean voiceRoomGiftBean2 = voiceRoomGiftBean;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = null;
                Object obj = null;
                if (voiceRoomGiftBean2 != null) {
                    for (Object obj2 : voiceRoomGiftBean2) {
                        if (cdhnwfbx.vmkneqpo(((VoiceRoomGiftBean.VoiceRoomGiftBeanItem) obj2).ameqpsol(), "5")) {
                            obj = obj2;
                            break;
                        }
                    }
                    voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) obj;
                }
                if (voiceRoomGiftBeanItem != null && (arrayListCmnpsoju = voiceRoomGiftBeanItem.cmnpsoju()) != null && (giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) kotlin.collections.neqsfblt.rmkwqpsb(arrayListCmnpsoju)) != null) {
                    VoiceRoomGiftCustomFragment voiceRoomGiftCustomFragment = VoiceRoomGiftCustomFragment.this;
                    imynwpfb.vmkneqpo(voiceRoomGiftCustomFragment.vrahqpbl().ameqpsol, "gift_custom_frame1.svga");
                    float f = 54;
                    myweqsfj.rmykpgbt(voiceRoomGiftCustomFragment.vrahqpbl().cmnpsoju, StringExtKt.vrmdykex(giftDisplayVO.rayksgxt()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    String strAdhwqgfj = giftDisplayVO.adhwqgfj();
                    if (strAdhwqgfj == null) {
                        strAdhwqgfj = "";
                    }
                    CharSequence charSequenceVmkneqpo = giftDisplayVO.vmkneqpo();
                    CharSequence charSequence = charSequenceVmkneqpo != null ? charSequenceVmkneqpo : "";
                    voiceRoomGiftCustomFragment.vrahqpbl().ivramyku.setText(charSequence);
                    ivknsgbu ivknsgbuVar = new ivknsgbu();
                    ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_gift_custom_title), Arrays.copyOf(new Object[]{charSequence, strAdhwqgfj}, 2)));
                    FragmentActivity fragmentActivityRequireActivity = voiceRoomGiftCustomFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    int iVmkneqpo = com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_fa45ff, fragmentActivityRequireActivity);
                    SpanUtil.Which which = SpanUtil.Which.rayksgxt;
                    ivknsgbuVar.ivramyku(charSequence, iVmkneqpo, false, which);
                    FragmentActivity fragmentActivityRequireActivity2 = voiceRoomGiftCustomFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
                    ivknsgbuVar.ivramyku(strAdhwqgfj, com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_fa45ff, fragmentActivityRequireActivity2), false, which);
                    ivknsgbuVar.adhwqgfj(voiceRoomGiftCustomFragment.vrahqpbl().rayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}