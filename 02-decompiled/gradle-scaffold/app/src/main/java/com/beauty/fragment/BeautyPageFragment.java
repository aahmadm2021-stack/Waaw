package com.beauty.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import amdnobxt.adhwqgfj;
import amdnobxt.ivramyku;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beauty.model.BeautyItem;
import com.beauty.model.BeautyType;
import com.beauty.model.FilterItem;
import com.beauty.model.StickerItem;
import com.beauty.widget.NestedScrollRecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.log.L;
import com.voiceroom.base.BaseFragment;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.reflect.cdhnwfbx;

public final class BeautyPageFragment extends BaseFragment<cyknegbt.cmnpsoju> {

    public static final vmkneqpo f٥٥٣١irdyhqob = new vmkneqpo(null);

    public BeautyType f٥٥٣٢ikhwpfjl = BeautyType.BEAUTY;

    public cmnpsoju f٥٥٣٣vrmdykex;

    public /* synthetic */ class ameqpsol {

        public static final /* synthetic */ int[] f٥٥٣٤vmkneqpo;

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
            f٥٥٣٤vmkneqpo = iArr;
        }
    }

    public interface cmnpsoju {
        void adynwesg(BeautyItem beautyItem);

        void ivcywqou(FilterItem filterItem);

        void vmnepjlt(StickerItem stickerItem);
    }

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_beauty_page, (ViewGroup) null, false);
        NestedScrollRecyclerView nestedScrollRecyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_beauty_items, constraintLayoutInflate);
        if (nestedScrollRecyclerViewIcdkqoxt != null) {
            return new cyknegbt.cmnpsoju(constraintLayoutInflate, nestedScrollRecyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_beauty_items)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ircdkpjt(BeautyItem beautyItem) {
        int i;
        L.vmkneqpo("BeautyPageFragment", "restoreSelectedItem: beautyType=" + getString(this.f٥٥٣٢ikhwpfjl.getTitleRes()) + ", item=" + (beautyItem != null ? getString(beautyItem.getNameRes()) : null));
        int i2 = ameqpsol.f٥٥٣٤vmkneqpo[this.f٥٥٣٢ikhwpfjl.ordinal()];
        int i3 = 0;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            if (i2 == 4) {
                RecyclerView.Adapter adapter = ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.getAdapter();
                ivramyku ivramykuVar = adapter instanceof ivramyku ? (ivramyku) adapter : null;
                if (ivramykuVar != null) {
                    ivramykuVar.notifyDataSetChanged();
                }
                imdwqblu.vmkneqpo vmkneqpoVar = imdwqblu.vmkneqpo.f١٠٠١٠vmkneqpo;
                Iterator it = imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((FilterItem) it.next()).isSelected()) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.scrollToPosition(i3);
                    L.vmkneqpo("BeautyPageFragment", "滚动到滤镜位置: " + i3);
                    return;
                }
                return;
            }
            if (i2 != 5) {
                return;
            }
            RecyclerView.Adapter adapter2 = ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.getAdapter();
            adhwqgfj adhwqgfjVar = adapter2 instanceof adhwqgfj ? (adhwqgfj) adapter2 : null;
            if (adhwqgfjVar != null) {
                adhwqgfjVar.notifyDataSetChanged();
            }
            imdwqblu.vmkneqpo vmkneqpoVar2 = imdwqblu.vmkneqpo.f١٠٠١٠vmkneqpo;
            Iterator it2 = imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((StickerItem) it2.next()).isSelected()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.scrollToPosition(i3);
                L.vmkneqpo("BeautyPageFragment", "滚动到贴纸位置: " + i3);
                return;
            }
            return;
        }
        if (beautyItem != null) {
            RecyclerView.Adapter adapter3 = ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.getAdapter();
            amdnobxt.ameqpsol ameqpsolVar = adapter3 instanceof amdnobxt.ameqpsol ? (amdnobxt.ameqpsol) adapter3 : null;
            if (ameqpsolVar != null) {
                Iterator it3 = ameqpsolVar.f١٦٨rayksgxt.iterator();
                int i4 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((BeautyItem) it3.next()).getKey(), beautyItem.getKey())) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1 && i4 != (i = ameqpsolVar.f١٦٦ikhwpfjl)) {
                    ameqpsolVar.f١٦٦ikhwpfjl = i4;
                    ameqpsolVar.notifyItemChanged(i);
                    ameqpsolVar.notifyItemChanged(ameqpsolVar.f١٦٦ikhwpfjl);
                    L.vmkneqpo(ameqpsolVar.f١٦٥adhwqgfj, "设置选中项: " + StringExtKt.rayksgxt(beautyItem.getNameRes()) + ", position=" + i4);
                }
            }
            int i5 = ameqpsol.f٥٥٣٤vmkneqpo[this.f٥٥٣٢ikhwpfjl.ordinal()];
            if (i5 == 1) {
                imdwqblu.vmkneqpo vmkneqpoVar3 = imdwqblu.vmkneqpo.f١٠٠١٠vmkneqpo;
                Iterator it4 = imdwqblu.vmkneqpo.f١٠٠٠٧cmnpsoju.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((BeautyItem) it4.next()).getKey(), beautyItem.getKey())) {
                        break;
                    } else {
                        i3++;
                    }
                }
            } else if (i5 == 2) {
                imdwqblu.vmkneqpo vmkneqpoVar4 = imdwqblu.vmkneqpo.f١٠٠١٠vmkneqpo;
                Iterator it5 = imdwqblu.vmkneqpo.f١٠٠٠٦ameqpsol.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((BeautyItem) it5.next()).getKey(), beautyItem.getKey())) {
                        break;
                    } else {
                        i3++;
                    }
                }
            } else if (i5 == 3) {
                imdwqblu.vmkneqpo vmkneqpoVar5 = imdwqblu.vmkneqpo.f١٠٠١٠vmkneqpo;
                Iterator it6 = imdwqblu.vmkneqpo.f١٠٠٠٩rayksgxt.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((BeautyItem) it6.next()).getKey(), beautyItem.getKey())) {
                        break;
                    } else {
                        i3++;
                    }
                }
            } else {
                i3 = -1;
                break;
            }
            if (i3 != -1) {
                ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.scrollToPosition(i3);
                L.vmkneqpo("BeautyPageFragment", "滚动到位置: " + i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void irmysgfb(cmnpsoju cmnpsojuVar) {
        this.f٥٥٣٣vrmdykex = cmnpsojuVar;
        L.vmkneqpo("BeautyPageFragment", "setOnItemSelectListener: beautyType=" + getString(this.f٥٥٣٢ikhwpfjl.getTitleRes()) + ", listener=" + (cmnpsojuVar != null ? "已设置" : "已清除"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vknwsglu() throws IllegalStateException, IllegalArgumentException {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("beauty_type") : null;
        BeautyType beautyType = serializable instanceof BeautyType ? (BeautyType) serializable : null;
        if (beautyType == null) {
            beautyType = BeautyType.BEAUTY;
        }
        this.f٥٥٣٢ikhwpfjl = beautyType;
        L.vmkneqpo("BeautyPageFragment", "initView: beautyType=" + getString(beautyType.getTitleRes()));
        ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        L.vmkneqpo("BeautyPageFragment", "setupRecyclerView: beautyType=" + getString(this.f٥٥٣٢ikhwpfjl.getTitleRes()));
        int i = ameqpsol.f٥٥٣٤vmkneqpo[this.f٥٥٣٢ikhwpfjl.ordinal()];
        if (i == 1) {
            ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setAdapter(new amdnobxt.ameqpsol(imdwqblu.vmkneqpo.f١٠٠٠٧cmnpsoju, new irckwqgf.rmykpgbt<BeautyItem, kotlin.cdhnwfbx>() { // from class: com.beauty.fragment.BeautyPageFragment$setupRecyclerView$adapter$1
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.beauty.fragment.BeautyPageFragment] */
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
                public final Object invoke(Object obj) {
                    BeautyItem beautyItem = (BeautyItem) obj;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(beautyItem, "item");
                    int nameRes = beautyItem.getNameRes();
                    ?? r1 = this.f٥٥٣٥rayksgxt;
                    L.vmkneqpo("BeautyPageFragment", "美颜子项点击: " + r1.getString(nameRes));
                    BeautyPageFragment.cmnpsoju cmnpsojuVar = r1.f٥٥٣٣vrmdykex;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.adynwesg(beautyItem);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else if (i == 2) {
            ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setAdapter(new amdnobxt.ameqpsol(imdwqblu.vmkneqpo.f١٠٠٠٦ameqpsol, new irckwqgf.rmykpgbt<BeautyItem, kotlin.cdhnwfbx>() { // from class: com.beauty.fragment.BeautyPageFragment$setupRecyclerView$adapter$2
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.beauty.fragment.BeautyPageFragment] */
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
                public final Object invoke(Object obj) {
                    BeautyItem beautyItem = (BeautyItem) obj;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(beautyItem, "item");
                    int nameRes = beautyItem.getNameRes();
                    ?? r1 = this.f٥٥٣٦rayksgxt;
                    L.vmkneqpo("BeautyPageFragment", "画质子项点击: " + r1.getString(nameRes));
                    BeautyPageFragment.cmnpsoju cmnpsojuVar = r1.f٥٥٣٣vrmdykex;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.adynwesg(beautyItem);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else if (i == 3) {
            ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setAdapter(new amdnobxt.ameqpsol(imdwqblu.vmkneqpo.f١٠٠٠٩rayksgxt, new irckwqgf.rmykpgbt<BeautyItem, kotlin.cdhnwfbx>() { // from class: com.beauty.fragment.BeautyPageFragment$setupRecyclerView$adapter$3
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.beauty.fragment.BeautyPageFragment] */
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
                public final Object invoke(Object obj) {
                    BeautyItem beautyItem = (BeautyItem) obj;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(beautyItem, "item");
                    int nameRes = beautyItem.getNameRes();
                    ?? r1 = this.f٥٥٣٧rayksgxt;
                    L.vmkneqpo("BeautyPageFragment", "美型子项点击: " + r1.getString(nameRes));
                    BeautyPageFragment.cmnpsoju cmnpsojuVar = r1.f٥٥٣٣vrmdykex;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.adynwesg(beautyItem);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else if (i == 4) {
            ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setAdapter(new ivramyku(imdwqblu.vmkneqpo.f١٠٠٠٨ivramyku, new irckwqgf.rmykpgbt<FilterItem, kotlin.cdhnwfbx>() { // from class: com.beauty.fragment.BeautyPageFragment$setupRecyclerView$adapter$4
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.beauty.fragment.BeautyPageFragment] */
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
                public final Object invoke(Object obj) {
                    FilterItem filterItem = (FilterItem) obj;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(filterItem, "filter");
                    int nameRes = filterItem.getNameRes();
                    ?? r1 = this.f٥٥٣٨rayksgxt;
                    L.vmkneqpo("BeautyPageFragment", "滤镜点击: " + r1.getString(nameRes));
                    BeautyPageFragment.cmnpsoju cmnpsojuVar = r1.f٥٥٣٣vrmdykex;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.ivcywqou(filterItem);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else if (i == 5) {
            ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.setAdapter(new adhwqgfj(imdwqblu.vmkneqpo.f١٠٠٠٥adhwqgfj, new irckwqgf.rmykpgbt<StickerItem, kotlin.cdhnwfbx>() { // from class: com.beauty.fragment.BeautyPageFragment$setupRecyclerView$adapter$5
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [androidx.fragment.app.Fragment, com.beauty.fragment.BeautyPageFragment] */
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
                public final Object invoke(Object obj) {
                    StickerItem stickerItem = (StickerItem) obj;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(stickerItem, "sticker");
                    int nameRes = stickerItem.getNameRes();
                    ?? r1 = this.f٥٥٣٩rayksgxt;
                    L.vmkneqpo("BeautyPageFragment", "贴纸点击: " + r1.getString(nameRes));
                    BeautyPageFragment.cmnpsoju cmnpsojuVar = r1.f٥٥٣٣vrmdykex;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.vmnepjlt(stickerItem);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        }
        RecyclerView.Adapter adapter = ((cyknegbt.cmnpsoju) vrahqpbl()).f٩٣٨٧cmnpsoju.getAdapter();
        L.vmkneqpo("BeautyPageFragment", "RecyclerView adapter已设置, itemCount=" + (adapter != null ? Integer.valueOf(adapter.getItemCount()) : null));
    }

    public final void mdkepoxu() {
    }

    public final void vcdkgjlt() {
    }
}