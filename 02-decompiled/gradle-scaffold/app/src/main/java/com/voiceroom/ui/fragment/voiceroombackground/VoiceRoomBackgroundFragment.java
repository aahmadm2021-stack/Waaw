package com.voiceroom.ui.fragment.voiceroombackground;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.GameType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import dkwegfbl.vmkneqpo;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import kotlin.text.rachnptu;
import rykwsojt.icmypjxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBackgroundFragment extends BaseFragment<icmypjxt> {
    public GameType irdyhqob;
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);
    public final String vrmdykex = "voiceRoomGameFragmentTag";

    public static final class cmnpsoju implements rayksgxt<ryheqpof.vmkneqpo> {
        public final /* synthetic */ Fragment ivramyku;
        public ryheqpof.vmkneqpo rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [dkwegfbl.vmkneqpo, ryheqpof.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final ryheqpof.vmkneqpo getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            ryheqpof.vmkneqpo vmkneqpoVar = this.rayksgxt;
            if (vmkneqpoVar != null) {
                return vmkneqpoVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(ryheqpof.vmkneqpo.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroombackground.VoiceRoomBackgroundFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar2 = r2;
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

    public static final void ircdkpjt(VoiceRoomBackgroundFragment voiceRoomBackgroundFragment, GameType gameType) {
        Fragment fragmentIvhgbltu;
        String str = voiceRoomBackgroundFragment.vrmdykex;
        if (gameType != null) {
            GameType gameType2 = voiceRoomBackgroundFragment.irdyhqob;
            if (!cdhnwfbx.vmkneqpo(gameType2 != null ? gameType2.rayksgxt : null, gameType.rayksgxt) && (fragmentIvhgbltu = voiceRoomBackgroundFragment.getChildFragmentManager().ivhgbltu(str)) != null) {
                FragmentManager childFragmentManager = voiceRoomBackgroundFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
                vmkneqpoVar.rachnptu(fragmentIvhgbltu);
                vmkneqpoVar.ihpsofjb();
            }
            Fragment fragmentIvhgbltu2 = voiceRoomBackgroundFragment.getChildFragmentManager().ivhgbltu(str);
            Class cls = fragmentIvhgbltu2 != null ? fragmentIvhgbltu2.getClass() : null;
            Class<? extends Fragment> cls2 = gameType.ivramyku;
            if (!cdhnwfbx.vmkneqpo(cls, cls2)) {
                FragmentManager childFragmentManager2 = voiceRoomBackgroundFragment.getChildFragmentManager();
                childFragmentManager2.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
                vmkneqpoVar2.vrmdykex(str, R.id.fl_game, cls2);
                vmkneqpoVar2.vrdkhpbx();
            }
        } else {
            Fragment fragmentIvhgbltu3 = voiceRoomBackgroundFragment.getChildFragmentManager().ivhgbltu(str);
            if (fragmentIvhgbltu3 != null) {
                FragmentManager childFragmentManager3 = voiceRoomBackgroundFragment.getChildFragmentManager();
                childFragmentManager3.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar3 = new androidx.fragment.app.vmkneqpo(childFragmentManager3);
                vmkneqpoVar3.rachnptu(fragmentIvhgbltu3);
                vmkneqpoVar3.ihpsofjb();
            }
        }
        voiceRoomBackgroundFragment.irdyhqob = gameType;
    }

    public static final void irmysgfb(VoiceRoomBackgroundFragment voiceRoomBackgroundFragment, String str, String str2, GameType gameType) {
        Integer num = gameType != null ? gameType.adhwqgfj : null;
        if (num != null) {
            rcmdsgjl.ikhwpfjl(voiceRoomBackgroundFragment.vrahqpbl().cmnpsoju, num, iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(370), 0, (Integer) null, true, 3552);
            return;
        }
        String strVrmdykex = StringExtKt.vrmdykex(str);
        if (rachnptu.rmdnweqx(str2, "PAG", false)) {
            voiceRoomBackgroundFragment.vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_bg_room_background_normber);
        } else {
            rcmdsgjl.ikhwpfjl(voiceRoomBackgroundFragment.vrahqpbl().cmnpsoju, strVrmdykex, iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(370), R.mipmap.voiceroom_bg_room_background_normber, (Integer) null, true, 3552);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return icmypjxt.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        ImageView imageView = vrahqpbl().cmnpsoju;
        cdhnwfbx.ivramyku(imageView, "mBinding.ivRoomBackground");
        myweqsfj.cmnpsoju(imageView);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_bg_room_background_normber);
        cmnpsoju cmnpsojuVar = this.ikhwpfjl;
        ((ryheqpof.vmkneqpo) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroombackground.VoiceRoomBackgroundFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                GameType.vmkneqpo vmkneqpoVar = GameType.ikhwpfjl;
                String strRcmdsgjl = voiceRoomInfoBean2.rcmdsgjl();
                if (strRcmdsgjl == null) {
                    strRcmdsgjl = "";
                }
                vmkneqpoVar.getClass();
                GameType gameTypeVmkneqpo = GameType.vmkneqpo.vmkneqpo(strRcmdsgjl);
                String strVrmdykex = StringExtKt.vrmdykex(voiceRoomInfoBean2.rayksgxt());
                String strAmeqpsol = voiceRoomInfoBean2.ameqpsol();
                VoiceRoomBackgroundFragment voiceRoomBackgroundFragment = this.rayksgxt;
                VoiceRoomBackgroundFragment.irmysgfb(voiceRoomBackgroundFragment, strVrmdykex, strAmeqpsol, gameTypeVmkneqpo);
                VoiceRoomBackgroundFragment.ircdkpjt(voiceRoomBackgroundFragment, gameTypeVmkneqpo);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((ryheqpof.vmkneqpo) cmnpsojuVar.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroombackground.VoiceRoomBackgroundFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r4) {
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r5 = r4;
                GameType.vmkneqpo vmkneqpoVar = GameType.ikhwpfjl;
                String strIvramyku = r5.ivramyku();
                if (strIvramyku == null) {
                    strIvramyku = "";
                }
                vmkneqpoVar.getClass();
                GameType gameTypeVmkneqpo = GameType.vmkneqpo.vmkneqpo(strIvramyku);
                String strVrmdykex = StringExtKt.vrmdykex(r5.rayksgxt());
                String strCmnpsoju = r5.cmnpsoju();
                VoiceRoomBackgroundFragment voiceRoomBackgroundFragment = this.rayksgxt;
                VoiceRoomBackgroundFragment.irmysgfb(voiceRoomBackgroundFragment, strVrmdykex, strCmnpsoju, gameTypeVmkneqpo);
                VoiceRoomBackgroundFragment.ircdkpjt(voiceRoomBackgroundFragment, gameTypeVmkneqpo);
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