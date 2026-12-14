package com.voiceroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.ikhwpfjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.widgets.cp_trajectory_anim.CpTrajectoryTextureView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.cmykqsjt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.vrqpsfbx;

public final class CpLoveTrajectoryFragment extends BaseFragment<vrqpsfbx> {
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final cmnpsoju vrmdykex = new cmnpsoju(this);
    public final LinkedHashMap irdyhqob = new LinkedHashMap();

    public static final class ameqpsol implements rayksgxt<com.voiceroom.ui.viewmodel.cp.vmkneqpo> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.cp.vmkneqpo rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.cp.vmkneqpo, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.cp.vmkneqpo getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.cp.vmkneqpo vmkneqpoVar = this.rayksgxt;
            if (vmkneqpoVar != null) {
                return vmkneqpoVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.cp.vmkneqpo.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.CpLoveTrajectoryFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar2 = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar2.vrmdykex();
                    } else {
                        vmkneqpoVar2.ivramyku(cmnpsojuVar2);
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

    public static final class cmnpsoju implements rayksgxt<VoiceRoomMicViewModel> {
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.CpLoveTrajectoryFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final void ircdkpjt(CpLoveTrajectoryFragment cpLoveTrajectoryFragment, Map map) {
        String strRcmdsgjl;
        String str;
        int[] iArr;
        Iterable<VoiceRoomInfoBean.MicInfo> iterableCmykqsjt;
        VoiceRoomInfoBean.User userIvramyku;
        String id;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
        VoiceRoomInfoBean.MicInfo micInfo;
        VoiceRoomInfoBean.User userIvramyku2;
        VoiceRoomInfoBean.MicInfo micInfo2;
        VoiceRoomInfoBean.User userIvramyku3;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol2;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol3;
        ameqpsol ameqpsolVar = cpLoveTrajectoryFragment.ikhwpfjl;
        VoiceRoomService.cmnpsoju cmnpsojuVar = ((com.voiceroom.ui.viewmodel.cp.vmkneqpo) ameqpsolVar.getValue()).ivramyku;
        if (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol3 = cmnpsojuVar.ameqpsol()) == null || (strRcmdsgjl = voiceRoomInfoBeanAmeqpsol3.rcmdsgjl()) == null) {
            strRcmdsgjl = "";
        }
        SeatsType.irdyhqob.getClass();
        if (!SeatsType.vmkneqpo.ivramyku(strRcmdsgjl) && !SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl) && !SeatsType.vmkneqpo.adhwqgfj(strRcmdsgjl)) {
            LinkedHashMap linkedHashMap = cpLoveTrajectoryFragment.irdyhqob;
            if (!linkedHashMap.isEmpty()) {
                HashSet hashSet = new HashSet();
                List listIrcmdwst = null;
                if (SeatsType.vmkneqpo.ameqpsol(strRcmdsgjl)) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = ((com.voiceroom.ui.viewmodel.cp.vmkneqpo) ameqpsolVar.getValue()).ivramyku;
                    List listIrcmdwst2 = (cmnpsojuVar2 == null || (voiceRoomInfoBeanAmeqpsol2 = cmnpsojuVar2.ameqpsol()) == null) ? null : voiceRoomInfoBeanAmeqpsol2.ircmdwst();
                    String id2 = (listIrcmdwst2 == null || (micInfo2 = (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.ivhgbltu(listIrcmdwst2, 0)) == null || (userIvramyku3 = micInfo2.ivramyku()) == null) ? null : userIvramyku3.getId();
                    String id3 = (listIrcmdwst2 == null || (micInfo = (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.ivhgbltu(listIrcmdwst2, 1)) == null || (userIvramyku2 = micInfo.ivramyku()) == null) ? null : userIvramyku2.getId();
                    if (id2 != null && id3 != null) {
                        String str2 = (String) linkedHashMap.get(id2);
                        String str3 = (String) linkedHashMap.get(id3);
                        if (str2 != null && str2.equals(str3)) {
                            hashSet.add(id2);
                            hashSet.add(id3);
                        }
                    }
                }
                if (cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strRcmdsgjl)) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = ((com.voiceroom.ui.viewmodel.cp.vmkneqpo) ameqpsolVar.getValue()).ivramyku;
                    if (cmnpsojuVar3 != null && (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar3.ameqpsol()) != null) {
                        listIrcmdwst = voiceRoomInfoBeanAmeqpsol.ircmdwst();
                    }
                    if (listIrcmdwst != null && (iterableCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt((Iterable) listIrcmdwst, 4)) != null) {
                        for (VoiceRoomInfoBean.MicInfo micInfo3 : iterableCmykqsjt) {
                            if (micInfo3 != null && (userIvramyku = micInfo3.ivramyku()) != null && (id = userIvramyku.getId()) != null) {
                                hashSet.add(id);
                            }
                        }
                    }
                }
                int iVmkneqpo = ikhwpfjl.vmkneqpo(15.0f);
                ArrayList arrayList = new ArrayList();
                for (String str4 : linkedHashMap.keySet()) {
                    if (!hashSet.contains(str4) && (str = (String) linkedHashMap.get(str4)) != null && (iArr = (int[]) map.get(str4)) != null) {
                        arrayList.add(new CpTrajectoryTextureView.vmkneqpo(str, new int[]{iArr[0], iArr[1] - iVmkneqpo}));
                    }
                }
                CpTrajectoryTextureView cpTrajectoryTextureView = cpLoveTrajectoryFragment.vrahqpbl().cmnpsoju;
                cpTrajectoryTextureView.rcmdsgjl.post(new com.netease.nimlib.net.trace.vmkneqpo(26, cpTrajectoryTextureView, arrayList));
                return;
            }
        }
        CpTrajectoryTextureView cpTrajectoryTextureView2 = cpLoveTrajectoryFragment.vrahqpbl().cmnpsoju;
        if (cpTrajectoryTextureView2.icdkqoxt.isEmpty()) {
            return;
        }
        cpTrajectoryTextureView2.rcmdsgjl.post(new com.voiceroom.widgets.cp_trajectory_anim.vmkneqpo(cpTrajectoryTextureView2, 1));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_cp_love_trajectory, (ViewGroup) null, false);
        CpTrajectoryTextureView cpTrajectoryTextureViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cp_love_anim, constraintLayoutInflate);
        if (cpTrajectoryTextureViewIcdkqoxt != null) {
            return new vrqpsfbx(constraintLayoutInflate, cpTrajectoryTextureViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.cp_love_anim)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ((com.voiceroom.ui.viewmodel.cp.vmkneqpo) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.RoomCpGroup>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.CpLoveTrajectoryFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.RoomCpGroup> list) {
                Iterable iterableCmnpsoju;
                List<? extends VoiceRoomInfoBean.RoomCpGroup> newGroup = list;
                CpLoveTrajectoryFragment cpLoveTrajectoryFragment = this.rayksgxt;
                LinkedHashMap linkedHashMap = cpLoveTrajectoryFragment.irdyhqob;
                linkedHashMap.clear();
                cdhnwfbx.ivramyku(newGroup, "newGroup");
                for (VoiceRoomInfoBean.RoomCpGroup roomCpGroup : (Iterable) newGroup) {
                    String strVmkneqpo = roomCpGroup.vmkneqpo();
                    if (strVmkneqpo != null && (iterableCmnpsoju = roomCpGroup.cmnpsoju()) != null) {
                        Iterator it = iterableCmnpsoju.iterator();
                        while (it.hasNext()) {
                            linkedHashMap.put((String) it.next(), strVmkneqpo);
                        }
                    }
                }
                Map mapAmeqpsol = (HashMap) ((VoiceRoomMicViewModel) cpLoveTrajectoryFragment.vrmdykex.getValue()).ikhwpfjl.rayksgxt();
                if (mapAmeqpsol == null) {
                    mapAmeqpsol = cmykqsjt.ameqpsol();
                }
                CpLoveTrajectoryFragment.ircdkpjt(cpLoveTrajectoryFragment, mapAmeqpsol);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) this.vrmdykex.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<HashMap<String, int[]>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.CpLoveTrajectoryFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HashMap<String, int[]> map) {
                HashMap<String, int[]> locationMap = map;
                cdhnwfbx.ivramyku(locationMap, "locationMap");
                CpLoveTrajectoryFragment.ircdkpjt(this.rayksgxt, locationMap);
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
}