package com.voiceroom.ui.fragment.pk;

import com.bufallobill.pikatburungributmerdu.R;

import amdyhsgb.ikhwpfjl;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.micseat.VoiceRoomPkMicSeatAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.widgets.MicRecyclerView;
import com.voiceroom.widgets.VoiceRoomBaseMicAvatar;
import com.voiceroom.widgets.diff.MicDiff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.rdknofjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom, micseat
 */

public final class VoiceRoomPkMicSeatFragment extends BaseFragment<rdknofjb> {
    public SeatsType rmdnweqx;
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomPkMicSeatAdapter irdyhqob = new VoiceRoomPkMicSeatAdapter();
    public final LinkedHashMap<String, Integer> cmdkheqj = new LinkedHashMap<>();

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final void ircdkpjt(VoiceRoomPkMicSeatFragment voiceRoomPkMicSeatFragment, String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !VoiceRoomPkMicLayoutFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || voiceRoomPkMicSeatFragment.rmdnweqx == seatsTypeVmkneqpo) {
            return;
        }
        voiceRoomPkMicSeatFragment.rmdnweqx = seatsTypeVmkneqpo;
        rdknofjb rdknofjbVarVrahqpbl = voiceRoomPkMicSeatFragment.vrahqpbl();
        Context contextRequireContext = voiceRoomPkMicSeatFragment.requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        rdknofjbVarVrahqpbl.cmnpsoju.setLayoutManager(seatsTypeVmkneqpo.ikhwpfjl.invoke(contextRequireContext));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_pk_mic_seat, (ViewGroup) null, false);
        MicRecyclerView micRecyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_mic, frameLayoutInflate);
        if (micRecyclerViewIcdkqoxt != null) {
            return new rdknofjb(frameLayoutInflate, micRecyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.rv_mic)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        rayknepf.vmkneqpo.vrdkhpbx(((VoiceRoomViewModel) this.vrmdykex.getValue()).myweqsfj.cmnpsoju(new adhwqgfj(this)), this.ivramyku);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        VoiceRoomPkMicSeatAdapter voiceRoomPkMicSeatAdapter = this.irdyhqob;
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatAdapter).irdyhqob = null;
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatAdapter).neqsfblt.clear();
        vrahqpbl().cmnpsoju.setAdapter((RecyclerView.Adapter) null);
        vrahqpbl().cmnpsoju.setLayoutManager((RecyclerView.LayoutManager) null);
        this.cmdkheqj.clear();
        this.rmdnweqx = null;
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomPkMicSeatFragment.ircdkpjt(VoiceRoomPkMicSeatFragment.this, voiceRoomInfoBean.rcmdsgjl());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r2) {
                VoiceRoomPkMicSeatFragment.ircdkpjt(VoiceRoomPkMicSeatFragment.this, r2.ivramyku());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        cmnpsoju cmnpsojuVar = this.ikhwpfjl;
        ((VoiceRoomMicViewModel) cmnpsojuVar.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment.setLiveDataObserve.3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:103:0x015f  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                VoiceRoomInfoBean.User userIvramyku;
                VoiceRoomInfoBean.User userIvramyku2;
                VoiceRoomInfoBean.User userIvramyku3;
                VoiceRoomInfoBean.User userIvramyku4;
                VoiceRoomInfoBean.User userIvramyku5;
                VoiceRoomInfoBean.User userIvramyku6;
                VoiceRoomInfoBean.User userIvramyku7;
                VoiceRoomInfoBean.User userIvramyku8;
                VoiceRoomInfoBean.User userIvramyku9;
                VoiceRoomInfoBean.User userIvramyku10;
                List<? extends VoiceRoomInfoBean.MicInfo> list2 = list;
                cdhnwfbx.ivramyku(list2, "list");
                VoiceRoomPkMicSeatFragment voiceRoomPkMicSeatFragment = VoiceRoomPkMicSeatFragment.this;
                voiceRoomPkMicSeatFragment.getClass();
                ArrayList arrayList = new ArrayList();
                VoiceRoomPkMicSeatAdapter voiceRoomPkMicSeatAdapter = voiceRoomPkMicSeatFragment.irdyhqob;
                arrayList.addAll(((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatAdapter).neqsfblt);
                ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatAdapter).neqsfblt.clear();
                ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatAdapter).neqsfblt.addAll((Collection) list2);
                int iMax = Math.max(list2.size(), arrayList.size());
                int i = 0;
                int i2 = 0;
                while (true) {
                    String strCmdkheqj = null;
                    if (i2 >= iMax) {
                        break;
                    }
                    VoiceRoomInfoBean.MicInfo micInfo = i2 < arrayList.size() ? (VoiceRoomInfoBean.MicInfo) arrayList.get(i2) : null;
                    VoiceRoomInfoBean.MicInfo micInfo2 = i2 < list2.size() ? (VoiceRoomInfoBean.MicInfo) list2.get(i2) : null;
                    if (!cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku10 = micInfo.ivramyku()) == null) ? null : userIvramyku10.getId(), (micInfo2 == null || (userIvramyku9 = micInfo2.ivramyku()) == null) ? null : userIvramyku9.getId())) {
                        voiceRoomPkMicSeatAdapter.notifyItemChanged(i2);
                    } else if (cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                        if (!cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku8 = micInfo.ivramyku()) == null) ? null : userIvramyku8.getAvatar(), (micInfo2 == null || (userIvramyku7 = micInfo2.ivramyku()) == null) ? null : userIvramyku7.getAvatar())) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.rayksgxt);
                        }
                        if (!cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku6 = micInfo.ivramyku()) == null) ? null : userIvramyku6.rayksgxt(), (micInfo2 == null || (userIvramyku5 = micInfo2.ivramyku()) == null) ? null : userIvramyku5.rayksgxt())) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.ivramyku);
                        }
                        if (!cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku4 = micInfo.ivramyku()) == null) ? null : userIvramyku4.irdyhqob(), (micInfo2 == null || (userIvramyku3 = micInfo2.ivramyku()) == null) ? null : userIvramyku3.irdyhqob())) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.adhwqgfj);
                        }
                        if (!cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.rayksgxt() : null, micInfo2 != null ? micInfo2.rayksgxt() : null)) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.ikhwpfjl);
                        }
                        if (!cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.vrmdykex);
                        }
                        String strCmdkheqj2 = (micInfo == null || (userIvramyku2 = micInfo.ivramyku()) == null) ? null : userIvramyku2.cmdkheqj();
                        if (micInfo2 != null && (userIvramyku = micInfo2.ivramyku()) != null) {
                            strCmdkheqj = userIvramyku.cmdkheqj();
                        }
                        if (!cdhnwfbx.vmkneqpo(strCmdkheqj2, strCmdkheqj)) {
                            voiceRoomPkMicSeatAdapter.notifyItemChanged(i2, MicDiff.irdyhqob);
                        }
                    } else {
                        voiceRoomPkMicSeatAdapter.notifyItemChanged(i2);
                    }
                    i2++;
                }
                LinkedHashMap<String, Integer> linkedHashMap = voiceRoomPkMicSeatFragment.cmdkheqj;
                linkedHashMap.clear();
                for (Object obj : (Iterable) list2) {
                    int i3 = i + 1;
                    if (i < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomInfoBean.User userIvramyku11 = ((VoiceRoomInfoBean.MicInfo) obj).ivramyku();
                    if (userIvramyku11 != null) {
                        linkedHashMap.put(String.valueOf(userIvramyku11.rmykpgbt()), Integer.valueOf(i));
                    }
                    i = i3;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) cmnpsojuVar.getValue()).cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<HashMap<String, Float>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HashMap<String, Float> map) {
                Integer num;
                HashMap<String, Float> map2 = map;
                cdhnwfbx.ivramyku(map2, "map");
                for (Map.Entry entry : map2.entrySet()) {
                    VoiceRoomPkMicSeatFragment voiceRoomPkMicSeatFragment = VoiceRoomPkMicSeatFragment.this;
                    if (voiceRoomPkMicSeatFragment.cmdkheqj.containsKey(entry.getKey()) && (num = (Integer) voiceRoomPkMicSeatFragment.cmdkheqj.get(entry.getKey())) != null) {
                        rdknofjb rdknofjbVarVrahqpbl = voiceRoomPkMicSeatFragment.vrahqpbl();
                        int iIntValue = num.intValue();
                        MicRecyclerView micRecyclerView = rdknofjbVarVrahqpbl.cmnpsoju;
                        voiceRoomPkMicSeatFragment.irdyhqob.getClass();
                        ivykpsjb.cmnpsoju cmnpsojuVarFindViewHolderForLayoutPosition = micRecyclerView.findViewHolderForLayoutPosition(iIntValue);
                        View viewCmnpsoju = cmnpsojuVarFindViewHolderForLayoutPosition == null ? null : cmnpsojuVarFindViewHolderForLayoutPosition.cmnpsoju(R.id.vr_voice_room_item_mic_avatar);
                        if (viewCmnpsoju instanceof VoiceRoomBaseMicAvatar) {
                            ((VoiceRoomBaseMicAvatar) viewCmnpsoju).setMicSoundLevel(((Number) entry.getValue()).floatValue());
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = vrahqpbl().cmnpsoju.getLocationChangeCallback().subscribe((ikhwpfjl<? super ArrayList<int[]>>) new com.beauty.manager.ameqpsol(17, new irckwqgf.rmykpgbt<ArrayList<int[]>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicSeatFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<int[]> arrayList) {
                ArrayList<int[]> micLocationInts = arrayList;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                VoiceRoomPkMicSeatFragment voiceRoomPkMicSeatFragment = this.rayksgxt;
                Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkMicSeatFragment.irdyhqob).neqsfblt;
                cdhnwfbx.ivramyku(iterable, "pkMicSeatAdapter.data");
                int i = 0;
                for (Object obj : iterable) {
                    int i2 = i + 1;
                    if (i < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj;
                    int i3 = micInfo != null ? micInfo.rayksgxt : -1;
                    cdhnwfbx.ivramyku(micLocationInts, "micLocationInts");
                    int[] iArr = (int[]) kotlin.collections.neqsfblt.ivhgbltu(micLocationInts, i);
                    if (iArr != null) {
                        linkedHashMap.put(Integer.valueOf(i3), iArr);
                    }
                    i = i2;
                }
                if (voiceRoomPkMicSeatFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) >= 0) {
                    ((VoiceRoomMicViewModel) voiceRoomPkMicSeatFragment.ikhwpfjl.getValue()).cmdkheqj(linkedHashMap);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "override fun initListene…ta, this)\n        }\n    }");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, this.ivramyku);
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new adhwqgfj(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().cmnpsoju.setAdapter(this.irdyhqob);
    }
}