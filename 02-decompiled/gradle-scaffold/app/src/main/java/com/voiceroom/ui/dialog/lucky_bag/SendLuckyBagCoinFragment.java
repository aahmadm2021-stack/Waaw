package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.SendLuckyBagPageInfo;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.lucky_bag.SendLuckyBagSelectCoinAdapter;
import com.voiceroom.ui.adapter.lucky_bag.SendLuckyBagSelectNumAdapter;
import com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel;
import dkwegfbl.vmkneqpo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.iykheoju;

public final class SendLuckyBagCoinFragment extends BaseFragment<iykheoju> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public final SendLuckyBagSelectCoinAdapter vrmdykex = new SendLuckyBagSelectCoinAdapter();
    public final SendLuckyBagSelectNumAdapter irdyhqob = new SendLuckyBagSelectNumAdapter(false, 1, null);
    public final SendLuckyBagSelectNumAdapter cmdkheqj = new SendLuckyBagSelectNumAdapter(true);

    public static final class cmnpsoju implements rayksgxt<SendLuckyBagDialogViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SendLuckyBagDialogViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SendLuckyBagDialogViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            SendLuckyBagDialogViewModel sendLuckyBagDialogViewModel = this.rayksgxt;
            if (sendLuckyBagDialogViewModel != null) {
                return sendLuckyBagDialogViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SendLuckyBagDialogViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagCoinFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_send_lucky_bag_coin, (ViewGroup) null, false);
        int i = R.id.ll_option;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_option, constraintLayoutInflate) != null) {
            i = R.id.rb_bag_alloc_type_alloc_equal;
            RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_alloc_type_alloc_equal, constraintLayoutInflate);
            if (radioButtonIcdkqoxt != null) {
                i = R.id.rb_bag_alloc_type_alloc_random;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_alloc_type_alloc_random, constraintLayoutInflate) != null) {
                    i = R.id.rb_bag_type_in_room;
                    RadioButton radioButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_type_in_room, constraintLayoutInflate);
                    if (radioButtonIcdkqoxt2 != null) {
                        i = R.id.rb_bag_type_on_mic;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_type_on_mic, constraintLayoutInflate) != null) {
                            i = R.id.rv_number_of_bag;
                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_number_of_bag, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt != null) {
                                i = R.id.rv_number_of_coin;
                                RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_number_of_coin, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt2 != null) {
                                    i = R.id.rv_start_countdown;
                                    RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_start_countdown, constraintLayoutInflate);
                                    if (recyclerViewIcdkqoxt3 != null) {
                                        i = R.id.tv_notification_tip;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_notification_tip, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_send_lucky_bag;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_lucky_bag, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tv_start_countdown;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_start_countdown, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    return new iykheoju(constraintLayoutInflate, radioButtonIcdkqoxt, radioButtonIcdkqoxt2, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagCoinFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SendLuckyBagCoinFragment sendLuckyBagCoinFragment = this.rayksgxt;
                ((SendLuckyBagDialogViewModel) sendLuckyBagCoinFragment.ikhwpfjl.getValue()).ihpsofjb(sendLuckyBagCoinFragment.vrmdykex.iramdesf, sendLuckyBagCoinFragment.vrahqpbl().ameqpsol.isChecked(), sendLuckyBagCoinFragment.vrahqpbl().cmnpsoju.isChecked(), sendLuckyBagCoinFragment.irdyhqob.idynwqps, sendLuckyBagCoinFragment.cmdkheqj.idynwqps);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().ivramyku;
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        recyclerView.setAdapter(this.vrmdykex);
        RecyclerView recyclerView2 = vrahqpbl().rayksgxt;
        recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView2.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        recyclerView2.setAdapter(this.irdyhqob);
        RecyclerView recyclerView3 = vrahqpbl().adhwqgfj;
        recyclerView3.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView3.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        recyclerView3.setAdapter(this.cmdkheqj);
        cmnpsoju cmnpsojuVar = this.ikhwpfjl;
        ((SendLuckyBagDialogViewModel) cmnpsojuVar.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<SendLuckyBagPageInfo.GoldLuckyBagInfo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagCoinFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SendLuckyBagPageInfo.GoldLuckyBagInfo goldLuckyBagInfo) {
                SendLuckyBagPageInfo.GoldLuckyBagInfo goldLuckyBagInfo2 = goldLuckyBagInfo;
                List startCountdown = goldLuckyBagInfo2.getStartCountdown();
                if (startCountdown == null) {
                    startCountdown = EmptyList.rayksgxt;
                }
                SendLuckyBagCoinFragment sendLuckyBagCoinFragment = this.rayksgxt;
                SendLuckyBagSelectNumAdapter sendLuckyBagSelectNumAdapter = sendLuckyBagCoinFragment.cmdkheqj;
                sendLuckyBagSelectNumAdapter.vmnepjlt(startCountdown);
                Iterator it = startCountdown.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    Integer numVrmdykex = kotlin.text.cdhnwfbx.vrmdykex((String) it.next());
                    if (numVrmdykex != null && numVrmdykex.intValue() == 1) {
                        break;
                    }
                    i++;
                }
                if (i < 0) {
                    i = 0;
                }
                int i2 = sendLuckyBagSelectNumAdapter.idynwqps;
                sendLuckyBagSelectNumAdapter.idynwqps = i;
                sendLuckyBagSelectNumAdapter.notifyItemChanged(i2);
                sendLuckyBagSelectNumAdapter.notifyItemChanged(i);
                sendLuckyBagCoinFragment.vrahqpbl().irdyhqob.setVisibility(startCountdown.isEmpty() ? 8 : 0);
                sendLuckyBagCoinFragment.vrahqpbl().adhwqgfj.setVisibility(sendLuckyBagCoinFragment.vrahqpbl().irdyhqob.getVisibility());
                sendLuckyBagCoinFragment.vrmdykex.vmnepjlt(goldLuckyBagInfo2.getLuckyBagGoldVOList());
                sendLuckyBagCoinFragment.irdyhqob.vmnepjlt(goldLuckyBagInfo2.getLuckyBagNumList());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((SendLuckyBagDialogViewModel) cmnpsojuVar.getValue()).vrmdykex.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagCoinFragment$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                SendLuckyBagCoinFragment sendLuckyBagCoinFragment = this.rayksgxt;
                iykheoju iykheojuVarVrahqpbl = sendLuckyBagCoinFragment.vrahqpbl();
                if (str2 == null) {
                    str2 = "";
                }
                iykheojuVarVrahqpbl.ikhwpfjl.setText(sendLuckyBagCoinFragment.getString(R.string.voiceroom_lucky_bag_notification_tip, new Object[]{str2}));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}