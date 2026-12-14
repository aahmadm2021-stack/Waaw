package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.voiceroom.ui.adapter.VoiceRoomMIcAdapter;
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
import kotlin.jvm.internal.Lambda;
import rykwsojt.dykhepgf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public class VoiceRoomMicFragment extends BaseFragment<dykhepgf> {
    public SeatsType ikhwpfjl;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju irdyhqob = new cmnpsoju(this);
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ? extends ivykpsjb.cmnpsoju>>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$voiceRoomMIcAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ? extends ivykpsjb.cmnpsoju> invoke() {
            com.chad.library.adapter.base.vmkneqpo vmkneqpoVarVayhefxu = this.rayksgxt.vayhefxu();
            return vmkneqpoVarVayhefxu == null ? new VoiceRoomMIcAdapter() : vmkneqpoVarVayhefxu;
        }
    });
    public final LinkedHashMap<String, Integer> rmdnweqx = new LinkedHashMap<>();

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
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_mic_fragment, (ViewGroup) null, false);
        MicRecyclerView micRecyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_mic, constraintLayoutInflate);
        if (micRecyclerViewIcdkqoxt != null) {
            return new dykhepgf(constraintLayoutInflate, micRecyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_voice_room_mic)));
    }

    public void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !VoiceRoomMicFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || this.ikhwpfjl == seatsTypeVmkneqpo) {
            return;
        }
        this.ikhwpfjl = seatsTypeVmkneqpo;
        dykhepgf dykhepgfVarVrahqpbl = vrahqpbl();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        dykhepgfVarVrahqpbl.cmnpsoju.setLayoutManager(seatsTypeVmkneqpo.ikhwpfjl.invoke(contextRequireContext));
    }

    public final VoiceRoomMicViewModel irmysgfb() {
        return (VoiceRoomMicViewModel) this.irdyhqob.getValue();
    }

    public final void onDestroy() {
        super.onDestroy();
        vakesoft().irdyhqob = null;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vakesoft().irdyhqob = null;
        vrahqpbl().cmnpsoju.setAdapter((RecyclerView.Adapter) null);
        vrahqpbl().cmnpsoju.setLayoutManager((RecyclerView.LayoutManager) null);
        super.onDestroyView();
    }

    public final com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ?> vakesoft() {
        return (com.chad.library.adapter.base.vmkneqpo) this.cmdkheqj.getValue();
    }

    public com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ?> vayhefxu() {
        return null;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                String strNeqsfblt = voiceRoomInfoBean2.neqsfblt();
                VoiceRoomMicFragment voiceRoomMicFragment = this.rayksgxt;
                VoiceRoomMIcAdapter voiceRoomMIcAdapterVakesoft = voiceRoomMicFragment.vakesoft();
                VoiceRoomMIcAdapter voiceRoomMIcAdapter = voiceRoomMIcAdapterVakesoft instanceof VoiceRoomMIcAdapter ? voiceRoomMIcAdapterVakesoft : null;
                if (voiceRoomMIcAdapter != null) {
                    voiceRoomMIcAdapter.iramdesf = strNeqsfblt;
                    voiceRoomMIcAdapter.notifyDataSetChanged();
                }
                voiceRoomMicFragment.ircdkpjt(voiceRoomInfoBean2.rcmdsgjl());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:121:0x01bf  */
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
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list2, "list");
                VoiceRoomMicFragment voiceRoomMicFragment = this.rayksgxt;
                voiceRoomMicFragment.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(voiceRoomMicFragment.vakesoft().neqsfblt);
                voiceRoomMicFragment.vakesoft().neqsfblt.clear();
                voiceRoomMicFragment.vakesoft().neqsfblt.addAll((Collection) list2);
                int iMax = Math.max(list2.size(), arrayList.size());
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= iMax) {
                        break;
                    }
                    VoiceRoomInfoBean.MicInfo micInfo = i2 < arrayList.size() ? (VoiceRoomInfoBean.MicInfo) arrayList.get(i2) : null;
                    VoiceRoomInfoBean.MicInfo micInfo2 = i2 < list2.size() ? (VoiceRoomInfoBean.MicInfo) list2.get(i2) : null;
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku10 = micInfo.ivramyku()) == null) ? null : userIvramyku10.getId(), (micInfo2 == null || (userIvramyku9 = micInfo2.ivramyku()) == null) ? null : userIvramyku9.getId())) {
                        voiceRoomMicFragment.vakesoft().notifyItemChanged(i2);
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.cmnpsoju() : null, micInfo2 != null ? micInfo2.cmnpsoju() : null)) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.ihpsofjb);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku8 = micInfo.ivramyku()) == null) ? null : userIvramyku8.getAvatar(), (micInfo2 == null || (userIvramyku7 = micInfo2.ivramyku()) == null) ? null : userIvramyku7.getAvatar())) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.rayksgxt);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku6 = micInfo.ivramyku()) == null) ? null : userIvramyku6.rayksgxt(), (micInfo2 == null || (userIvramyku5 = micInfo2.ivramyku()) == null) ? null : userIvramyku5.rayksgxt())) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.ivramyku);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku4 = micInfo.ivramyku()) == null) ? null : userIvramyku4.irdyhqob(), (micInfo2 == null || (userIvramyku3 = micInfo2.ivramyku()) == null) ? null : userIvramyku3.irdyhqob())) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.adhwqgfj);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.rayksgxt() : null, micInfo2 != null ? micInfo2.rayksgxt() : null)) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.ikhwpfjl);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.vrmdykex);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo((micInfo == null || (userIvramyku2 = micInfo.ivramyku()) == null) ? null : userIvramyku2.cmdkheqj(), (micInfo2 == null || (userIvramyku = micInfo2.ivramyku()) == null) ? null : userIvramyku.cmdkheqj())) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.irdyhqob);
                        }
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInfo != null ? micInfo.cmnpsoju() : null, micInfo2 != null ? micInfo2.cmnpsoju() : null)) {
                            voiceRoomMicFragment.vakesoft().notifyItemChanged(i2, MicDiff.cmdkheqj);
                        }
                    } else {
                        voiceRoomMicFragment.vakesoft().notifyItemChanged(i2);
                    }
                    i2++;
                }
                LinkedHashMap<String, Integer> linkedHashMap = voiceRoomMicFragment.rmdnweqx;
                linkedHashMap.clear();
                for (Object obj : (Iterable) list2) {
                    int i3 = i + 1;
                    if (i < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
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
        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r2) {
                this.rayksgxt.ircdkpjt(r2.ivramyku());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<vhwegflt.rayksgxt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.rayksgxt.vmkneqpo vmkneqpoVar) {
                VoiceRoomMicFragment voiceRoomMicFragment = this.rayksgxt;
                String strVmkneqpo = vmkneqpoVar.vmkneqpo();
                VoiceRoomMIcAdapter voiceRoomMIcAdapterVakesoft = voiceRoomMicFragment.vakesoft();
                VoiceRoomMIcAdapter voiceRoomMIcAdapter = voiceRoomMIcAdapterVakesoft instanceof VoiceRoomMIcAdapter ? voiceRoomMIcAdapterVakesoft : null;
                if (voiceRoomMIcAdapter != null) {
                    voiceRoomMIcAdapter.iramdesf = strVmkneqpo;
                    voiceRoomMIcAdapter.notifyDataSetChanged();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().irdyhqob = new cdhnwfbx(this);
        irmysgfb().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<HashMap<String, Float>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HashMap<String, Float> map) {
                Integer num;
                HashMap<String, Float> map2 = map;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(map2, "map");
                for (Map.Entry entry : map2.entrySet()) {
                    VoiceRoomMicFragment voiceRoomMicFragment = this.rayksgxt;
                    if (voiceRoomMicFragment.rmdnweqx.containsKey(entry.getKey()) && (num = (Integer) voiceRoomMicFragment.rmdnweqx.get(entry.getKey())) != null) {
                        com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ?> vmkneqpoVarVakesoft = voiceRoomMicFragment.vakesoft();
                        dykhepgf dykhepgfVarVrahqpbl = voiceRoomMicFragment.vrahqpbl();
                        int iIntValue = num.intValue();
                        MicRecyclerView micRecyclerView = dykhepgfVarVrahqpbl.cmnpsoju;
                        vmkneqpoVarVakesoft.getClass();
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
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = vrahqpbl().cmnpsoju.getLocationChangeCallback().subscribe(new vrmdykex(2, new irckwqgf.rmykpgbt<ArrayList<int[]>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomMicFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<int[]> arrayList) {
                ArrayList<int[]> micLocationInts = arrayList;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                VoiceRoomMicFragment voiceRoomMicFragment = this.rayksgxt;
                Iterable iterable = voiceRoomMicFragment.vakesoft().neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomMIcAdapter.data");
                int i = 0;
                for (Object obj : iterable) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) obj;
                    int i3 = micInfo != null ? micInfo.rayksgxt : -1;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(micLocationInts, "micLocationInts");
                    int[] iArr = (int[]) kotlin.collections.neqsfblt.ivhgbltu(micLocationInts, i);
                    if (iArr != null) {
                        linkedHashMap.put(Integer.valueOf(i3), iArr);
                    }
                    i = i2;
                }
                if (voiceRoomMicFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) >= 0) {
                    voiceRoomMicFragment.irmysgfb().cmdkheqj(linkedHashMap);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "override fun initListene…ompositeDisposable)\n    }");
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, vmkneqpoVar);
        rayknepf.vmkneqpo.vrdkhpbx(((VoiceRoomViewModel) viewModelLazy.getValue()).myweqsfj.cmnpsoju(new cdhnwfbx(this)), vmkneqpoVar);
    }

    @Override // com.voiceroom.base.BaseFragment
    public void vknwsglu() {
        vrahqpbl().cmnpsoju.setAdapter(vakesoft());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}