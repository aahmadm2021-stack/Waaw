package com.wanxing.module_main.ui.activity.wall;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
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
import com.wanxing.module_main.ui.adapter.wall.HeadWearWallAdapter;
import com.wanxing.module_main.ui.dialog.wall.PreviewHeadWearDialog;
import com.wanxing.module_main.ui.viewmodel.wall.HeadWearViewModel;
import dykhpgtu.ivdykwfb;
import dykhpgtu.ivknsgbu;
import dykhpgtu.vdwqojbx;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.cmnpsoju;
import kotlin.collections.rcwepsjb;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.irmysgfb;
import vadyqpsf.rmdnweqx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: HeadWearWallAdapter, HeadWearViewModel, HeadWearWallActivity, headWearWallAdapter, headWearWallActivity, headWearViewModelVcdkgjlt
 * Key Role Branches:
 *   - L359 [Store / Equip / Wear]: if (listCmnpsoju != null && listCmnpsoju.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) 
 */

public final class HeadWearWallActivity extends BaseBindingActivity<rmdnweqx> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public final HeadWearWallAdapter cmdkheqj;
    public final int ikhwpfjl = 4;
    public vdwqojbx irdyhqob;
    public String rmdnweqx;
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

    public HeadWearWallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(HeadWearViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$special$$inlined$viewModels$default$3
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
        HeadWearWallAdapter headWearWallAdapter = new HeadWearWallAdapter(4);
        ((com.chad.library.adapter.base.vmkneqpo) headWearWallAdapter).rmkwqpsb = true;
        this.cmdkheqj = headWearWallAdapter;
    }

    public static final void iadhwegf(HeadWearWallActivity headWearWallActivity, boolean z) {
        HeadWearWallAdapter headWearWallAdapter = headWearWallActivity.cmdkheqj;
        if (z) {
            headWearWallAdapter.keqpflxu();
            ((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.ameqpsol.setText(String.valueOf(headWearWallAdapter.idynwqps.size()));
        } else {
            headWearWallAdapter.irneqjbt();
        }
        hnqsgjbt.adhwqgfj(((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.cmnpsoju, z);
        hnqsgjbt.adhwqgfj(((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.ameqpsol, z);
        headWearWallAdapter.ivknsgbu(z);
        ((rmdnweqx) headWearWallActivity.adynwesg()).adhwqgfj.cmnpsoju.setText(z ? R.string.text_Cancel : R.string.text_select);
    }

    public static final void mdkepoxu(HeadWearWallActivity headWearWallActivity, boolean z) {
        ((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.rayksgxt.setEnabled(z);
        ((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.rayksgxt.setAlpha(z ? 1.0f : 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$5, kotlin.jvm.internal.Lambda] */
    public final void iamhqsgx() {
        rmdnweqx rmdnweqxVar = (rmdnweqx) adynwesg();
        rmdnweqxVar.ivramyku.addOnScrollListener(new ikhwpfjl(((rmdnweqx) adynwesg()).adhwqgfj.ivramyku));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmdnweqx) adynwesg()).adhwqgfj.adhwqgfj, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmdnweqx) adynwesg()).adhwqgfj.cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                ConstraintLayout constraintLayout = ((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.botomBar.root");
                HeadWearWallActivity.iadhwegf(headWearWallActivity, !(constraintLayout.getVisibility() == 0));
                return cdhnwfbx.vmkneqpo;
            }
        });
        ?? r0 = new irckwqgf.cdhnwfbx<Integer, Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$3
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final cdhnwfbx invoke(Integer num, Boolean bool) {
                int iIntValue = ((Number) num).intValue();
                boolean zBooleanValue = bool.booleanValue();
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                TextView textView = ((rmdnweqx) headWearWallActivity.adynwesg()).cmnpsoju.ameqpsol;
                StringBuilder sbRmdnweqx = vrmdykex.rmdnweqx(iIntValue, "(", "/");
                sbRmdnweqx.append(headWearWallActivity.ikhwpfjl);
                sbRmdnweqx.append(")");
                textView.setText(sbRmdnweqx.toString());
                HeadWearWallActivity.mdkepoxu(headWearWallActivity, !zBooleanValue);
                return cdhnwfbx.vmkneqpo;
            }
        };
        HeadWearWallAdapter headWearWallAdapter = this.cmdkheqj;
        headWearWallAdapter.imykhjxu = r0;
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmdnweqx) adynwesg()).cmnpsoju.rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = HeadWearWallActivity.rmykpgbt;
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                headWearWallActivity.vcdkgjlt().ivramyku(headWearWallActivity.cmdkheqj.idynwqps);
                return cdhnwfbx.vmkneqpo;
            }
        });
        headWearWallAdapter.irneqjbt = new rmykpgbt<Integer, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Integer num) {
                int iIntValue = ((Number) num).intValue();
                PreviewHeadWearDialog previewHeadWearDialog = new PreviewHeadWearDialog();
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                Collection collection = ((com.chad.library.adapter.base.vmkneqpo) headWearWallActivity.cmdkheqj).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(collection, "mHeadWearWallAdapter.data");
                irmysgfb irmysgfbVar = (irmysgfb) headWearWallActivity.vcdkgjlt().ivramyku.rayksgxt();
                String strVmkneqpo = irmysgfbVar != null ? irmysgfbVar.vmkneqpo() : null;
                boolean z = ((rmdnweqx) headWearWallActivity.adynwesg()).ivramyku.getLayoutDirection() == 1;
                ArrayList arrayList = previewHeadWearDialog.ikhwpfjl;
                arrayList.clear();
                if (z) {
                    arrayList.addAll(new rcwepsjb(collection));
                    previewHeadWearDialog.vrmdykex = (collection.size() - 1) - iIntValue;
                    previewHeadWearDialog.irdyhqob = strVmkneqpo;
                } else {
                    arrayList.addAll(collection);
                    previewHeadWearDialog.vrmdykex = iIntValue;
                    previewHeadWearDialog.irdyhqob = strVmkneqpo;
                }
                FragmentManager supportFragmentManager = headWearWallActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                vmkneqpoVar.ikhwpfjl(R.id.fl_preview, previewHeadWearDialog, (String) null);
                vmkneqpoVar.rmykpgbt(true);
                return cdhnwfbx.vmkneqpo;
            }
        };
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        rmdnweqx rmdnweqxVar2 = (rmdnweqx) adynwesg();
        rmdnweqxVar2.rayksgxt.setOnScrollChangeListener(new com.wanxing.module_main.ui.activity.wall.vmkneqpo(1, ref$IntRef, this));
    }

    public final void idywqpfx() {
        HeadWearViewModel headWearViewModelVcdkgjlt = vcdkgjlt();
        String str = this.rmdnweqx;
        if (str != null) {
            headWearViewModelVcdkgjlt.rayksgxt(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_wall_head_wear, (ViewGroup) null, false);
        int i = R.id.botom_bar;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.botom_bar, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            ivdykwfb ivdykwfbVarAdhwqgfj = ivdykwfb.adhwqgfj(viewIcdkqoxt);
            i = R.id.clContent;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clContent, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.fl_preview;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_preview, constraintLayoutInflate) != null) {
                    i = R.id.nsvScroll;
                    NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
                    if (nestedScrollViewIcdkqoxt != null) {
                        i = R.id.rv_head_sear_wall;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_head_sear_wall, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.title_bar;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new rmdnweqx(constraintLayoutInflate, ivdykwfbVarAdhwqgfj, constraintLayoutIcdkqoxt, nestedScrollViewIcdkqoxt, recyclerViewIcdkqoxt, akeqsjxt.cmnpsoju.ameqpsol(viewIcdkqoxt2));
                            }
                        }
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
        TextView textView = ((rmdnweqx) adynwesg()).adhwqgfj.cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
        String str = this.rmdnweqx;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
        hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, str));
        ((rmdnweqx) adynwesg()).adhwqgfj.ikhwpfjl.setText(R.string.text_head_wear_honor_wall);
        rmdnweqx rmdnweqxVar = (rmdnweqx) adynwesg();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        RecyclerView recyclerView = rmdnweqxVar.ivramyku;
        recyclerView.setLayoutManager(gridLayoutManager);
        HeadWearWallAdapter headWearWallAdapter = this.cmdkheqj;
        recyclerView.setAdapter(headWearWallAdapter);
        vdwqojbx vdwqojbxVarAmeqpsol = vdwqojbx.ameqpsol(getLayoutInflater());
        this.irdyhqob = vdwqojbxVarAmeqpsol;
        vdwqojbxVarAmeqpsol.cmnpsoju.setText(R.string.text_head_wear_wall_title2);
        vdwqojbx vdwqojbxVar = this.irdyhqob;
        if (vdwqojbxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
            throw null;
        }
        headWearWallAdapter.imynwpfb(vdwqojbxVar.rayksgxt);
        View view = ((rmdnweqx) adynwesg()).adhwqgfj.ivramyku;
        view.setBackgroundResource(R.color.color_0e0414);
        view.setAlpha(0.0f);
        vcdkgjlt().ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<irmysgfb, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(irmysgfb irmysgfbVar) {
                irmysgfb irmysgfbVar2 = irmysgfbVar;
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                vdwqojbx vdwqojbxVar2 = headWearWallActivity.irdyhqob;
                if (vdwqojbxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                float f = 72;
                myweqsfj.cmdkheqj(vdwqojbxVar2.adhwqgfj, irmysgfbVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                vdwqojbx vdwqojbxVar3 = headWearWallActivity.irdyhqob;
                if (vdwqojbxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar3.ameqpsol.setText(irmysgfbVar2.ameqpsol());
                vdwqojbx vdwqojbxVar4 = headWearWallActivity.irdyhqob;
                if (vdwqojbxVar4 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar4.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{irmysgfbVar2.rayksgxt()}, 1)));
                List listCmnpsoju = irmysgfbVar2.cmnpsoju();
                HeadWearWallAdapter headWearWallAdapter2 = headWearWallActivity.cmdkheqj;
                if (listCmnpsoju != null && listCmnpsoju.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) headWearWallAdapter2).myweqsfj == null) { // [ROLE: Store / Equip / Wear]
                    headWearWallAdapter2.rkepsjbu(ivknsgbu.rayksgxt(headWearWallActivity.getLayoutInflater(), ((rmdnweqx) headWearWallActivity.adynwesg()).ivramyku).cmnpsoju);
                }
                headWearWallAdapter2.vmnepjlt(irmysgfbVar2.cmnpsoju());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initView$4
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
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                boolean z = !bool.booleanValue();
                HeadWearWallActivity headWearWallActivity = this.rayksgxt;
                HeadWearWallActivity.mdkepoxu(headWearWallActivity, z);
                HeadWearWallActivity.iadhwegf(headWearWallActivity, false);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final HeadWearViewModel vcdkgjlt() {
        return (HeadWearViewModel) this.vrmdykex.getValue();
    }
}