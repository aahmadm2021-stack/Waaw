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
import com.wanxing.module_main.ui.adapter.wall.GiftWallAdapter;
import com.wanxing.module_main.ui.viewmodel.wall.GiftWallViewModel;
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
import rcmqpgjt.ircdkpjt;
import vadyqpsf.cmdkheqj;

public final class GiftWallActivity extends BaseBindingActivity<cmdkheqj> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public vdwqojbx cmdkheqj;
    public final int ikhwpfjl = 4;
    public String irdyhqob;
    public final GiftWallAdapter rmdnweqx;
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

    public GiftWallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(GiftWallViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$special$$inlined$viewModels$default$3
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
        GiftWallAdapter giftWallAdapter = new GiftWallAdapter(4);
        ((com.chad.library.adapter.base.vmkneqpo) giftWallAdapter).rmkwqpsb = true;
        this.rmdnweqx = giftWallAdapter;
    }

    public static final void iadhwegf(GiftWallActivity giftWallActivity, boolean z) {
        GiftWallAdapter giftWallAdapter = giftWallActivity.rmdnweqx;
        if (z) {
            giftWallAdapter.keqpflxu();
            ((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.ameqpsol.setText(String.valueOf(giftWallAdapter.idynwqps.size()));
        } else {
            giftWallAdapter.irneqjbt();
        }
        hnqsgjbt.adhwqgfj(((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.cmnpsoju, z);
        hnqsgjbt.adhwqgfj(((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.ameqpsol, z);
        giftWallAdapter.ivknsgbu(z);
        ((cmdkheqj) giftWallActivity.adynwesg()).ivramyku.cmnpsoju.setText(z ? R.string.text_Cancel : R.string.text_select);
    }

    public static final void mdkepoxu(GiftWallActivity giftWallActivity, boolean z) {
        ((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.rayksgxt.setEnabled(z);
        ((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.rayksgxt.setAlpha(z ? 1.0f : 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initListener$3, kotlin.jvm.internal.Lambda] */
    public final void iamhqsgx() {
        cmdkheqj cmdkheqjVar = (cmdkheqj) adynwesg();
        cmdkheqjVar.rayksgxt.addOnScrollListener(new ikhwpfjl(((cmdkheqj) adynwesg()).ivramyku.ivramyku));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkheqj) adynwesg()).ivramyku.adhwqgfj, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkheqj) adynwesg()).ivramyku.cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                GiftWallActivity giftWallActivity = this.rayksgxt;
                ConstraintLayout constraintLayout = ((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.botomBar.root");
                GiftWallActivity.iadhwegf(giftWallActivity, !(constraintLayout.getVisibility() == 0));
                return cdhnwfbx.vmkneqpo;
            }
        });
        this.rmdnweqx.imykhjxu = new irckwqgf.cdhnwfbx<Integer, Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initListener$3
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final cdhnwfbx invoke(Integer num, Boolean bool) {
                int iIntValue = ((Number) num).intValue();
                boolean zBooleanValue = bool.booleanValue();
                GiftWallActivity giftWallActivity = this.rayksgxt;
                TextView textView = ((cmdkheqj) giftWallActivity.adynwesg()).cmnpsoju.ameqpsol;
                StringBuilder sbRmdnweqx = vrmdykex.rmdnweqx(iIntValue, "(", "/");
                sbRmdnweqx.append(giftWallActivity.ikhwpfjl);
                sbRmdnweqx.append(")");
                textView.setText(sbRmdnweqx.toString());
                GiftWallActivity.mdkepoxu(giftWallActivity, !zBooleanValue);
                return cdhnwfbx.vmkneqpo;
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkheqj) adynwesg()).cmnpsoju.rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = GiftWallActivity.rmykpgbt;
                GiftWallActivity giftWallActivity = this.rayksgxt;
                ((GiftWallViewModel) giftWallActivity.vrmdykex.getValue()).adhwqgfj(giftWallActivity.rmdnweqx.idynwqps);
                return cdhnwfbx.vmkneqpo;
            }
        });
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        cmdkheqj cmdkheqjVar2 = (cmdkheqj) adynwesg();
        cmdkheqjVar2.ameqpsol.setOnScrollChangeListener(new com.wanxing.module_main.ui.activity.wall.vmkneqpo(0, ref$IntRef, this));
    }

    public final void idywqpfx() {
        GiftWallViewModel giftWallViewModel = (GiftWallViewModel) this.vrmdykex.getValue();
        String str = this.irdyhqob;
        if (str != null) {
            giftWallViewModel.ivramyku(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_wall_gift, (ViewGroup) null, false);
        int i = R.id.barrier_view;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrier_view, constraintLayoutInflate) != null) {
            i = R.id.botom_bar;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.botom_bar, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                ivdykwfb ivdykwfbVarAdhwqgfj = ivdykwfb.adhwqgfj(viewIcdkqoxt);
                i = R.id.bottom_line;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                    i = R.id.nsvScroll;
                    NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
                    if (nestedScrollViewIcdkqoxt != null) {
                        i = R.id.rv_gift_wall;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_gift_wall, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.title_bar;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new cmdkheqj(constraintLayoutInflate, ivdykwfbVarAdhwqgfj, nestedScrollViewIcdkqoxt, recyclerViewIcdkqoxt, akeqsjxt.cmnpsoju.ameqpsol(viewIcdkqoxt2));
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
        this.irdyhqob = stringExtra;
        TextView textView = ((cmdkheqj) adynwesg()).ivramyku.cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
        String str = this.irdyhqob;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
        hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, str));
        ((cmdkheqj) adynwesg()).ivramyku.ikhwpfjl.setText(R.string.text_gift_honor_wall);
        cmdkheqj cmdkheqjVar = (cmdkheqj) adynwesg();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        RecyclerView recyclerView = cmdkheqjVar.rayksgxt;
        recyclerView.setLayoutManager(gridLayoutManager);
        GiftWallAdapter giftWallAdapter = this.rmdnweqx;
        recyclerView.setAdapter(giftWallAdapter);
        vdwqojbx vdwqojbxVarAmeqpsol = vdwqojbx.ameqpsol(getLayoutInflater());
        this.cmdkheqj = vdwqojbxVarAmeqpsol;
        vdwqojbxVarAmeqpsol.cmnpsoju.setText(R.string.text_gift_wall_title2);
        vdwqojbx vdwqojbxVar = this.cmdkheqj;
        if (vdwqojbxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
            throw null;
        }
        giftWallAdapter.imynwpfb(vdwqojbxVar.rayksgxt);
        View view = ((cmdkheqj) adynwesg()).ivramyku.ivramyku;
        view.setBackgroundResource(R.color.color_0e0b03);
        view.setAlpha(0.0f);
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((GiftWallViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ircdkpjt, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(ircdkpjt ircdkpjtVar) {
                ircdkpjt ircdkpjtVar2 = ircdkpjtVar;
                GiftWallActivity giftWallActivity = this.rayksgxt;
                vdwqojbx vdwqojbxVar2 = giftWallActivity.cmdkheqj;
                if (vdwqojbxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                float f = 72;
                myweqsfj.cmdkheqj(vdwqojbxVar2.adhwqgfj, ircdkpjtVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                vdwqojbx vdwqojbxVar3 = giftWallActivity.cmdkheqj;
                if (vdwqojbxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar3.ameqpsol.setText(ircdkpjtVar2.rayksgxt());
                vdwqojbx vdwqojbxVar4 = giftWallActivity.cmdkheqj;
                if (vdwqojbxVar4 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar4.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{ircdkpjtVar2.cmnpsoju()}, 1)));
                List listAmeqpsol = ircdkpjtVar2.ameqpsol();
                GiftWallAdapter giftWallAdapter2 = giftWallActivity.rmdnweqx;
                if (listAmeqpsol != null && listAmeqpsol.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) giftWallAdapter2).myweqsfj == null) {
                    giftWallAdapter2.rkepsjbu(ivknsgbu.rayksgxt(giftWallActivity.getLayoutInflater(), ((cmdkheqj) giftWallActivity.adynwesg()).rayksgxt).cmnpsoju);
                }
                giftWallAdapter2.vmnepjlt(ircdkpjtVar2.ameqpsol());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((GiftWallViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initView$4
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
        ((GiftWallViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.GiftWallActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                boolean z = !bool.booleanValue();
                GiftWallActivity giftWallActivity = this.rayksgxt;
                GiftWallActivity.mdkepoxu(giftWallActivity, z);
                GiftWallActivity.iadhwegf(giftWallActivity, false);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }
}