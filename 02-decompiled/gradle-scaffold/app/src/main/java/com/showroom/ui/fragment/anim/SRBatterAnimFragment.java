package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.cmdkheqj;
import com.bumptech.glide.request.ivramyku;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.rkepsjbu;
import com.example.common.widget.constraintLayout.AspectRatioConstraintLayout;
import com.example.common.widget.vap.VapAnimView;
import com.showroom.bean.MyShowRoomConfigBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.viewmodel.anim.ikhwpfjl;
import dykhpgtu.rcwepsjb;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.idywqpfx;

public final class SRBatterAnimFragment extends ShowRoomBaseFragment<ikhwpfjl, rcwepsjb> {
    public idywqpfx cmdkheqj;
    public final ArrayList<idywqpfx> vrmdykex = new ArrayList<>();
    public boolean irdyhqob = true;

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void dyhsfjxt(SRBatterAnimFragment sRBatterAnimFragment) {
        ArrayList<idywqpfx> arrayList = sRBatterAnimFragment.vrmdykex;
        if (arrayList.isEmpty() || !sRBatterAnimFragment.irdyhqob) {
            return;
        }
        sRBatterAnimFragment.irdyhqob = false;
        sRBatterAnimFragment.cmdkheqj = (idywqpfx) arrayList.get(0);
        arrayList.remove(0);
        rcwepsjb rcwepsjbVar = (rcwepsjb) sRBatterAnimFragment.vrahqpbl();
        idywqpfx idywqpfxVar = sRBatterAnimFragment.cmdkheqj;
        rcwepsjbVar.cmnpsoju.cmdkheqj(idywqpfxVar != null ? idywqpfxVar.cmnpsoju() : null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        AspectRatioConstraintLayout aspectRatioConstraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_batter_anim, (ViewGroup) null, false);
        VapAnimView vapAnimViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.vap_fragment_batter_anim, aspectRatioConstraintLayoutInflate);
        if (vapAnimViewIcdkqoxt != null) {
            return new rcwepsjb(aspectRatioConstraintLayoutInflate, vapAnimViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(aspectRatioConstraintLayoutInflate.getResources().getResourceName(R.id.vap_fragment_batter_anim)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<ikhwpfjl> irmysgfb() {
        return ikhwpfjl.class;
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<idywqpfx, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRBatterAnimFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(idywqpfx idywqpfxVar) {
                idywqpfx idywqpfxVar2 = idywqpfxVar;
                if (idywqpfxVar2 != null) {
                    SRBatterAnimFragment sRBatterAnimFragment = SRBatterAnimFragment.this;
                    sRBatterAnimFragment.vrmdykex.add(idywqpfxVar2);
                    SRBatterAnimFragment.dyhsfjxt(sRBatterAnimFragment);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new ameqpsol(new rmykpgbt<MyShowRoomConfigBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRBatterAnimFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MyShowRoomConfigBean myShowRoomConfigBean) {
                MyShowRoomConfigBean myShowRoomConfigBean2 = myShowRoomConfigBean;
                if (myShowRoomConfigBean2 != null && !myShowRoomConfigBean2.getCanShowGiftSendPushAnim()) {
                    SRBatterAnimFragment.this.vrmdykex.clear();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        this.vrmdykex.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rcwepsjb rcwepsjbVar = (rcwepsjb) vrahqpbl();
        rcwepsjbVar.cmnpsoju.setAnimListener(new vmkneqpo());
        rcwepsjb rcwepsjbVar2 = (rcwepsjb) vrahqpbl();
        rcwepsjbVar2.cmnpsoju.setFetchResource(new cmnpsoju());
    }

    public static final class vmkneqpo implements rdyhnpjl.vmkneqpo {
        public vmkneqpo() {
        }

        public final void cmnpsoju() {
            SRBatterAnimFragment sRBatterAnimFragment = SRBatterAnimFragment.this;
            sRBatterAnimFragment.irdyhqob = true;
            SRBatterAnimFragment.dyhsfjxt(sRBatterAnimFragment);
        }

        public final void onFinish() {
            SRBatterAnimFragment sRBatterAnimFragment = SRBatterAnimFragment.this;
            sRBatterAnimFragment.irdyhqob = true;
            SRBatterAnimFragment.dyhsfjxt(sRBatterAnimFragment);
        }

        public final void vmkneqpo() {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }

    public static final class cmnpsoju implements rayhgolt.cmnpsoju {

        public static final class vmkneqpo extends ayhpflxt.ameqpsol<Bitmap> {
            public final /* synthetic */ rmykpgbt<Bitmap, kotlin.cdhnwfbx> ikhwpfjl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public vmkneqpo(rmykpgbt<? super Bitmap, kotlin.cdhnwfbx> rmykpgbtVar, int i, int i2) {
                super(i, i2);
                this.ikhwpfjl = rmykpgbtVar;
            }

            public final void cmdkheqj(Drawable drawable) {
                this.ikhwpfjl.invoke(null);
            }

            public final void cmnpsoju(Object obj) {
                this.ikhwpfjl.invoke((Bitmap) obj);
            }

            public final void ikhwpfjl(Drawable drawable) {
                this.ikhwpfjl.invoke(null);
            }
        }

        public cmnpsoju() {
        }

        @Override // rayhgolt.cmnpsoju
        public final void ameqpsol(com.tencent.qgame.animplayer.mix.ikhwpfjl ikhwpfjlVar, rmykpgbt<? super Bitmap, kotlin.cdhnwfbx> rmykpgbtVar) {
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(ikhwpfjlVar.vmkneqpo, "profile1")) {
                int i = rkepsjbu.vmkneqpo;
                SRBatterAnimFragment sRBatterAnimFragment = SRBatterAnimFragment.this;
                idywqpfx idywqpfxVar = sRBatterAnimFragment.cmdkheqj;
                float f = 66;
                String strAmeqpsol = rkepsjbu.ameqpsol(StringExtKt.vrmdykex(idywqpfxVar != null ? idywqpfxVar.vmkneqpo() : null), Integer.valueOf(iramdesf.vmkneqpo(f)), Integer.valueOf(iramdesf.vmkneqpo(f)));
                FragmentActivity fragmentActivityRequireActivity = sRBatterAnimFragment.requireActivity();
                cmdkheqj cmdkheqjVarCmkwpsfu = com.bumptech.glide.ameqpsol.cmnpsoju(fragmentActivityRequireActivity).ivramyku(fragmentActivityRequireActivity).irdyhqob().ameqpsol().cmkwpsfu(strAmeqpsol);
                cmdkheqjVarCmkwpsfu.ivcywqou(new vmkneqpo(rmykpgbtVar, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f)), (ivramyku) null, cmdkheqjVarCmkwpsfu, rcdywqpf.ivramyku.vmkneqpo);
            }
        }

        @Override // rayhgolt.cmnpsoju
        public final void vmkneqpo(ArrayList arrayList) {
        }

        @Override // rayhgolt.cmnpsoju
        public final void cmnpsoju(com.tencent.qgame.animplayer.mix.ikhwpfjl ikhwpfjlVar, rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar) {
        }
    }
}