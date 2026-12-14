package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.idynwqps;
import com.example.common.utils.ikhwpfjl;
import com.example.common.widget.BlurView2;
import com.net.retrofit.bean.SendLuckyBagPageInfo;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.lucky_bag.SendLuckyBagGiftNumAdapter;
import com.voiceroom.ui.adapter.lucky_bag.SendLuckyBagSelectGiftAdapter;
import com.voiceroom.ui.adapter.lucky_bag.SendLuckyBagSelectNumAdapter;
import com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel;
import dkwegfbl.vmkneqpo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.irahqgxt;

public final class SendLuckyBagGiftFragment extends BaseFragment<irahqgxt> {
    public int vrmdykex;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final SendLuckyBagSelectGiftAdapter irdyhqob = new SendLuckyBagSelectGiftAdapter();
    public final SendLuckyBagSelectNumAdapter cmdkheqj = new SendLuckyBagSelectNumAdapter(false, 1, null);
    public final SendLuckyBagSelectNumAdapter rmdnweqx = new SendLuckyBagSelectNumAdapter(true);

    public static final class ameqpsol implements rayksgxt<SendLuckyBagDialogViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SendLuckyBagDialogViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_send_lucky_bag_gift, (ViewGroup) null, false);
        int i = R.id.rb_bag_type_in_room;
        RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_type_in_room, constraintLayoutInflate);
        if (radioButtonIcdkqoxt != null) {
            i = R.id.rb_bag_type_on_mic;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_bag_type_on_mic, constraintLayoutInflate) != null) {
                i = R.id.rg_bag_type;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_bag_type, constraintLayoutInflate) != null) {
                    i = R.id.rv_number_of_bag;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_number_of_bag, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.rv_number_of_gift;
                        RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_number_of_gift, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt2 != null) {
                            i = R.id.rv_start_countdown;
                            RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_start_countdown, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt3 != null) {
                                i = R.id.title_voiceroom_bag_total_prices;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_voiceroom_bag_total_prices, constraintLayoutInflate) != null) {
                                    i = R.id.title_voiceroom_room_send_lucky_bag;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_voiceroom_room_send_lucky_bag, constraintLayoutInflate) != null) {
                                        i = R.id.title_voiceroom_send_lucky_bag_who_can_open;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_voiceroom_send_lucky_bag_who_can_open, constraintLayoutInflate) != null) {
                                            i = R.id.tv_select_gift_count;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_select_gift_count, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_send_lucky_bag;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_lucky_bag, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_start_countdown;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_start_countdown, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.tv_title_num_of_gift;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title_num_of_gift, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_total_prices;
                                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_total_prices, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt4 != null) {
                                                                return new irahqgxt(constraintLayoutInflate, radioButtonIcdkqoxt, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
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

    public final SendLuckyBagDialogViewModel ircdkpjt() {
        return (SendLuckyBagDialogViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        SendLuckyBagDialogViewModel sendLuckyBagDialogViewModelIrcdkpjt = ircdkpjt();
        sendLuckyBagDialogViewModelIrcdkpjt.rmdnweqx.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends String>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends String> list) throws NullPointerException {
                List<? extends String> list2 = list;
                if (list2 != null) {
                    SendLuckyBagGiftFragment sendLuckyBagGiftFragment = SendLuckyBagGiftFragment.this;
                    sendLuckyBagGiftFragment.ircdkpjt().rmdnweqx.ihpsofjb((Object) null);
                    sendLuckyBagGiftFragment.vrahqpbl().adhwqgfj.setSelected(true);
                    ConstraintLayout constraintLayoutInflate = LayoutInflater.from(sendLuckyBagGiftFragment.requireContext()).inflate(R.layout.voiceroom_pop_send_lucky_bag_select_gift_num, (ViewGroup) null, false);
                    int i = R.id.bg_blur_view;
                    BlurView2 blurView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
                    if (blurView2Icdkqoxt != null) {
                        i = R.id.rv_gift_num;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_gift_num, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            ConstraintLayout constraintLayout = sendLuckyBagGiftFragment.vrahqpbl().vmkneqpo;
                            cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
                            com.example.common.utils.ameqpsol.vmkneqpo(blurView2Icdkqoxt, constraintLayout);
                            PopupWindow popupWindow = new PopupWindow(constraintLayoutInflate, -2, -2, true);
                            recyclerViewIcdkqoxt.setLayoutManager(new LinearLayoutManager(sendLuckyBagGiftFragment.requireContext()));
                            SendLuckyBagGiftNumAdapter sendLuckyBagGiftNumAdapter = new SendLuckyBagGiftNumAdapter();
                            sendLuckyBagGiftNumAdapter.vmnepjlt(list2);
                            ((com.chad.library.adapter.base.vmkneqpo) sendLuckyBagGiftNumAdapter).irdyhqob = new idynwqps(sendLuckyBagGiftFragment, 4, list2, popupWindow);
                            recyclerViewIcdkqoxt.setAdapter(sendLuckyBagGiftNumAdapter);
                            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(sendLuckyBagGiftFragment, 3));
                            if (sendLuckyBagGiftFragment.getResources().getConfiguration().getLayoutDirection() == 1) {
                                irahqgxt irahqgxtVarVrahqpbl = sendLuckyBagGiftFragment.vrahqpbl();
                                irahqgxtVarVrahqpbl.adhwqgfj.post(new com.netease.nimlib.net.trace.vmkneqpo(22, sendLuckyBagGiftFragment, popupWindow));
                            } else {
                                irahqgxt irahqgxtVarVrahqpbl2 = sendLuckyBagGiftFragment.vrahqpbl();
                                popupWindow.showAsDropDown(irahqgxtVarVrahqpbl2.adhwqgfj, 0, ikhwpfjl.vmkneqpo(2.0f));
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<SendLuckyBagPageInfo.GiftLuckyBagInfoVO, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SendLuckyBagPageInfo.GiftLuckyBagInfoVO giftLuckyBagInfoVO) {
                String str;
                SendLuckyBagPageInfo.GiftLuckyBagInfoVO giftLuckyBagInfoVO2 = giftLuckyBagInfoVO;
                List startCountdown = giftLuckyBagInfoVO2.getStartCountdown();
                if (startCountdown == null) {
                    startCountdown = EmptyList.rayksgxt;
                }
                SendLuckyBagGiftFragment sendLuckyBagGiftFragment = SendLuckyBagGiftFragment.this;
                SendLuckyBagSelectNumAdapter sendLuckyBagSelectNumAdapter = sendLuckyBagGiftFragment.rmdnweqx;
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
                sendLuckyBagGiftFragment.vrahqpbl().vrmdykex.setVisibility(startCountdown.isEmpty() ? 8 : 0);
                sendLuckyBagGiftFragment.vrahqpbl().ivramyku.setVisibility(sendLuckyBagGiftFragment.vrahqpbl().vrmdykex.getVisibility());
                sendLuckyBagGiftFragment.vrmdykex = 0;
                irahqgxt irahqgxtVarVrahqpbl = sendLuckyBagGiftFragment.vrahqpbl();
                List giftNumList = giftLuckyBagInfoVO2.getGiftNumList();
                if (giftNumList == null || (str = (String) kotlin.collections.neqsfblt.ivhgbltu(giftNumList, sendLuckyBagGiftFragment.vrmdykex)) == null) {
                    str = "1";
                }
                irahqgxtVarVrahqpbl.adhwqgfj.setText(str);
                List luckyBagNumList = giftLuckyBagInfoVO2.getLuckyBagNumList();
                SendLuckyBagSelectNumAdapter sendLuckyBagSelectNumAdapter2 = sendLuckyBagGiftFragment.cmdkheqj;
                sendLuckyBagSelectNumAdapter2.vmnepjlt(luckyBagNumList);
                List luckyBagGiftVOList = giftLuckyBagInfoVO2.getLuckyBagGiftVOList();
                SendLuckyBagSelectGiftAdapter sendLuckyBagSelectGiftAdapter = sendLuckyBagGiftFragment.irdyhqob;
                sendLuckyBagSelectGiftAdapter.vmnepjlt(luckyBagGiftVOList);
                int i3 = sendLuckyBagSelectNumAdapter2.idynwqps;
                sendLuckyBagSelectNumAdapter2.idynwqps = 0;
                sendLuckyBagSelectNumAdapter2.notifyItemChanged(i3);
                sendLuckyBagSelectNumAdapter2.notifyItemChanged(0);
                sendLuckyBagGiftFragment.vrahqpbl().irdyhqob.setText(sendLuckyBagGiftFragment.ircdkpjt().rmdnweqx(sendLuckyBagSelectGiftAdapter.idynwqps, sendLuckyBagGiftFragment.vrmdykex));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SendLuckyBagDialogViewModel sendLuckyBagDialogViewModelIrcdkpjt = this.rayksgxt.ircdkpjt();
                SendLuckyBagPageInfo.GiftLuckyBagInfoVO giftLuckyBagInfoVO = (SendLuckyBagPageInfo.GiftLuckyBagInfoVO) sendLuckyBagDialogViewModelIrcdkpjt.adhwqgfj.rayksgxt();
                List giftNumList = giftLuckyBagInfoVO != null ? giftLuckyBagInfoVO.getGiftNumList() : null;
                Collection collection = (Collection) giftNumList;
                if (collection != null && !collection.isEmpty()) {
                    sendLuckyBagDialogViewModelIrcdkpjt.rmdnweqx.ihpsofjb(giftNumList);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        this.irdyhqob.iramdesf = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment$initListener$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                SendLuckyBagGiftFragment sendLuckyBagGiftFragment = this.rayksgxt;
                irahqgxt irahqgxtVarVrahqpbl = sendLuckyBagGiftFragment.vrahqpbl();
                irahqgxtVarVrahqpbl.irdyhqob.setText(sendLuckyBagGiftFragment.ircdkpjt().rmdnweqx(sendLuckyBagGiftFragment.irdyhqob.idynwqps, sendLuckyBagGiftFragment.vrmdykex));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        vrahqpbl().adhwqgfj.addTextChangedListener(new vmkneqpo());
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagGiftFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SendLuckyBagGiftFragment sendLuckyBagGiftFragment = this.rayksgxt;
                sendLuckyBagGiftFragment.ircdkpjt().rmykpgbt(sendLuckyBagGiftFragment.irdyhqob.idynwqps, sendLuckyBagGiftFragment.vrmdykex, sendLuckyBagGiftFragment.cmdkheqj.idynwqps, sendLuckyBagGiftFragment.rmdnweqx.idynwqps, sendLuckyBagGiftFragment.vrahqpbl().cmnpsoju.isChecked());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().rayksgxt;
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        recyclerView.setAdapter(this.irdyhqob);
        RecyclerView recyclerView2 = vrahqpbl().ameqpsol;
        recyclerView2.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView2.setLayoutManager(new GridLayoutManager(requireContext(), 5));
        recyclerView2.setAdapter(this.cmdkheqj);
        RecyclerView recyclerView3 = vrahqpbl().ivramyku;
        recyclerView3.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView3.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        recyclerView3.setAdapter(this.rmdnweqx);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            SendLuckyBagGiftFragment sendLuckyBagGiftFragment = SendLuckyBagGiftFragment.this;
            irahqgxt irahqgxtVarVrahqpbl = sendLuckyBagGiftFragment.vrahqpbl();
            irahqgxtVarVrahqpbl.irdyhqob.setText(sendLuckyBagGiftFragment.ircdkpjt().rmdnweqx(sendLuckyBagGiftFragment.irdyhqob.idynwqps, sendLuckyBagGiftFragment.vrmdykex));
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}