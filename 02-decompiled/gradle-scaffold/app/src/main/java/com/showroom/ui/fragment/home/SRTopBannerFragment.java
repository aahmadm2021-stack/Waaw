package com.showroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.rcmdsgjl;
import com.showroom.ui.viewmodel.home.SRRecommendViewModel;
import com.voiceroom.base.BaseFragment;
import com.youth.banner.Banner;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;
import dykhpgtu.rhqgofbl;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.ivhgbltu;

public final class SRTopBannerFragment extends BaseFragment<rhqgofbl> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.home.SRTopBannerFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.home.SRTopBannerFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo implements OnBannerListener<ivhgbltu> {
        public final /* synthetic */ SRTopBannerFragment ivramyku;
        public final /* synthetic */ com.showroom.ui.adapter.home.vmkneqpo rayksgxt;

        public vmkneqpo(com.showroom.ui.adapter.home.vmkneqpo vmkneqpoVar, SRTopBannerFragment sRTopBannerFragment) {
            this.rayksgxt = vmkneqpoVar;
            this.ivramyku = sRTopBannerFragment;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.youth.banner.listener.OnBannerListener
        public final void OnBannerClick(ivhgbltu ivhgbltuVar, int i) {
            ivhgbltu ivhgbltuVar2 = (ivhgbltu) this.rayksgxt.getData(i);
            if (ivhgbltuVar2 == null) {
                return;
            }
            FragmentActivity fragmentActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            rcmdsgjl.cmdkheqj(ivhgbltuVar2, fragmentActivityRequireActivity, false);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_home_top_banner, (ViewGroup) null, false);
        int i = R.id.bvp_voice_room_indicator;
        RectangleIndicator rectangleIndicator = (RectangleIndicator) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_voice_room_indicator, constraintLayoutInflate);
        if (rectangleIndicator != null) {
            i = R.id.bvp_voice_room_recommend;
            Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_voice_room_recommend, constraintLayoutInflate);
            if (bannerIcdkqoxt != null) {
                return new rhqgofbl(constraintLayoutInflate, rectangleIndicator, bannerIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        com.showroom.ui.adapter.home.vmkneqpo vmkneqpoVar = new com.showroom.ui.adapter.home.vmkneqpo();
        vrahqpbl().ameqpsol.addBannerLifecycleObserver(this);
        vrahqpbl().ameqpsol.setAdapter(vmkneqpoVar);
        rhqgofbl rhqgofblVarVrahqpbl = vrahqpbl();
        rhqgofblVarVrahqpbl.ameqpsol.setIndicator(vrahqpbl().cmnpsoju, false);
        rhqgofbl rhqgofblVarVrahqpbl2 = vrahqpbl();
        rhqgofblVarVrahqpbl2.ameqpsol.setOnBannerListener(new vmkneqpo(vmkneqpoVar, this));
        ((SRRecommendViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<List<? extends ivhgbltu>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRTopBannerFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivhgbltu> list) {
                List<? extends ivhgbltu> list2 = list;
                if (list2 != null && (!((Collection) list2).isEmpty())) {
                    this.rayksgxt.vrahqpbl().ameqpsol.setDatas(list2);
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
}