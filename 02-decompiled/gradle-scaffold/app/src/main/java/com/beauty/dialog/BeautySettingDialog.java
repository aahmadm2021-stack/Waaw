package com.beauty.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager2.widget.ViewPager2;
import cmpsfbxt.vrmdykex;
import com.beauty.fragment.BeautyPageFragment;
import com.beauty.manager.BeautyManager;
import com.beauty.manager.BeautyResourceDownloader;
import com.beauty.model.BeautyItem;
import com.beauty.model.BeautyType;
import com.beauty.model.FilterItem;
import com.beauty.model.StickerItem;
import com.beauty.sp.BeautyStateManager;
import com.beauty.viewmodel.BeautySettingViewModel;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.log.L;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.gson.Gson;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.acmynblt;

public final class BeautySettingDialog extends BaseDialogFragment<cyknegbt.vmkneqpo> implements BeautyPageFragment.cmnpsoju {

    public static final vmkneqpo f٥٥٠٧vryhnwqf = new vmkneqpo(null);

    public BeautyManager f٥٥٠٨adhwqgfj;

    public Lambda f٥٥٠٩cmdkheqj;

    public BeautyItem f٥٥١٠ihpsofjb;

    public amdnobxt.vmkneqpo f٥٥١١ikhwpfjl;

    public final io.reactivex.disposables.vmkneqpo f٥٥١٢irdyhqob;

    public final ViewModelLazy f٥٥١٣ivramyku;

    public final String f٥٥١٤rayksgxt = "BeautySettingDialog";

    public final List<BeautyType> f٥٥١٥rmdnweqx;

    public BeautyType f٥٥١٦rmykpgbt;

    public final LinkedHashMap f٥٥١٧vrdkhpbx;

    public TabLayoutMediator f٥٥١٨vrmdykex;

    public static final class ameqpsol implements neqsfblt, ihpsofjb {

        public final /* synthetic */ rmykpgbt f٥٥١٩vmkneqpo;

        public ameqpsol(rmykpgbt rmykpgbtVar) {
            this.f٥٥١٩vmkneqpo = rmykpgbtVar;
        }

        @Override // androidx.lifecycle.neqsfblt
        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.f٥٥١٩vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.f٥٥١٩vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.f٥٥١٩vmkneqpo.hashCode();
        }

        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.f٥٥١٩vmkneqpo;
        }
    }

    public /* synthetic */ class cmnpsoju {

        public static final /* synthetic */ int[] f٥٥٢١vmkneqpo;

        static {
            int[] iArr = new int[BeautyType.values().length];
            try {
                iArr[BeautyType.BEAUTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BeautyType.QUALITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BeautyType.RESHAPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BeautyType.FILTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BeautyType.STICKER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f٥٥٢١vmkneqpo = iArr;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public BeautySettingDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.beauty.dialog.BeautySettingDialog$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final Object invoke() {
                return this;
            }
        };
        this.f٥٥١٣ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(BeautySettingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.beauty.dialog.BeautySettingDialog$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
        this.f٥٥١٢irdyhqob = new io.reactivex.disposables.vmkneqpo();
        BeautyType beautyType = BeautyType.BEAUTY;
        this.f٥٥١٥rmdnweqx = rachnptu.adhwqgfj(new BeautyType[]{beautyType, BeautyType.QUALITY, BeautyType.RESHAPE, BeautyType.FILTER, BeautyType.STICKER});
        this.f٥٥١٦rmykpgbt = beautyType;
        this.f٥٥١٧vrdkhpbx = new LinkedHashMap();
    }

    @Override // com.beauty.fragment.BeautyPageFragment.cmnpsoju
    public final void adynwesg(BeautyItem beautyItem) throws NoWhenBranchMatchedException {
        cdhnwfbx.adhwqgfj(beautyItem, "item");
        String str = this.f٥٥١٤rayksgxt;
        L.vmkneqpo(str, "========================================");
        L.vmkneqpo(str, "📌 onBeautyItemSelect 被调用");
        L.vmkneqpo(str, "   - 名称: " + getString(beautyItem.getNameRes()));
        L.vmkneqpo(str, "   - 类型: " + getString(beautyItem.getType().getTitleRes()));
        L.vmkneqpo(str, "   - isNone: " + beautyItem.isNone());
        L.vmkneqpo(str, "   - currentValue: " + beautyItem.getCurrentValue());
        L.vmkneqpo(str, "========================================");
        boolean zIsNone = beautyItem.isNone();
        LinkedHashMap linkedHashMap = this.f٥٥١٧vrdkhpbx;
        if (zIsNone) {
            this.f٥٥١٠ihpsofjb = null;
            linkedHashMap.remove(beautyItem.getType());
            Gson gson = BeautyStateManager.f٥٥٧٩vmkneqpo;
            BeautyType type = beautyItem.getType();
            cdhnwfbx.adhwqgfj(type, SessionDescription.ATTR_TYPE);
            LinkedHashMap linkedHashMapCmdkheqj = kotlin.collections.cmykqsjt.cmdkheqj(BeautyStateManager.rayksgxt());
            linkedHashMapCmdkheqj.remove(type.name());
            BeautyStateManager.ameqpsol().edit().putString("selected_items", BeautyStateManager.f٥٥٧٩vmkneqpo.toJson(linkedHashMapCmdkheqj)).apply();
            L.vmkneqpo("BeautyStateManager", "移除选中项: ".concat(StringExtKt.rayksgxt(type.getTitleRes())));
            int i = cmnpsoju.f٥٥٢١vmkneqpo[beautyItem.getType().ordinal()];
            if (i == 1) {
                for (BeautyItem beautyItem2 : imdwqblu.vmkneqpo.f١٠٠٠٧cmnpsoju) {
                    if (!beautyItem2.isNone()) {
                        beautyItem2.setCurrentValue(0.0f);
                        BeautyManager beautyManager = this.f٥٥٠٨adhwqgfj;
                        if (beautyManager == null) {
                            cdhnwfbx.vrdkhpbx("beautyManager");
                            throw null;
                        }
                        beautyManager.ivramyku(beautyItem2, 0.0f);
                    }
                }
            } else if (i == 2) {
                for (BeautyItem beautyItem3 : imdwqblu.vmkneqpo.f١٠٠٠٦ameqpsol) {
                    if (!beautyItem3.isNone()) {
                        float f = beautyItem3.isTwoWay() ? 0.5f : 0.0f;
                        beautyItem3.setCurrentValue(f);
                        BeautyManager beautyManager2 = this.f٥٥٠٨adhwqgfj;
                        if (beautyManager2 == null) {
                            cdhnwfbx.vrdkhpbx("beautyManager");
                            throw null;
                        }
                        beautyManager2.ivramyku(beautyItem3, f);
                    }
                }
            } else if (i == 3) {
                for (BeautyItem beautyItem4 : imdwqblu.vmkneqpo.f١٠٠٠٩rayksgxt) {
                    if (!beautyItem4.isNone()) {
                        float f2 = beautyItem4.isTwoWay() ? 0.5f : 0.0f;
                        beautyItem4.setCurrentValue(f2);
                        BeautyManager beautyManager3 = this.f٥٥٠٨adhwqgfj;
                        if (beautyManager3 == null) {
                            cdhnwfbx.vrdkhpbx("beautyManager");
                            throw null;
                        }
                        beautyManager3.ivramyku(beautyItem4, f2);
                    }
                }
            }
            L.vmkneqpo(str, "重置所有" + getString(beautyItem.getType().getTitleRes()) + "参数");
        } else {
            this.f٥٥١٠ihpsofjb = beautyItem;
            linkedHashMap.put(beautyItem.getType(), beautyItem);
            Gson gson2 = BeautyStateManager.f٥٥٧٩vmkneqpo;
            BeautyStateManager.ikhwpfjl(beautyItem.getType(), beautyItem);
            int currentValue = (int) (beautyItem.getCurrentValue() * 100);
            ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.setProgress(currentValue);
            ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٩cmdkheqj.setText(String.valueOf(currentValue));
            L.vmkneqpo(str, "设置SeekBar进度: " + currentValue + " (value=" + beautyItem.getCurrentValue() + ", 双向=" + beautyItem.isTwoWay() + "), 已保存到SP");
        }
        vcdkgjlt();
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() throws IllegalStateException, NoWhenBranchMatchedException, IllegalArgumentException {
        String str = this.f٥٥١٤rayksgxt;
        L.vmkneqpo(str, "bindData: 初始化美颜弹窗");
        boolean zCmnpsoju = BeautyResourceDownloader.cmnpsoju();
        ViewModelLazy viewModelLazy = this.f٥٥١٣ivramyku;
        if (zCmnpsoju) {
            L.vmkneqpo(str, "美颜资源已下载,直接初始化");
            iadhwegf();
        } else {
            ((BeautySettingViewModel) viewModelLazy.getValue()).ivramyku();
        }
        ((BeautySettingViewModel) viewModelLazy.getValue()).f٥٥٨١ivramyku.adhwqgfj(this, new ameqpsol(new rmykpgbt<acmynblt, kotlin.cdhnwfbx>() { // from class: com.beauty.dialog.BeautySettingDialog.bindData.1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                acmynblt acmynbltVar = (acmynblt) obj;
                String str2 = BeautyResourceDownloader.f٥٥٤٩vmkneqpo;
                String strAmeqpsol = acmynbltVar.ameqpsol();
                if (strAmeqpsol == null) {
                    strAmeqpsol = "";
                }
                BeautyResourceDownloader.f٥٥٤٦cmnpsoju = strAmeqpsol;
                String strCmnpsoju = acmynbltVar.cmnpsoju();
                BeautyResourceDownloader.f٥٥٤٩vmkneqpo = strCmnpsoju != null ? strCmnpsoju : "";
                BeautySettingDialog beautySettingDialog = BeautySettingDialog.this;
                L.vmkneqpo(beautySettingDialog.f٥٥١٤rayksgxt, "美颜资源未下载,开始下载");
                beautySettingDialog.mdkepoxu();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final float getDimAmount() {
        return 0.0f;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getGravity() {
        return 80;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getScreenHeightProportion() {
        return -2;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final float getScreenWidthProportion() {
        return 1.0f;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_beauty_setting, viewGroup, false);
        int i = R.id.control;
        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.control, linearLayoutInflate);
        if (linearLayoutIcdkqoxt != null) {
            i = R.id.downloadProgress;
            LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.downloadProgress, linearLayoutInflate);
            if (linearLayoutIcdkqoxt2 != null) {
                i = R.id.loading;
                ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.loading, linearLayoutInflate);
                if (progressBarIcdkqoxt != null) {
                    i = R.id.progress_download;
                    ProgressBar progressBarIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progress_download, linearLayoutInflate);
                    if (progressBarIcdkqoxt2 != null) {
                        i = R.id.seekbar_beauty;
                        SeekBar seekBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.seekbar_beauty, linearLayoutInflate);
                        if (seekBarIcdkqoxt != null) {
                            i = R.id.seekbarGroup;
                            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.seekbarGroup, linearLayoutInflate);
                            if (constraintLayoutIcdkqoxt != null) {
                                i = R.id.tab_beauty_types;
                                TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tab_beauty_types, linearLayoutInflate);
                                if (tabLayoutIcdkqoxt != null) {
                                    i = R.id.tv_download_progress;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_download_progress, linearLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.value;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.value, linearLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            i = R.id.vp_beauty_content;
                                            ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_beauty_content, linearLayoutInflate);
                                            if (viewPager2Icdkqoxt != null) {
                                                return new cyknegbt.vmkneqpo(linearLayoutInflate, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, progressBarIcdkqoxt, progressBarIcdkqoxt2, seekBarIcdkqoxt, constraintLayoutIcdkqoxt, tabLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewPager2Icdkqoxt);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void iadhwegf() throws IllegalStateException, NoWhenBranchMatchedException, IllegalArgumentException {
        LinkedHashMap linkedHashMap;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٠cmnpsoju.setVisibility(0);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٨ameqpsol.setVisibility(4);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٤rayksgxt.setVisibility(4);
        Lambda lambda = this.f٥٥٠٩cmdkheqj;
        if (lambda != null) {
            lambda.invoke();
        }
        List<BeautyType> list = this.f٥٥١٥rmdnweqx;
        amdnobxt.vmkneqpo vmkneqpoVar = new amdnobxt.vmkneqpo(this, list);
        this.f٥٥١١ikhwpfjl = vmkneqpoVar;
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٥rmdnweqx.setAdapter(vmkneqpoVar);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٥rmdnweqx.setUserInputEnabled(true);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٥rmdnweqx.setOffscreenPageLimit(list.size());
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٥rmdnweqx.registerOnPageChangeCallback(new com.beauty.dialog.ameqpsol(this));
        cyknegbt.vmkneqpo vmkneqpoVar2 = (cyknegbt.vmkneqpo) this.mBinding;
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(vmkneqpoVar2.f٩٤٠٧vrmdykex, vmkneqpoVar2.f٩٤٠٥rmdnweqx, new com.beauty.dialog.vmkneqpo(this, 0));
        this.f٥٥١٨vrmdykex = tabLayoutMediator;
        tabLayoutMediator.attach();
        String str = this.f٥٥١٤rayksgxt;
        L.vmkneqpo(str, "TabLayout初始化完成");
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.setMax(100);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.setOnSeekBarChangeListener(new com.beauty.dialog.cmnpsoju(this));
        vcdkgjlt();
        L.vmkneqpo(str, "========================================");
        L.vmkneqpo(str, "开始恢复上次的美颜状态");
        Iterator it = BeautyStateManager.vmkneqpo().entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.f٥٥١٧vrdkhpbx;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put((BeautyType) entry.getKey(), (BeautyItem) entry.getValue());
        }
        FilterItem filterItemCmnpsoju = BeautyStateManager.cmnpsoju();
        if (filterItemCmnpsoju != null) {
            Iterator it2 = imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku.iterator();
            while (it2.hasNext()) {
                ((FilterItem) it2.next()).setSelected(false);
            }
            Iterator it3 = imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku.iterator();
            do {
                if (!it3.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it3.next();
            } while (!cdhnwfbx.vmkneqpo(((FilterItem) next4).getPath(), filterItemCmnpsoju.getPath()));
            FilterItem filterItem = (FilterItem) next4;
            if (filterItem != null) {
                filterItem.setSelected(true);
                L.vmkneqpo(str, "恢复滤镜选中状态: " + getString(filterItem.getNameRes()));
            }
        } else {
            Iterator it4 = imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku.iterator();
            while (it4.hasNext()) {
                ((FilterItem) it4.next()).setSelected(false);
            }
            Iterator it5 = imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku.iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (((FilterItem) next).getPath().length() != 0);
            FilterItem filterItem2 = (FilterItem) next;
            if (filterItem2 != null) {
                filterItem2.setSelected(true);
            }
        }
        StickerItem stickerItemIvramyku = BeautyStateManager.ivramyku();
        if (stickerItemIvramyku != null) {
            Iterator it6 = imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj.iterator();
            while (it6.hasNext()) {
                ((StickerItem) it6.next()).setSelected(false);
            }
            Iterator it7 = imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj.iterator();
            do {
                if (!it7.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it7.next();
            } while (!cdhnwfbx.vmkneqpo(((StickerItem) next3).getPath(), stickerItemIvramyku.getPath()));
            StickerItem stickerItem = (StickerItem) next3;
            if (stickerItem != null) {
                stickerItem.setSelected(true);
                L.vmkneqpo(str, "恢复贴纸选中状态: " + getString(stickerItem.getNameRes()));
            }
        } else {
            Iterator it8 = imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj.iterator();
            while (it8.hasNext()) {
                ((StickerItem) it8.next()).setSelected(false);
            }
            Iterator it9 = imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj.iterator();
            do {
                if (!it9.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it9.next();
            } while (((StickerItem) next2).getPath().length() != 0);
            StickerItem stickerItem2 = (StickerItem) next2;
            if (stickerItem2 != null) {
                stickerItem2.setSelected(true);
            }
        }
        BeautyItem beautyItem = (BeautyItem) linkedHashMap.get(this.f٥٥١٦rmykpgbt);
        this.f٥٥١٠ihpsofjb = beautyItem;
        if (beautyItem != null) {
            BeautyItem beautyItem2 = beautyItem.isNone() ? null : beautyItem;
            if (beautyItem2 != null) {
                int currentValue = (int) (beautyItem2.getCurrentValue() * 100);
                ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.setProgress(currentValue);
                ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٩cmdkheqj.setText(String.valueOf(currentValue));
                String string = getString(beautyItem2.getNameRes());
                float currentValue2 = beautyItem2.getCurrentValue();
                boolean zIsTwoWay = beautyItem2.isTwoWay();
                StringBuilder sbRmykpgbt = vrmdykex.rmykpgbt(currentValue, "恢复当前类型SeekBar: ", string, ", progress=", " (value=");
                sbRmykpgbt.append(currentValue2);
                sbRmykpgbt.append(", 双向=");
                sbRmykpgbt.append(zIsTwoWay);
                sbRmykpgbt.append(")");
                L.vmkneqpo(str, sbRmykpgbt.toString());
            }
        }
        vcdkgjlt();
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٥rmdnweqx.post(new acynesft.vmkneqpo(this, 9));
        L.vmkneqpo(str, "美颜状态恢复完成");
        L.vmkneqpo(str, "========================================");
    }

    @Override // com.beauty.fragment.BeautyPageFragment.cmnpsoju
    public final void ivcywqou(FilterItem filterItem) {
        cdhnwfbx.adhwqgfj(filterItem, "filter");
        L.vmkneqpo(this.f٥٥١٤rayksgxt, rayksgxt.rmykpgbt("选中滤镜: ", getString(filterItem.getNameRes())));
        BeautyManager beautyManager = this.f٥٥٠٨adhwqgfj;
        if (beautyManager == null) {
            cdhnwfbx.vrdkhpbx("beautyManager");
            throw null;
        }
        beautyManager.ameqpsol(filterItem);
        if (filterItem.getPath().length() == 0) {
            BeautyStateManager.adhwqgfj(null);
        } else {
            BeautyStateManager.adhwqgfj(filterItem);
        }
    }

    public final void mdkepoxu() {
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٠cmnpsoju.setVisibility(4);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٨ameqpsol.setVisibility(0);
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠٤rayksgxt.setVisibility(4);
        String str = BeautyResourceDownloader.f٥٥٤٩vmkneqpo;
        BeautyResourceDownloader.vmkneqpo(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.beauty.dialog.BeautySettingDialog$startDownloadResource$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                BeautySettingDialog beautySettingDialog = this.f٥٥٢٤rayksgxt;
                if (!beautySettingDialog.isAdded() || beautySettingDialog.getContext() == null) {
                    L.vmkneqpo(beautySettingDialog.f٥٥١٤rayksgxt, "Fragment 已销毁，忽略下载进度回调");
                } else {
                    ((cyknegbt.vmkneqpo) ((BaseDialogFragment) beautySettingDialog).mBinding).f٩٤٠٣ivramyku.setProgress(iIntValue);
                    ((cyknegbt.vmkneqpo) ((BaseDialogFragment) beautySettingDialog).mBinding).f٩٤٠٢irdyhqob.setText(beautySettingDialog.getString(R.string.beauty_downloading) + " " + iIntValue + "%");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.beauty.dialog.BeautySettingDialog$startDownloadResource$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                int iIntValue = ((Number) obj).intValue();
                BeautySettingDialog beautySettingDialog = this.f٥٥٢٥rayksgxt;
                if (!beautySettingDialog.isAdded() || beautySettingDialog.getContext() == null) {
                    L.vmkneqpo(beautySettingDialog.f٥٥١٤rayksgxt, "Fragment 已销毁，忽略解压进度回调");
                } else {
                    ((cyknegbt.vmkneqpo) ((BaseDialogFragment) beautySettingDialog).mBinding).f٩٤٠٣ivramyku.setProgress(iIntValue);
                    ((cyknegbt.vmkneqpo) ((BaseDialogFragment) beautySettingDialog).mBinding).f٩٤٠٢irdyhqob.setText(beautySettingDialog.getString(R.string.beauty_unziping) + " " + iIntValue + "%");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.beauty.dialog.BeautySettingDialog$startDownloadResource$3
            {
                super(1);
            }

            public final Object invoke(Object obj) throws IllegalStateException, NoWhenBranchMatchedException, IllegalArgumentException {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                BeautySettingDialog beautySettingDialog = this.f٥٥٢٦rayksgxt;
                boolean zIsAdded = beautySettingDialog.isAdded();
                String str2 = beautySettingDialog.f٥٥١٤rayksgxt;
                if (!zIsAdded || beautySettingDialog.getContext() == null) {
                    L.vmkneqpo(str2, "Fragment 已销毁，忽略下载结果回调");
                } else if (zBooleanValue) {
                    L.vmkneqpo(str2, "✅ 美颜资源下载成功");
                    beautySettingDialog.iadhwegf();
                } else {
                    L.ameqpsol(str2, "❌ 美颜资源下载失败");
                    ((cyknegbt.vmkneqpo) ((BaseDialogFragment) beautySettingDialog).mBinding).f٩٤٠٢irdyhqob.setText(beautySettingDialog.getString(R.string.beauty_download_fail));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, this.f٥٥١٢irdyhqob);
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        if (BeautyResourceDownloader.f٥٥٤٨rayksgxt) {
            io.reactivex.disposables.vmkneqpo vmkneqpoVar = BeautyResourceDownloader.f٥٥٤٧ivramyku;
            if (vmkneqpoVar != null) {
                vmkneqpoVar.rayksgxt();
            }
            BeautyResourceDownloader.f٥٥٤٨rayksgxt = false;
            L.vmkneqpo("BeautyResourceDownloader", "下载已暂停");
        }
        this.f٥٥١٢irdyhqob.rayksgxt();
        if (this.f٥٥١١ikhwpfjl != null) {
            int size = this.f٥٥١٥rmdnweqx.size();
            for (int i = 0; i < size; i++) {
                amdnobxt.vmkneqpo vmkneqpoVar2 = this.f٥٥١١ikhwpfjl;
                if (vmkneqpoVar2 == null) {
                    cdhnwfbx.vrdkhpbx("pagerAdapter");
                    throw null;
                }
                BeautyPageFragment beautyPageFragment = (BeautyPageFragment) vmkneqpoVar2.f١٨٤ivramyku.get(Integer.valueOf(i));
                if (beautyPageFragment != null) {
                    beautyPageFragment.irmysgfb(null);
                }
            }
        }
        TabLayoutMediator tabLayoutMediator = this.f٥٥١٨vrmdykex;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.f٥٥١٠ihpsofjb = null;
        this.f٥٥١٧vrdkhpbx.clear();
        L.vmkneqpo(this.f٥٥١٤rayksgxt, "onDestroyView: 清理资源");
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x003d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x006a, please report this as an issue */
    public final void vcdkgjlt() throws NoWhenBranchMatchedException {
        boolean z;
        String str;
        BeautyItem beautyItem;
        int i = cmnpsoju.f٥٥٢١vmkneqpo[this.f٥٥١٦rmykpgbt.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            BeautyItem beautyItem2 = this.f٥٥١٠ihpsofjb;
            if (beautyItem2 != null) {
                z = !beautyItem2.isNone();
            }
            str = this.f٥٥١٤rayksgxt;
            if (z) {
                ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠١ikhwpfjl.setVisibility(4);
                L.vmkneqpo(str, "❌ 隐藏SeekBar: " + getString(this.f٥٥١٦rmykpgbt.getTitleRes()));
                return;
            }
            ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠١ikhwpfjl.setVisibility(0);
            beautyItem = this.f٥٥١٠ihpsofjb;
            if (beautyItem != null) {
                L.vmkneqpo(str, "✅ 显示SeekBar: " + getString(beautyItem.getNameRes()) + ", progress=" + ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.getProgress());
            }
        }
        if (i != 4 && i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        z = false;
        str = this.f٥٥١٤rayksgxt;
        if (z) {
            ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠١ikhwpfjl.setVisibility(4);
            L.vmkneqpo(str, "❌ 隐藏SeekBar: " + getString(this.f٥٥١٦rmykpgbt.getTitleRes()));
            return;
        }
        ((cyknegbt.vmkneqpo) this.mBinding).f٩٤٠١ikhwpfjl.setVisibility(0);
        beautyItem = this.f٥٥١٠ihpsofjb;
        if (beautyItem != null) {
            L.vmkneqpo(str, "✅ 显示SeekBar: " + getString(beautyItem.getNameRes()) + ", progress=" + ((cyknegbt.vmkneqpo) this.mBinding).f٩٣٩٧adhwqgfj.getProgress());
        }
    }

    @Override // com.beauty.fragment.BeautyPageFragment.cmnpsoju
    public final void vmnepjlt(StickerItem stickerItem) {
        cdhnwfbx.adhwqgfj(stickerItem, "sticker");
        L.vmkneqpo(this.f٥٥١٤rayksgxt, rayksgxt.rmykpgbt("选中贴纸: ", getString(stickerItem.getNameRes())));
        BeautyManager beautyManager = this.f٥٥٠٨adhwqgfj;
        if (beautyManager == null) {
            cdhnwfbx.vrdkhpbx("beautyManager");
            throw null;
        }
        beautyManager.rayksgxt(stickerItem);
        if (stickerItem.getPath().length() == 0) {
            BeautyStateManager.vrmdykex(null);
        } else {
            BeautyStateManager.vrmdykex(stickerItem);
        }
    }
}