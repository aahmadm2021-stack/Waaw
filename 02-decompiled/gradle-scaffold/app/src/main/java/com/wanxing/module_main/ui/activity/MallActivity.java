package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.fragment.mall.MallGoodsFragment;
import com.wanxing.module_main.ui.viewmodel.MallViewModel;
import java.util.ArrayList;
import java.util.List;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: voiceroom
 */

public final class MallActivity extends BaseActivity<radynpso.vrmdykex> implements com.wanxing.module_main.ui.adapter.irdyhqob.vmkneqpo {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public final ArrayList cmdkheqj;
    public final PagerSnapHelper ihpsofjb;
    public final List<ResourceGoodsType> irdyhqob;
    public final int rmdnweqx;
    public final com.wanxing.module_main.ui.adapter.irdyhqob rmykpgbt;
    public final ViewModelLazy vrmdykex;

    public static final class ameqpsol implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class cmnpsoju extends ViewPager2.OnPageChangeCallback {
        public cmnpsoju() {
        }

        public final void onPageSelected(int i) {
            super.onPageSelected(i);
            int i2 = MallActivity.vrdkhpbx;
            MallActivity mallActivity = MallActivity.this;
            Integer num = (Integer) mallActivity.dkqsgfxu().ikhwpfjl.rayksgxt();
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue();
            int iRkepsjbu = kotlin.collections.neqsfblt.rkepsjbu(mallActivity.irdyhqob, mallActivity.dkqsgfxu().adhwqgfj.rayksgxt());
            if (iRkepsjbu == i) {
                return;
            }
            int i3 = iRkepsjbu > i ? iIntValue - 1 : iIntValue + 1;
            mallActivity.dkqsgfxu().ikhwpfjl.ihpsofjb(Integer.valueOf(i3));
            mallActivity.adynwesg().ameqpsol.smoothScrollToPosition(i3);
            com.wanxing.module_main.ui.adapter.irdyhqob irdyhqobVar = mallActivity.rmykpgbt;
            irdyhqobVar.ikhwpfjl.ihpsofjb(Integer.valueOf(i));
            irdyhqobVar.notifyDataSetChanged();
        }
    }

    public static final class vmkneqpo extends RecyclerView.ItemDecoration {
        public final int ameqpsol;
        public final int cmnpsoju;
        public final int vmkneqpo;

        public vmkneqpo() {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            this.vmkneqpo = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_75dp);
            this.cmnpsoju = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_30dp);
            this.ameqpsol = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_23dp);
        }

        public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(c, "c");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            int width = parent.getWidth() / 2;
            keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb(parent).iterator();
            while (true) {
                keqpflxu keqpflxuVar = it;
                if (!keqpflxuVar.hasNext()) {
                    return;
                }
                View view = (View) keqpflxuVar.next();
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(0.0f);
                int left = view.getLeft();
                int i = this.vmkneqpo;
                int i2 = i / 2;
                float fAbs = Math.abs((left + i2) - width);
                float fVmkneqpo = cmyqfblx.vryhnwqf.vmkneqpo(fAbs / (i * 2), 0.0f, 1.0f);
                float f = 1.0f - (0.28f * fVmkneqpo);
                view.setScaleX(f);
                view.setScaleY(f);
                view.setAlpha(1.0f - (fVmkneqpo * 0.5f));
                view.setTranslationY(fAbs < ((float) i2) ? this.cmnpsoju : this.ameqpsol);
            }
        }
    }

    public MallActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(MallViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.MallActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.MallActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.MallActivity$special$$inlined$viewModels$default$3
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
        Iterable iterableAdhwqgfj = kotlin.collections.rachnptu.adhwqgfj(ResourceGoodsType.vrmdykex, ResourceGoodsType.irdyhqob, ResourceGoodsType.cmdkheqj, ResourceGoodsType.rmdnweqx, ResourceGoodsType.rmykpgbt, ResourceGoodsType.ihpsofjb);
        this.irdyhqob = iterableAdhwqgfj;
        Iterable<ResourceGoodsType> iterable = iterableAdhwqgfj;
        ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable, 10));
        for (ResourceGoodsType type : iterable) {
            MallGoodsFragment.vrdkhpbx.getClass();
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(type, "type");
            MallGoodsFragment mallGoodsFragment = new MallGoodsFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("type", type);
            mallGoodsFragment.setArguments(bundle);
            arrayList.add(mallGoodsFragment);
        }
        this.cmdkheqj = arrayList;
        this.rmdnweqx = 7000;
        this.rmykpgbt = new com.wanxing.module_main.ui.adapter.irdyhqob(this.irdyhqob, this, 7000);
        this.ihpsofjb = new PagerSnapHelper();
    }

    public final MallViewModel dkqsgfxu() {
        return (MallViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_activity_mall, (ViewGroup) null, false);
        int i = R.id.iv_back;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.magic_indicator;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.magic_indicator, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.sbv_title_bar;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.tv_mall_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mall_title, constraintLayoutInflate) != null) {
                        i = R.id.view_mall_item;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_mall_item, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            i = R.id.viewpager;
                            ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                            if (viewPager2Icdkqoxt != null) {
                                return new radynpso.vrmdykex(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, viewPager2Icdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vcdkgjlt();
        adynwesg().adhwqgfj.setAdapter(new com.wanxing.module_main.ui.adapter.ikhwpfjl(this, this.cmdkheqj));
        RecyclerView recyclerView = adynwesg().ameqpsol;
        recyclerView.setOverScrollMode(2);
        recyclerView.addItemDecoration(new vmkneqpo());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        com.wanxing.module_main.ui.adapter.irdyhqob irdyhqobVar = this.rmykpgbt;
        recyclerView.setAdapter(irdyhqobVar);
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        int iAmeqpsol = (com.example.common.utils.ikhwpfjl.ameqpsol() - ((int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_75dp))) / 2;
        recyclerView.setPadding(iAmeqpsol, 0, iAmeqpsol, 0);
        this.ihpsofjb.attachToRecyclerView(recyclerView);
        radynpso.vrmdykex vrmdykexVarAdynwesg = adynwesg();
        vrmdykexVarAdynwesg.ameqpsol.addOnScrollListener(new ircmdwst(this));
        irdyhqobVar.onAttachedToRecyclerView(adynwesg().ameqpsol);
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<ResourceGoodsType, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.MallActivity$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ResourceGoodsType resourceGoodsType) {
                ResourceGoodsType resourceGoodsType2 = resourceGoodsType;
                if (resourceGoodsType2 != null) {
                    MallActivity mallActivity = this.rayksgxt;
                    mallActivity.adynwesg().adhwqgfj.setCurrentItem(mallActivity.irdyhqob.indexOf(resourceGoodsType2));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ikhwpfjl.ihpsofjb(Integer.valueOf(this.rmdnweqx / 2));
        radynpso.vrmdykex vrmdykexVarAdynwesg2 = adynwesg();
        Integer num = (Integer) dkqsgfxu().ikhwpfjl.rayksgxt();
        if (num == null) {
            num = 0;
        }
        vrmdykexVarAdynwesg2.ameqpsol.scrollToPosition(num.intValue());
        adynwesg().adhwqgfj.setCurrentItem(0);
        radynpso.vrmdykex vrmdykexVarAdynwesg3 = adynwesg();
        vrmdykexVarAdynwesg3.adhwqgfj.setOffscreenPageLimit(this.irdyhqob.size());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.MallActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        radynpso.vrmdykex vrmdykexVarAdynwesg = adynwesg();
        vrmdykexVarAdynwesg.adhwqgfj.registerOnPageChangeCallback(new cmnpsoju());
    }

    @Override // com.wanxing.module_main.ui.adapter.irdyhqob.vmkneqpo
    public final void vrmdykex(int i) {
        adynwesg().ameqpsol.smoothScrollToPosition(i);
        androidx.lifecycle.rweobxtu<ResourceGoodsType> rweobxtuVar = dkqsgfxu().adhwqgfj;
        List<ResourceGoodsType> list = this.irdyhqob;
        rweobxtuVar.ihpsofjb(list.get(i % list.size()));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }
}