package com.wanxing.module_main.ui.activity.wall;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cdyhsfjl.ikhwpfjl;
import cmpsfbxt.vrmdykex;
import com.example.common.basemvvm.BaseBindingActivity;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.module_net.response.UserBean;
import com.wanxing.module_main.ui.adapter.wall.MedalWallAdapter;
import com.wanxing.module_main.ui.viewmodel.wall.MedalWallViewModel;
import dykhpgtu.ivdykwfb;
import dykhpgtu.ivknsgbu;
import dykhpgtu.vdwqojbx;
import java.util.Arrays;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.vakesoft;
import vadyqpsf.rmykpgbt;

public final class MedalsWallActivity extends BaseBindingActivity<rmykpgbt> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public final MedalWallAdapter cmdkheqj;
    public final int ikhwpfjl = 4;
    public vdwqojbx irdyhqob;
    public String rmdnweqx;
    public final ViewModelLazy vrmdykex;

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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public MedalsWallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(MedalWallViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        MedalWallAdapter medalWallAdapter = new MedalWallAdapter(4);
        ((com.chad.library.adapter.base.vmkneqpo) medalWallAdapter).rmkwqpsb = true;
        this.cmdkheqj = medalWallAdapter;
    }

    public static final void iadhwegf(MedalsWallActivity medalsWallActivity, boolean z) {
        MedalWallAdapter medalWallAdapter = medalsWallActivity.cmdkheqj;
        if (z) {
            medalWallAdapter.keqpflxu();
            ((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.ameqpsol.setText(String.valueOf(medalWallAdapter.idynwqps.size()));
        } else {
            medalWallAdapter.irneqjbt();
        }
        hnqsgjbt.adhwqgfj(((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.cmnpsoju, z);
        hnqsgjbt.adhwqgfj(((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.ameqpsol, z);
        medalWallAdapter.ivknsgbu(z);
        ((rmykpgbt) medalsWallActivity.adynwesg()).ivramyku.cmnpsoju.setText(z ? R.string.text_Cancel : R.string.text_select);
    }

    public static final void mdkepoxu(MedalsWallActivity medalsWallActivity, boolean z) {
        ((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.rayksgxt.setEnabled(z);
        ((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.rayksgxt.setAlpha(z ? 1.0f : 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initListener$3, kotlin.jvm.internal.Lambda] */
    public final void iamhqsgx() {
        rmykpgbt rmykpgbtVar = (rmykpgbt) adynwesg();
        rmykpgbtVar.rayksgxt.addOnScrollListener(new ikhwpfjl(((rmykpgbt) adynwesg()).ivramyku.ivramyku));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmykpgbt) adynwesg()).ivramyku.adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmykpgbt) adynwesg()).ivramyku.cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                MedalsWallActivity medalsWallActivity = this.rayksgxt;
                ConstraintLayout constraintLayout = ((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.botomBar.root");
                MedalsWallActivity.iadhwegf(medalsWallActivity, !(constraintLayout.getVisibility() == 0));
                return cdhnwfbx.vmkneqpo;
            }
        });
        this.cmdkheqj.imykhjxu = new irckwqgf.cdhnwfbx<Integer, Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initListener$3
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final cdhnwfbx invoke(Integer num, Boolean bool) {
                int iIntValue = ((Number) num).intValue();
                boolean zBooleanValue = bool.booleanValue();
                MedalsWallActivity medalsWallActivity = this.rayksgxt;
                TextView textView = ((rmykpgbt) medalsWallActivity.adynwesg()).cmnpsoju.ameqpsol;
                StringBuilder sbRmdnweqx = vrmdykex.rmdnweqx(iIntValue, "(", "/");
                sbRmdnweqx.append(medalsWallActivity.ikhwpfjl);
                sbRmdnweqx.append(")");
                textView.setText(sbRmdnweqx.toString());
                MedalsWallActivity.mdkepoxu(medalsWallActivity, !zBooleanValue);
                return cdhnwfbx.vmkneqpo;
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmykpgbt) adynwesg()).cmnpsoju.rayksgxt, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = MedalsWallActivity.rmykpgbt;
                MedalsWallActivity medalsWallActivity = this.rayksgxt;
                ((MedalWallViewModel) medalsWallActivity.vrmdykex.getValue()).ivramyku(medalsWallActivity.cmdkheqj.idynwqps);
                return cdhnwfbx.vmkneqpo;
            }
        });
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        rmykpgbt rmykpgbtVar2 = (rmykpgbt) adynwesg();
        rmykpgbtVar2.ameqpsol.setOnScrollChangeListener(new com.wanxing.module_main.ui.activity.wall.vmkneqpo(2, ref$IntRef, this));
    }

    public final void idywqpfx() {
        MedalWallViewModel medalWallViewModel = (MedalWallViewModel) this.vrmdykex.getValue();
        String str = this.rmdnweqx;
        if (str != null) {
            medalWallViewModel.rayksgxt(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_wall_medal, (ViewGroup) null, false);
        int i = R.id.botom_bar;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.botom_bar, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            ivdykwfb ivdykwfbVarAdhwqgfj = ivdykwfb.adhwqgfj(viewIcdkqoxt);
            i = R.id.nsvScroll;
            NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
            if (nestedScrollViewIcdkqoxt != null) {
                i = R.id.rv_medal_wall;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_medal_wall, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.title_bar;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        return new rmykpgbt(constraintLayoutInflate, ivdykwfbVarAdhwqgfj, nestedScrollViewIcdkqoxt, recyclerViewIcdkqoxt, akeqsjxt.cmnpsoju.ameqpsol(viewIcdkqoxt2));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void rkepsjbu() throws NullPointerException {
        String stringExtra = getIntent().getStringExtra("userId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.rmdnweqx = stringExtra;
        TextView textView = ((rmykpgbt) adynwesg()).ivramyku.cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
        String str = this.rmdnweqx;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
        hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, str));
        ((rmykpgbt) adynwesg()).ivramyku.ikhwpfjl.setText(R.string.text_medal_honor_wall);
        rmykpgbt rmykpgbtVar = (rmykpgbt) adynwesg();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        RecyclerView recyclerView = rmykpgbtVar.rayksgxt;
        recyclerView.setLayoutManager(gridLayoutManager);
        MedalWallAdapter medalWallAdapter = this.cmdkheqj;
        recyclerView.setAdapter(medalWallAdapter);
        vdwqojbx vdwqojbxVarAmeqpsol = vdwqojbx.ameqpsol(getLayoutInflater());
        this.irdyhqob = vdwqojbxVarAmeqpsol;
        vdwqojbxVarAmeqpsol.cmnpsoju.setText(R.string.text_medal_wall_title2);
        vdwqojbx vdwqojbxVar = this.irdyhqob;
        if (vdwqojbxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
            throw null;
        }
        medalWallAdapter.imynwpfb(vdwqojbxVar.rayksgxt);
        View view = ((rmykpgbt) adynwesg()).ivramyku.ivramyku;
        view.setBackgroundResource(R.color.color_0e0b03);
        view.setAlpha(0.0f);
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((MedalWallViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<vakesoft, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(vakesoft vakesoftVar) {
                vakesoft vakesoftVar2 = vakesoftVar;
                MedalsWallActivity medalsWallActivity = this.rayksgxt;
                vdwqojbx vdwqojbxVar2 = medalsWallActivity.irdyhqob;
                if (vdwqojbxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                float f = 72;
                myweqsfj.cmdkheqj(vdwqojbxVar2.adhwqgfj, vakesoftVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                vdwqojbx vdwqojbxVar3 = medalsWallActivity.irdyhqob;
                if (vdwqojbxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar3.ameqpsol.setText(vakesoftVar2.ameqpsol());
                vdwqojbx vdwqojbxVar4 = medalsWallActivity.irdyhqob;
                if (vdwqojbxVar4 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar4.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{vakesoftVar2.rayksgxt()}, 1)));
                List listCmnpsoju = vakesoftVar2.cmnpsoju();
                MedalWallAdapter medalWallAdapter2 = medalsWallActivity.cmdkheqj;
                if (listCmnpsoju != null && listCmnpsoju.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) medalWallAdapter2).myweqsfj == null) {
                    medalWallAdapter2.rkepsjbu(ivknsgbu.rayksgxt(medalsWallActivity.getLayoutInflater(), ((rmykpgbt) medalsWallActivity.adynwesg()).rayksgxt).cmnpsoju);
                }
                medalWallAdapter2.vmnepjlt(vakesoftVar2.cmnpsoju());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((MedalWallViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((MedalWallViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MedalsWallActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                boolean z = !bool.booleanValue();
                MedalsWallActivity medalsWallActivity = this.rayksgxt;
                MedalsWallActivity.mdkepoxu(medalsWallActivity, z);
                MedalsWallActivity.iadhwegf(medalsWallActivity, false);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }
}