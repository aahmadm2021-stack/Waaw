package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.imynwpfb;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.lucky_bag.LuckBagResultAdapter;
import com.voiceroom.ui.viewmodel.lucky_bag.LuckBagResultViewModel;
import dkwegfbl.vmkneqpo;
import java.util.Arrays;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rcmqpgjt.mynwsgxu;
import rykwsojt.ivrmhwsb;

public final class LuckBagResultDialog extends BaseDialogFragment<ivrmhwsb> {
    public final rayksgxt adhwqgfj = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<LuckBagResultAdapter>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckBagResultDialog$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final LuckBagResultAdapter invoke() {
            return new LuckBagResultAdapter();
        }
    });
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public String ivramyku;
    public String rayksgxt;

    public static final class cmnpsoju implements rayksgxt<LuckBagResultViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public LuckBagResultViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.LuckBagResultViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final LuckBagResultViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            LuckBagResultViewModel luckBagResultViewModel = this.rayksgxt;
            if (luckBagResultViewModel != null) {
                return luckBagResultViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(LuckBagResultViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckBagResultDialog$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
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

    public static final void iadhwegf(LuckBagResultDialog luckBagResultDialog, mynwsgxu mynwsgxuVar) throws NullPointerException {
        if (cdhnwfbx.vmkneqpo(luckBagResultDialog.ivramyku, "1")) {
            luckBagResultDialog.mdkepoxu().vmnepjlt(mynwsgxuVar != null ? mynwsgxuVar.cmnpsoju() : null);
            ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_congratulations_on_grabbing_the_lucky_bag));
            return;
        }
        if (!cdhnwfbx.vmkneqpo(mynwsgxuVar != null ? mynwsgxuVar.adhwqgfj() : null, "EXPIRED")) {
            luckBagResultDialog.mdkepoxu().vmnepjlt(mynwsgxuVar != null ? mynwsgxuVar.cmnpsoju() : null);
            ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_the_above_users_have_won_your_lucky_bag));
            return;
        }
        String strVrmdykex = mynwsgxuVar.vrmdykex();
        rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        if (cdhnwfbx.vmkneqpo(strVrmdykex, "YES")) {
            luckBagResultDialog.mdkepoxu().vmnepjlt(mynwsgxuVar.cmnpsoju());
            if (cdhnwfbx.vmkneqpo(mynwsgxuVar.ikhwpfjl(), "GOLD")) {
                ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_coins_have_been_returned_to_you_fromat), Arrays.copyOf(new Object[]{mynwsgxuVar.ivramyku()}, 1)));
                return;
            } else {
                if (cdhnwfbx.vmkneqpo(mynwsgxuVar.ikhwpfjl(), "GIFT")) {
                    ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_diamonds_have_been_returned_to_you_fromat), Arrays.copyOf(new Object[]{mynwsgxuVar.ivramyku()}, 1)));
                    return;
                }
                return;
            }
        }
        ConstraintLayout constraintLayoutInflate = luckBagResultDialog.getLayoutInflater().inflate(R.layout.voiceroom_dialog_luck_bag_result_empty, ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).vmkneqpo, false);
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_luck_bag_result_msg, constraintLayoutInflate);
        if (textViewIcdkqoxt == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.tv_luck_bag_result_msg)));
        }
        luckBagResultDialog.mdkepoxu().rkepsjbu(constraintLayoutInflate);
        if (cdhnwfbx.vmkneqpo(mynwsgxuVar.ikhwpfjl(), "GOLD")) {
            ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText("");
            acdywgoj.rayksgxt.neqsfblt(new Object[]{mynwsgxuVar.rayksgxt(), mynwsgxuVar.ivramyku()}, 2, StringExtKt.rayksgxt(R.string.voiceroom_text_luck_bag_gold_returned_fromat), textViewIcdkqoxt);
        } else if (cdhnwfbx.vmkneqpo(mynwsgxuVar.ikhwpfjl(), "GIFT")) {
            ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).ivramyku.setText("");
            acdywgoj.rayksgxt.neqsfblt(new Object[]{mynwsgxuVar.ivramyku(), mynwsgxuVar.ivramyku()}, 2, StringExtKt.rayksgxt(R.string.voiceroom_text_luck_bag_gift_returned_fromat), textViewIcdkqoxt);
        }
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        this.rayksgxt = arguments != null ? arguments.getString("luckBagId") : null;
        Bundle arguments2 = getArguments();
        this.ivramyku = arguments2 != null ? arguments2.getString("type") : null;
        imynwpfb.vmkneqpo(((ivrmhwsb) ((BaseDialogFragment) this).mBinding).rayksgxt, "voiceroom_lucky_bag.svga");
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(this.ivramyku, "1");
        cmnpsoju cmnpsojuVar = this.ikhwpfjl;
        if (zVmkneqpo) {
            ((LuckBagResultViewModel) cmnpsojuVar.getValue()).cmdkheqj(this.rayksgxt);
        } else if (cdhnwfbx.vmkneqpo(this.ivramyku, "2")) {
            ((LuckBagResultViewModel) cmnpsojuVar.getValue()).irdyhqob(this.rayksgxt);
        }
        ((ivrmhwsb) ((BaseDialogFragment) this).mBinding).ameqpsol.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((ivrmhwsb) ((BaseDialogFragment) this).mBinding).ameqpsol.setAdapter(mdkepoxu());
        mdkepoxu().ivramyku(((ivrmhwsb) ((BaseDialogFragment) this).mBinding).ameqpsol);
        ((LuckBagResultViewModel) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<mynwsgxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.LuckBagResultDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(mynwsgxu mynwsgxuVar) throws NullPointerException {
                mynwsgxu mynwsgxuVar2 = mynwsgxuVar;
                if (mynwsgxuVar2 != null) {
                    LuckBagResultDialog luckBagResultDialog = LuckBagResultDialog.this;
                    float f = 77;
                    myweqsfj.cmdkheqj(((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).cmnpsoju, StringExtKt.vrmdykex(mynwsgxuVar2.vmkneqpo()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    ((ivrmhwsb) ((BaseDialogFragment) luckBagResultDialog).mBinding).adhwqgfj.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_lucky_bag_result_name_format), Arrays.copyOf(new Object[]{mynwsgxuVar2.ameqpsol()}, 1)));
                    LuckBagResultDialog.iadhwegf(luckBagResultDialog, mynwsgxuVar2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_luck_bag_result, (ViewGroup) null, false);
        int i = R.id.iv_luck_bag_result;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_luck_bag_result, constraintLayoutInflate) != null) {
            i = R.id.iv_luck_bag_result_avatar;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_luck_bag_result_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.rv_lucky_bag_result_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_lucky_bag_result_list, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.svga_lucky_bag_result;
                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag_result, constraintLayoutInflate);
                    if (sVGAImageView2Icdkqoxt != null) {
                        i = R.id.tv_lucky_bag_result_des;
                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_result_des, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt != null) {
                            i = R.id.tv_lucky_bag_result_name;
                            MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_result_name, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt2 != null) {
                                i = R.id.view_luck_bag_result_bottom;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_luck_bag_result_bottom, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    return new ivrmhwsb(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, sVGAImageView2Icdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, viewIcdkqoxt);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final LuckBagResultAdapter mdkepoxu() {
        return (LuckBagResultAdapter) this.adhwqgfj.getValue();
    }
}