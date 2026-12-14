package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.voiceroom.ui.viewmodel.VoiceRoomTransferOfGoldCoinsViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cmywepol;
import rcmqpgjt.imynwpfb;
import rykwsojt.iamdwpsu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTransferOfGoldCoinsDialog extends BaseDialogFragment<iamdwpsu> implements View.OnClickListener {
    public com.example.common.basemvp.dialog.vrmdykex adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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

    public VoiceRoomTransferOfGoldCoinsDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomTransferOfGoldCoinsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
    }

    public final void bindData() {
        iadhwegf();
        icdyhqxu.vmkneqpo vmkneqpoVar = ((BaseDialogFragment) this).mBinding;
        com.voiceroom.utils.cmnpsoju.vmkneqpo(((iamdwpsu) vmkneqpoVar).ameqpsol, ((iamdwpsu) vmkneqpoVar).cmdkheqj, R.color.color_voice_cacaca, R.color.color_voice_9610ff);
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).cmdkheqj.setOnClickListener(this);
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(this);
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(this);
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).vrmdykex.setOnClickListener(this);
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).cmnpsoju.addTextChangedListener(new vmkneqpo());
        mdkepoxu().ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<cmywepol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmywepol cmywepolVar) {
                cmywepol cmywepolVar2 = cmywepolVar;
                VoiceRoomTransferOfGoldCoinsDialog voiceRoomTransferOfGoldCoinsDialog = VoiceRoomTransferOfGoldCoinsDialog.this;
                if (cmywepolVar2 == null) {
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).ameqpsol.setText("");
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).irdyhqob.setVisibility(4);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rayksgxt.setVisibility(4);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rmdnweqx.setVisibility(4);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).adhwqgfj.setVisibility(0);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).ivramyku.setVisibility(4);
                } else {
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).ameqpsol.setText("");
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).irdyhqob.setVisibility(0);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rayksgxt.setVisibility(0);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rmdnweqx.setVisibility(0);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).adhwqgfj.setVisibility(8);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).ivramyku.setVisibility(0);
                    ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).irdyhqob.setText(cmywepolVar2.ikhwpfjl());
                    ImageView imageView = ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rayksgxt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.imgVoiceRoomTransferOfGoldCoinsAvatar");
                    float f = 32;
                    com.example.common.utils.myweqsfj.cmdkheqj(imageView, cmywepolVar2.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    TextView textView = ((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).rmdnweqx;
                    String string = voiceRoomTransferOfGoldCoinsDialog.getString(R.string.text_id_format);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.text_id_format)");
                    acdywgoj.rayksgxt.neqsfblt(new Object[]{cmywepolVar2.irdyhqob()}, 1, string, textView);
                }
                voiceRoomTransferOfGoldCoinsDialog.iadhwegf();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                FragmentActivity fragmentActivityRequireActivity = VoiceRoomTransferOfGoldCoinsDialog.this.requireActivity();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar.cmnpsoju());
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_transfer_of_gold_coins, viewGroup, false);
        int i = R.id.ed_voice_room_transfer_of_gold_coin_gold;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_transfer_of_gold_coin_gold, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.ed_voice_room_transfer_of_gold_coins_id;
            EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_transfer_of_gold_coins_id, constraintLayoutInflate);
            if (editTextIcdkqoxt2 != null) {
                i = R.id.img_voice_room_transfer_of_gold_coins_avatar;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_transfer_of_gold_coins_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.img_voice_room_transfer_of_gold_coins_del;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_transfer_of_gold_coins_del, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.img_voice_room_transfer_of_gold_coins_no_avatar;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_transfer_of_gold_coins_no_avatar, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.tv_voice_room_transfer_of_gold_coin_cancel;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coin_cancel, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_voice_room_transfer_of_gold_coin_commit;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coin_commit, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_voice_room_transfer_of_gold_coins;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins, constraintLayoutInflate) != null) {
                                        i = R.id.tv_voice_room_transfer_of_gold_coins_id;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins_id, constraintLayoutInflate) != null) {
                                            i = R.id.tv_voice_room_transfer_of_gold_coins_name;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins_name, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                i = R.id.tv_voice_room_transfer_of_gold_coins_search;
                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins_search, constraintLayoutInflate);
                                                if (textViewIcdkqoxt4 != null) {
                                                    i = R.id.tv_voice_room_transfer_of_gold_coins_show_id;
                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins_show_id, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt5 != null) {
                                                        i = R.id.tv_voice_room_transfer_of_gold_coins_tip;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transfer_of_gold_coins_tip, constraintLayoutInflate) != null) {
                                                            return new iamdwpsu(constraintLayoutInflate, editTextIcdkqoxt, editTextIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5);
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

    public final void iadhwegf() {
        ((iamdwpsu) ((BaseDialogFragment) this).mBinding).vrmdykex.setEnabled(mdkepoxu().ivramyku.rayksgxt() != null && ((iamdwpsu) ((BaseDialogFragment) this).mBinding).cmnpsoju.getText().toString().length() > 0);
    }

    public final VoiceRoomTransferOfGoldCoinsViewModel mdkepoxu() {
        return (VoiceRoomTransferOfGoldCoinsViewModel) this.ivramyku.getValue();
    }

    public final void onClick(View v) {
        String string;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id = v.getId();
        if (id == R.id.tv_voice_room_transfer_of_gold_coins_search) {
            mdkepoxu().ivramyku(((iamdwpsu) ((BaseDialogFragment) this).mBinding).ameqpsol.getText().toString());
            return;
        }
        if (id == R.id.img_voice_room_transfer_of_gold_coins_del) {
            mdkepoxu().ivramyku.ihpsofjb((Object) null);
            return;
        }
        if (id == R.id.tv_voice_room_transfer_of_gold_coin_cancel) {
            dismissAllowingStateLoss();
            return;
        }
        if (id != R.id.tv_voice_room_transfer_of_gold_coin_commit || (string = ((iamdwpsu) ((BaseDialogFragment) this).mBinding).cmnpsoju.getText().toString()) == null || string.length() == 0 || mdkepoxu().ivramyku.rayksgxt() == null) {
            return;
        }
        if (this.adhwqgfj == null) {
            FragmentActivity activity = getActivity();
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = activity != null ? new com.example.common.basemvp.dialog.vrmdykex(activity, -1) : null;
            this.adhwqgfj = vrmdykexVar;
            if (vrmdykexVar != null) {
                vrmdykexVar.irdyhqob(getString(R.string.voiceroom_text_transfer_of_gold_coins));
            }
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = this.adhwqgfj;
            if (vrmdykexVar2 != null) {
                vrmdykexVar2.irdyhqob = new com.example.common.basemvp.dialog.vrmdykex.vmkneqpo() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$showTransferOfGoldCoinsDialog$2
                    public final void vmkneqpo(boolean z) {
                        if (z) {
                            final VoiceRoomTransferOfGoldCoinsDialog voiceRoomTransferOfGoldCoinsDialog = this.vmkneqpo;
                            ((VoiceRoomWalletViewModel) voiceRoomTransferOfGoldCoinsDialog.rayksgxt.getValue()).adhwqgfj.ihpsofjb(Boolean.TRUE);
                            voiceRoomTransferOfGoldCoinsDialog.mdkepoxu().adhwqgfj(((iamdwpsu) ((BaseDialogFragment) voiceRoomTransferOfGoldCoinsDialog).mBinding).cmnpsoju.getText().toString(), new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransferOfGoldCoinsDialog$showTransferOfGoldCoinsDialog$2$onClick$1
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                    VoiceRoomTransferOfGoldCoinsDialog voiceRoomTransferOfGoldCoinsDialog2 = voiceRoomTransferOfGoldCoinsDialog;
                                    ViewModelLazy viewModelLazy = voiceRoomTransferOfGoldCoinsDialog2.rayksgxt;
                                    ((VoiceRoomWalletViewModel) viewModelLazy.getValue()).adhwqgfj.ihpsofjb(Boolean.FALSE);
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                                        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_success);
                                        ((VoiceRoomWalletViewModel) viewModelLazy.getValue()).adhwqgfj();
                                        voiceRoomTransferOfGoldCoinsDialog2.dismissAllowingStateLoss();
                                    }
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            });
                        }
                    }
                };
            }
        }
        String string2 = ((iamdwpsu) ((BaseDialogFragment) this).mBinding).cmnpsoju.getText().toString();
        String string3 = getString(R.string.voiceroom_text_transfer_of_gold_coins_user_id_format);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(string3, "getString(R.string.voice…old_coins_user_id_format)");
        cmywepol cmywepolVar = (cmywepol) mdkepoxu().ivramyku.rayksgxt();
        String str = String.format(string3, Arrays.copyOf(new Object[]{cmywepolVar != null ? cmywepolVar.irdyhqob() : null}, 1));
        String string4 = getString(R.string.voiceroom_text_transfer_of_gold_coins_format);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(string4, "getString(R.string.voice…fer_of_gold_coins_format)");
        String str2 = String.format(string4, Arrays.copyOf(new Object[]{string2, str}, 2));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        int iRweobxtu = kotlin.text.rcmdsgjl.rweobxtu(str2, string2, 0, false, 6);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.color_voice_ffb800)), iRweobxtu, string2.length() + iRweobxtu, 33);
        int iRweobxtu2 = kotlin.text.rcmdsgjl.rweobxtu(str2, str, 0, false, 6);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.color_voice_b556ff)), iRweobxtu2, str.length() + iRweobxtu2, 33);
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = this.adhwqgfj;
        if (vrmdykexVar3 != null) {
            ((akeqsjxt.cmdkheqj) ((com.example.common.basemvp.dialog.ivramyku) vrmdykexVar3).adhwqgfj).ikhwpfjl.setText(spannableStringBuilder);
        }
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar4 = this.adhwqgfj;
        if (vrmdykexVar4 != null) {
            vrmdykexVar4.show();
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            VoiceRoomTransferOfGoldCoinsDialog.this.iadhwegf();
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            VoiceRoomTransferOfGoldCoinsDialog.this.iadhwegf();
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}