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
import com.example.common.widget.playresource.ChatAnimTypeEnum;
import com.example.common.widget.playresource.PlayMp4SvgaResourceView;
import com.example.module_net.response.UserBean;
import com.wanxing.module_main.ui.adapter.wall.MountWallAdapter;
import com.wanxing.module_main.ui.viewmodel.wall.MountViewModel;
import cqpsofjl.ameqpsol;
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
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rcmdsgjl;
import rcmqpgjt.ryqsgofu;
import vadyqpsf.ihpsofjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 */

public final class MountWallActivity extends BaseBindingActivity<ihpsofjb> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public vdwqojbx cmdkheqj;
    public final int ikhwpfjl = 4;
    public String irdyhqob;
    public final MountWallAdapter rmdnweqx;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public MountWallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(MountViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$special$$inlined$viewModels$default$3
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
        MountWallAdapter mountWallAdapter = new MountWallAdapter(4);
        ((com.chad.library.adapter.base.vmkneqpo) mountWallAdapter).rmkwqpsb = true;
        this.rmdnweqx = mountWallAdapter;
    }

    public static final void iadhwegf(MountWallActivity mountWallActivity, boolean z) {
        MountWallAdapter mountWallAdapter = mountWallActivity.rmdnweqx;
        if (z) {
            mountWallAdapter.keqpflxu();
            ((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.ameqpsol.setText(String.valueOf(mountWallAdapter.idynwqps.size()));
        } else {
            mountWallAdapter.irneqjbt();
        }
        hnqsgjbt.adhwqgfj(((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.cmnpsoju, z);
        hnqsgjbt.adhwqgfj(((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.ameqpsol, z);
        mountWallAdapter.ivknsgbu(z);
        ((ihpsofjb) mountWallActivity.adynwesg()).adhwqgfj.cmnpsoju.setText(z ? R.string.text_Cancel : R.string.text_select);
    }

    public static final void mdkepoxu(MountWallActivity mountWallActivity, boolean z) {
        ((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.rayksgxt.setEnabled(z);
        ((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.rayksgxt.setAlpha(z ? 1.0f : 0.5f);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$3, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$5, kotlin.jvm.internal.Lambda] */
    public final void iamhqsgx() {
        ihpsofjb ihpsofjbVar = (ihpsofjb) adynwesg();
        ihpsofjbVar.ivramyku.addOnScrollListener(new ikhwpfjl(((ihpsofjb) adynwesg()).adhwqgfj.ivramyku));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ihpsofjb) adynwesg()).adhwqgfj.adhwqgfj, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ihpsofjb) adynwesg()).adhwqgfj.cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                MountWallActivity mountWallActivity = this.rayksgxt;
                ConstraintLayout constraintLayout = ((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.botomBar.root");
                MountWallActivity.iadhwegf(mountWallActivity, !(constraintLayout.getVisibility() == 0));
                return cdhnwfbx.vmkneqpo;
            }
        });
        ?? r0 = new irckwqgf.cdhnwfbx<Integer, Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$3
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final cdhnwfbx invoke(Integer num, Boolean bool) {
                int iIntValue = ((Number) num).intValue();
                boolean zBooleanValue = bool.booleanValue();
                MountWallActivity mountWallActivity = this.rayksgxt;
                TextView textView = ((ihpsofjb) mountWallActivity.adynwesg()).cmnpsoju.ameqpsol;
                StringBuilder sbRmdnweqx = vrmdykex.rmdnweqx(iIntValue, "(", "/");
                sbRmdnweqx.append(mountWallActivity.ikhwpfjl);
                sbRmdnweqx.append(")");
                textView.setText(sbRmdnweqx.toString());
                MountWallActivity.mdkepoxu(mountWallActivity, !zBooleanValue);
                return cdhnwfbx.vmkneqpo;
            }
        };
        MountWallAdapter mountWallAdapter = this.rmdnweqx;
        mountWallAdapter.imykhjxu = r0;
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ihpsofjb) adynwesg()).cmnpsoju.rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = MountWallActivity.rmykpgbt;
                MountWallActivity mountWallActivity = this.rayksgxt;
                ((MountViewModel) mountWallActivity.vrmdykex.getValue()).ivramyku(mountWallActivity.rmdnweqx.idynwqps);
                return cdhnwfbx.vmkneqpo;
            }
        });
        mountWallAdapter.irneqjbt = new rmykpgbt<Integer, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Integer num) {
                com.example.common.widget.playresource.vmkneqpo vmkneqpoVar;
                String strIvramyku;
                String strIvramyku2;
                int iIntValue = ((Number) num).intValue();
                MountWallActivity mountWallActivity = this.rayksgxt;
                ryqsgofu.vmkneqpo vmkneqpoVar2 = (ryqsgofu.vmkneqpo) mountWallActivity.rmdnweqx.getItem(iIntValue);
                if (vmkneqpoVar2 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar2.ameqpsol(), Boolean.TRUE) : false) {
                    String strIvramyku3 = vmkneqpoVar2.ivramyku();
                    String strCmhnepox = strIvramyku3 != null ? rcmdsgjl.cmhnepox('.', strIvramyku3, "") : "";
                    String strIvramyku4 = vmkneqpoVar2.ivramyku();
                    String str = strIvramyku4 != null ? strIvramyku4 : "";
                    ChatAnimTypeEnum.adhwqgfj.getClass();
                    vmkneqpoVar = new com.example.common.widget.playresource.vmkneqpo(str, ChatAnimTypeEnum.vmkneqpo.vmkneqpo(strCmhnepox), new ameqpsol(mountWallActivity));
                } else {
                    String strCmhnepox2 = (vmkneqpoVar2 == null || (strIvramyku2 = vmkneqpoVar2.ivramyku()) == null) ? "" : rcmdsgjl.cmhnepox('.', strIvramyku2, "");
                    String str2 = (vmkneqpoVar2 == null || (strIvramyku = vmkneqpoVar2.ivramyku()) == null) ? "" : strIvramyku;
                    ChatAnimTypeEnum.adhwqgfj.getClass();
                    vmkneqpoVar = new com.example.common.widget.playresource.vmkneqpo(str2, ChatAnimTypeEnum.vmkneqpo.vmkneqpo(strCmhnepox2), (rayhgolt.cmnpsoju) null, 4, (kotlin.jvm.internal.rmykpgbt) null);
                }
                PlayMp4SvgaResourceView playMp4SvgaResourceView = ((ihpsofjb) mountWallActivity.adynwesg()).rayksgxt;
                playMp4SvgaResourceView.vmkneqpo();
                playMp4SvgaResourceView.cmnpsoju(vmkneqpoVar);
                return cdhnwfbx.vmkneqpo;
            }
        };
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        ihpsofjb ihpsofjbVar2 = (ihpsofjb) adynwesg();
        ihpsofjbVar2.ameqpsol.setOnScrollChangeListener(new com.wanxing.module_main.ui.activity.wall.vmkneqpo(3, ref$IntRef, this));
    }

    public final void idywqpfx() {
        MountViewModel mountViewModel = (MountViewModel) this.vrmdykex.getValue();
        String str = this.irdyhqob;
        if (str != null) {
            mountViewModel.rayksgxt(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_wall_mount_medal, (ViewGroup) null, false);
        int i = R.id.botom_bar;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.botom_bar, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            ivdykwfb ivdykwfbVarAdhwqgfj = ivdykwfb.adhwqgfj(viewIcdkqoxt);
            i = R.id.nsvScroll;
            NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
            if (nestedScrollViewIcdkqoxt != null) {
                i = R.id.preview_mount;
                PlayMp4SvgaResourceView playMp4SvgaResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_mount, constraintLayoutInflate);
                if (playMp4SvgaResourceViewIcdkqoxt != null) {
                    i = R.id.rv_mount_wall;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_mount_wall, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.title_bar;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            return new ihpsofjb(constraintLayoutInflate, ivdykwfbVarAdhwqgfj, nestedScrollViewIcdkqoxt, playMp4SvgaResourceViewIcdkqoxt, recyclerViewIcdkqoxt, akeqsjxt.cmnpsoju.ameqpsol(viewIcdkqoxt2));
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
        TextView textView = ((ihpsofjb) adynwesg()).adhwqgfj.cmnpsoju;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
        String str = this.irdyhqob;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("userId");
            throw null;
        }
        hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, str));
        ((ihpsofjb) adynwesg()).adhwqgfj.ikhwpfjl.setText(R.string.text_vehicle_honor_wall);
        ihpsofjb ihpsofjbVar = (ihpsofjb) adynwesg();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        RecyclerView recyclerView = ihpsofjbVar.ivramyku;
        recyclerView.setLayoutManager(gridLayoutManager);
        MountWallAdapter mountWallAdapter = this.rmdnweqx;
        recyclerView.setAdapter(mountWallAdapter);
        vdwqojbx vdwqojbxVarAmeqpsol = vdwqojbx.ameqpsol(getLayoutInflater());
        this.cmdkheqj = vdwqojbxVarAmeqpsol;
        vdwqojbxVarAmeqpsol.cmnpsoju.setText(R.string.text_vehicles_wall_title2);
        vdwqojbx vdwqojbxVar = this.cmdkheqj;
        if (vdwqojbxVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
            throw null;
        }
        mountWallAdapter.imynwpfb(vdwqojbxVar.rayksgxt);
        View view = ((ihpsofjb) adynwesg()).adhwqgfj.ivramyku;
        view.setBackgroundResource(R.color.color_040614);
        view.setAlpha(0.0f);
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((MountViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ryqsgofu, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(ryqsgofu ryqsgofuVar) {
                ryqsgofu ryqsgofuVar2 = ryqsgofuVar;
                MountWallActivity mountWallActivity = this.rayksgxt;
                vdwqojbx vdwqojbxVar2 = mountWallActivity.cmdkheqj;
                if (vdwqojbxVar2 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                float f = 72;
                myweqsfj.cmdkheqj(vdwqojbxVar2.adhwqgfj, ryqsgofuVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                vdwqojbx vdwqojbxVar3 = mountWallActivity.cmdkheqj;
                if (vdwqojbxVar3 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar3.ameqpsol.setText(ryqsgofuVar2.ameqpsol());
                vdwqojbx vdwqojbxVar4 = mountWallActivity.cmdkheqj;
                if (vdwqojbxVar4 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("headerBinding");
                    throw null;
                }
                vdwqojbxVar4.ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{ryqsgofuVar2.rayksgxt()}, 1)));
                List listCmnpsoju = ryqsgofuVar2.cmnpsoju();
                MountWallAdapter mountWallAdapter2 = mountWallActivity.rmdnweqx;
                if (listCmnpsoju != null && listCmnpsoju.isEmpty() && ((com.chad.library.adapter.base.vmkneqpo) mountWallAdapter2).myweqsfj == null) {
                    mountWallAdapter2.rkepsjbu(ivknsgbu.rayksgxt(mountWallActivity.getLayoutInflater(), ((ihpsofjb) mountWallActivity.adynwesg()).ivramyku).cmnpsoju);
                }
                mountWallAdapter2.vmnepjlt(ryqsgofuVar2.cmnpsoju());
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((MountViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initView$4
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
        ((MountViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.wall.MountWallActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                boolean z = !bool.booleanValue();
                MountWallActivity mountWallActivity = this.rayksgxt;
                MountWallActivity.mdkepoxu(mountWallActivity, z);
                MountWallActivity.iadhwegf(mountWallActivity, false);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }
}