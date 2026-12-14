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
import com.wanxing.module_main.ui.adapter.wall.NameplateWallAdapter;
import com.wanxing.module_main.ui.viewmodel.wall.NameplateViewModel;
import dykhpgtu.ivdykwfb;
import dykhpgtu.ivknsgbu;
import dykhpgtu.vdwqojbx;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dyhsfjxt;
import vadyqpsf.vrdkhpbx;

public final class NameplateWallActivity extends BaseBindingActivity<vrdkhpbx> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public vdwqojbx cmdkheqj;
    public final int ikhwpfjl = 6;
    public String irdyhqob;
    public final NameplateWallAdapter rmdnweqx;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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

    public NameplateWallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(NameplateViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$special$$inlined$viewModels$default$3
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
        NameplateWallAdapter nameplateWallAdapter = new NameplateWallAdapter(6);
        ((com.chad.library.adapter.base.vmkneqpo) nameplateWallAdapter).rmkwqpsb = true;
        this.rmdnweqx = nameplateWallAdapter;
    }

    public static final void iadhwegf(NameplateWallActivity nameplateWallActivity, boolean z) {
        NameplateWallAdapter nameplateWallAdapter = nameplateWallActivity.rmdnweqx;
        if (z) {
            nameplateWallAdapter.keqpflxu();
            ((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.ameqpsol.setText(String.valueOf(nameplateWallAdapter.idynwqps.size()));
        } else {
            nameplateWallAdapter.irneqjbt();
        }
        hnqsgjbt.adhwqgfj(((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.cmnpsoju, z);
        hnqsgjbt.adhwqgfj(((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.ameqpsol, z);
        nameplateWallAdapter.ivknsgbu(z);
        ((vrdkhpbx) nameplateWallActivity.adynwesg()).ivramyku.cmnpsoju.setText(z ? R.string.text_Cancel : R.string.text_select);
    }

    public static final void mdkepoxu(NameplateWallActivity nameplateWallActivity, boolean z) {
        ((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.rayksgxt.setEnabled(z);
        ((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.rayksgxt.setAlpha(z ? 1.0f : 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initListener$3, kotlin.jvm.internal.Lambda] */
    public final void iamhqsgx() {
        vrdkhpbx vrdkhpbxVar = (vrdkhpbx) adynwesg();
        vrdkhpbxVar.rayksgxt.addOnScrollListener(new ikhwpfjl(((vrdkhpbx) adynwesg()).ivramyku.ivramyku));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vrdkhpbx) adynwesg()).ivramyku.adhwqgfj, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vrdkhpbx) adynwesg()).ivramyku.cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                NameplateWallActivity nameplateWallActivity = this.rayksgxt;
                ConstraintLayout constraintLayout = ((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.botomBar.root");
                NameplateWallActivity.iadhwegf(nameplateWallActivity, !(constraintLayout.getVisibility() == 0));
                return cdhnwfbx.vmkneqpo;
            }
        });
        this.rmdnweqx.imykhjxu = new irckwqgf.cdhnwfbx<Integer, Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initListener$3
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final cdhnwfbx invoke(Integer num, Boolean bool) {
                int iIntValue = ((Number) num).intValue();
                boolean zBooleanValue = bool.booleanValue();
                NameplateWallActivity nameplateWallActivity = this.rayksgxt;
                TextView textView = ((vrdkhpbx) nameplateWallActivity.adynwesg()).cmnpsoju.ameqpsol;
                StringBuilder sbRmdnweqx = vrmdykex.rmdnweqx(iIntValue, "(", "/");
                sbRmdnweqx.append(nameplateWallActivity.ikhwpfjl);
                sbRmdnweqx.append(")");
                textView.setText(sbRmdnweqx.toString());
                NameplateWallActivity.mdkepoxu(nameplateWallActivity, !zBooleanValue);
                return cdhnwfbx.vmkneqpo;
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vrdkhpbx) adynwesg()).cmnpsoju.rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = NameplateWallActivity.rmykpgbt;
                NameplateWallActivity nameplateWallActivity = this.rayksgxt;
                ((NameplateViewModel) nameplateWallActivity.vrmdykex.getValue()).ivramyku(nameplateWallActivity.rmdnweqx.idynwqps);
                return cdhnwfbx.vmkneqpo;
            }
        });
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        vrdkhpbx vrdkhpbxVar2 = (vrdkhpbx) adynwesg();
        vrdkhpbxVar2.ameqpsol.setOnScrollChangeListener(new com.wanxing.module_main.ui.activity.wall.vmkneqpo(4, ref$IntRef, this));
    }

    public final void idywqpfx() {
        NameplateViewModel nameplateViewModel = (NameplateViewModel) this.vrmdykex.getValue();
        String str = this.irdyhqob;
        if (str != null) {
            nameplateViewModel.rayksgxt(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_wall_nameplate, (ViewGroup) null, false);
        int i = R.id.botom_bar;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.botom_bar, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            ivdykwfb ivdykwfbVarAdhwqgfj = ivdykwfb.adhwqgfj(viewIcdkqoxt);
            i = R.id.nsvScroll;
            NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
            if (nestedScrollViewIcdkqoxt != null) {
                i = R.id.rv_nameplate_wall;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_nameplate_wall, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.title_bar;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        return new vrdkhpbx(constraintLayoutInflate, ivdykwfbVarAdhwqgfj, nestedScrollViewIcdkqoxt, recyclerViewIcdkqoxt, akeqsjxt.cmnpsoju.ameqpsol(viewIcdkqoxt2));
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
        this.irdyhqob = stringExtra;
        TextView textView = ((vrdkhpbx) adynwesg()).ivramyku.cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
        String str = this.irdyhqob;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
        hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, str));
        ((vrdkhpbx) adynwesg()).ivramyku.ikhwpfjl.setText(R.string.text_title_honor_wall);
        vrdkhpbx vrdkhpbxVar = (vrdkhpbx) adynwesg();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        RecyclerView recyclerView = vrdkhpbxVar.rayksgxt;
        recyclerView.setLayoutManager(gridLayoutManager);
        NameplateWallAdapter nameplateWallAdapter = this.rmdnweqx;
        recyclerView.setAdapter(nameplateWallAdapter);
        vdwqojbx vdwqojbxVarAmeqpsol = vdwqojbx.ameqpsol(getLayoutInflater());
        this.cmdkheqj = vdwqojbxVarAmeqpsol;
        vdwqojbxVarAmeqpsol.cmnpsoju.setText(R.string.text_title_wall_title2);
        vdwqojbx vdwqojbxVar = this.cmdkheqj;
        if (vdwqojbxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
            throw null;
        }
        nameplateWallAdapter.imynwpfb(vdwqojbxVar.rayksgxt);
        View view = ((vrdkhpbx) adynwesg()).ivramyku.ivramyku;
        view.setBackgroundResource(R.color.color_0e0414);
        view.setAlpha(0.0f);
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((NameplateViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<dyhsfjxt, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(dyhsfjxt dyhsfjxtVar) {
                dyhsfjxt dyhsfjxtVar2 = dyhsfjxtVar;
                NameplateWallActivity nameplateWallActivity = this.rayksgxt;
                vdwqojbx vdwqojbxVar2 = nameplateWallActivity.cmdkheqj;
                if (vdwqojbxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                float f = 72;
                myweqsfj.cmdkheqj(vdwqojbxVar2.adhwqgfj, dyhsfjxtVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                vdwqojbx vdwqojbxVar3 = nameplateWallActivity.cmdkheqj;
                if (vdwqojbxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar3.ameqpsol.setText(dyhsfjxtVar2.ameqpsol());
                vdwqojbx vdwqojbxVar4 = nameplateWallActivity.cmdkheqj;
                if (vdwqojbxVar4 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar4.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{dyhsfjxtVar2.rayksgxt()}, 1)));
                List listCmnpsoju = dyhsfjxtVar2.cmnpsoju();
                NameplateWallAdapter nameplateWallAdapter2 = nameplateWallActivity.rmdnweqx;
                if (listCmnpsoju != null && listCmnpsoju.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) nameplateWallAdapter2).myweqsfj == null) {
                    nameplateWallAdapter2.rkepsjbu(ivknsgbu.rayksgxt(nameplateWallActivity.getLayoutInflater(), ((vrdkhpbx) nameplateWallActivity.adynwesg()).rayksgxt).cmnpsoju);
                }
                nameplateWallAdapter2.vmnepjlt(dyhsfjxtVar2.cmnpsoju());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((NameplateViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initView$4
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
        ((NameplateViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.NameplateWallActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                boolean z = !bool.booleanValue();
                NameplateWallActivity nameplateWallActivity = this.rayksgxt;
                NameplateWallActivity.mdkepoxu(nameplateWallActivity, z);
                NameplateWallActivity.iadhwegf(nameplateWallActivity, false);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }
}