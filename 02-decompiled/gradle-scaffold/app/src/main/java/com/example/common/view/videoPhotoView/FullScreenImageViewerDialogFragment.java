package com.example.common.view.videoPhotoView;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.akwqpsfx;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.icmykgfx;
import androidx.paging.cmykqsjt;
import androidx.recyclerview.widget.RecyclerView;
import com.github.iielse.imageviewer.BaseDialogFragment;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.SupportRequestManagerFragment;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.collections.neqsfblt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public final class FullScreenImageViewerDialogFragment extends BaseDialogFragment {

    public akwqpsfx f٧٤٩٨rayksgxt;

    public boolean f٧٥٠٠rmykpgbt;

    public final kotlin.rayksgxt f٧٤٩٧ivramyku = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.github.iielse.imageviewer.vrmdykex>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$viewModel$2
        {
            super(0);
        }

        public final Object invoke() {
            return (com.github.iielse.imageviewer.vrmdykex) new icmykgfx(this.f٧٥١٦rayksgxt).vmkneqpo(com.github.iielse.imageviewer.vrmdykex.class);
        }
    });

    public final kotlin.rayksgxt f٧٤٩٢adhwqgfj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.github.iielse.imageviewer.cmnpsoju>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$actions$2
        {
            super(0);
        }

        public final Object invoke() throws IllegalStateException {
            FragmentActivity fragmentActivityRequireActivity = this.f٧٥٠٤rayksgxt.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            return (com.github.iielse.imageviewer.cmnpsoju) new icmykgfx(fragmentActivityRequireActivity).vmkneqpo(com.github.iielse.imageviewer.cmnpsoju.class);
        }
    });

    public final kotlin.rayksgxt f٧٤٩٥ikhwpfjl = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<yweoblxt.cmdkheqj>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$userCallback$2
        public final Object invoke() {
            SimpleViewerCustomizer simpleViewerCustomizer = rayknepf.vmkneqpo.f١٢٠٢٩ihpsofjb;
            return simpleViewerCustomizer == null ? new yweoblxt.ameqpsol() : simpleViewerCustomizer;
        }
    });

    public final kotlin.rayksgxt f٧٥٠٢vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<Long>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$initKey$2
        public final Object invoke() {
            yweoblxt.rayksgxt vmkneqpoVar = rayknepf.vmkneqpo.f١٢٠٣١irdyhqob;
            if (vmkneqpoVar == null) {
                vmkneqpoVar = new yweoblxt.vmkneqpo();
            }
            return Long.valueOf(((yweoblxt.ikhwpfjl) neqsfblt.icdkqoxt(vmkneqpoVar.ameqpsol())).id());
        }
    });

    public final kotlin.rayksgxt f٧٤٩٦irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<yweoblxt.vrmdykex>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$transformer$2
        public final Object invoke() {
            yweoblxt.vrmdykex vrmdykexVar = rayknepf.vmkneqpo.f١٢٠٢٧cmdkheqj;
            return vrmdykexVar == null ? new yweoblxt.cmnpsoju() : vrmdykexVar;
        }
    });

    public final kotlin.rayksgxt f٧٤٩٣cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.github.iielse.imageviewer.adapter.vmkneqpo>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$adapter$2
        {
            super(0);
        }

        public final Object invoke() {
            return new com.github.iielse.imageviewer.adapter.vmkneqpo(((Number) this.f٧٥٠٥rayksgxt.f٧٥٠٢vrmdykex.getValue()).longValue());
        }
    });

    public final int f٧٤٩٩rmdnweqx = 110;

    public final kotlin.rayksgxt f٧٤٩٤ihpsofjb = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.example.common.view.videoPhotoView.cmnpsoju>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$adapterListener$2
        {
            super(0);
        }

        public final Object invoke() {
            return new cmnpsoju(this.f٧٥٠٦rayksgxt);
        }
    });

    public final kotlin.rayksgxt f٧٥٠١vrdkhpbx = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.example.common.view.videoPhotoView.ameqpsol>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$pagerCallback$2
        {
            super(0);
        }

        public final Object invoke() {
            return new ameqpsol(this.f٧٥١٣rayksgxt);
        }
    });

    public final kotlin.rayksgxt f٧٥٠٣vryhnwqf = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<Handler>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$viewerHandler$2
        {
            super(0);
        }

        public final Object invoke() {
            return new Handler(Looper.getMainLooper(), new rayksgxt(this.f٧٥١٧rayksgxt, 0));
        }
    });

    public static final class ameqpsol implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {

        public final /* synthetic */ Lambda f٧٥٠٧vmkneqpo;

        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.f٧٥٠٧vmkneqpo = (Lambda) rmykpgbtVar;
        }

        @Override // androidx.lifecycle.neqsfblt
        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.f٧٥٠٧vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.f٧٥٠٧vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.f٧٥٠٧vmkneqpo.hashCode();
        }

        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.f٧٥٠٧vmkneqpo;
        }
    }

    public /* synthetic */ class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public cmnpsoju() {
        }

        @Override // androidx.lifecycle.neqsfblt
        public final void cmnpsoju(Object obj) throws IllegalStateException, NoSuchElementException {
            Pair pair = (Pair) obj;
            final FullScreenImageViewerDialogFragment fullScreenImageViewerDialogFragment = FullScreenImageViewerDialogFragment.this;
            String str = pair != null ? (String) pair.rayksgxt : null;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode == -1811086742) {
                    if (str.equals("setCurrentItem")) {
                        akwqpsfx akwqpsfxVar = fullScreenImageViewerDialogFragment.f٧٤٩٨rayksgxt;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar);
                        Object obj2 = pair.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(obj2, "null cannot be cast to non-null type kotlin.Int");
                        akwqpsfxVar.ivramyku.setCurrentItem(Math.max(((Integer) obj2).intValue(), 0));
                        return;
                    }
                    return;
                }
                if (iHashCode == -313871972) {
                    if (str.equals("removeItems")) {
                        ((com.github.iielse.imageviewer.vrmdykex) fullScreenImageViewerDialogFragment.f٧٤٩٧ivramyku.getValue()).rayksgxt((com.github.iielse.imageviewer.adapter.vmkneqpo) fullScreenImageViewerDialogFragment.f٧٤٩٣cmdkheqj.getValue(), pair.ivramyku, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment$handle$1
                            {
                                super(0);
                            }

                            public final Object invoke() {
                                fullScreenImageViewerDialogFragment.vrahqpbl();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                    }
                } else if (iHashCode == 1671672458 && str.equals("dismiss")) {
                    fullScreenImageViewerDialogFragment.vrahqpbl();
                }
            }
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.neqsfblt) && (obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return vmkneqpo().equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
            }
            return false;
        }

        public final int hashCode() {
            return vmkneqpo().hashCode();
        }

        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return new FunctionReferenceImpl(1, FullScreenImageViewerDialogFragment.this, FullScreenImageViewerDialogFragment.class, "handle", "handle(Lkotlin/Pair;)V", 0);
        }
    }

    public static class vmkneqpo {
    }

    public static View iadhwegf(ViewGroup viewGroup, Long l) {
        View viewIadhwegf;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup childAt = viewGroup.getChildAt(i);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(childAt, "getChildAt(index)");
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(childAt.getTag(R.id.viewer_adapter_item_key), l)) {
                return childAt;
            }
            if ((childAt instanceof ViewGroup) && (viewIadhwegf = iadhwegf(childAt, l)) != null) {
                return viewIadhwegf;
            }
        }
        return null;
    }

    public final yweoblxt.cmdkheqj mdkepoxu() {
        return (yweoblxt.cmdkheqj) this.f٧٤٩٥ikhwpfjl.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (rayknepf.vmkneqpo.f١٢٠٣٠ikhwpfjl) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "inflater");
        akwqpsfx akwqpsfxVarAmeqpsol = this.f٧٤٩٨rayksgxt;
        if (akwqpsfxVarAmeqpsol == null) {
            akwqpsfxVarAmeqpsol = akwqpsfx.ameqpsol(layoutInflater, viewGroup);
        }
        this.f٧٤٩٨rayksgxt = akwqpsfxVarAmeqpsol;
        return akwqpsfxVarAmeqpsol.cmnpsoju;
    }

    @Override // com.github.iielse.imageviewer.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws IllegalStateException, IllegalArgumentException {
        super.onDestroyView();
        vcdkgjlt().removeMessages(this.f٧٤٩٩rmdnweqx);
        ((com.github.iielse.imageviewer.adapter.vmkneqpo) this.f٧٤٩٣cmdkheqj.getValue()).f٨٨٧٤adhwqgfj = null;
        akwqpsfx akwqpsfxVar = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar);
        akwqpsfxVar.ivramyku.unregisterOnPageChangeCallback((com.example.common.view.videoPhotoView.ameqpsol) this.f٧٥٠١vrdkhpbx.getValue());
        akwqpsfx akwqpsfxVar2 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar2);
        akwqpsfxVar2.ivramyku.setAdapter(null);
        this.f٧٤٩٨rayksgxt = null;
        rayknepf.vmkneqpo.f١٢٠٣٠ikhwpfjl = false;
        rayknepf.vmkneqpo.f١٢٠٣٦vrmdykex = null;
        rayknepf.vmkneqpo.f١٢٠٣١irdyhqob = null;
        rayknepf.vmkneqpo.f١٢٠٢٧cmdkheqj = null;
        rayknepf.vmkneqpo.f١٢٠٣٤rmdnweqx = null;
        rayknepf.vmkneqpo.f١٢٠٢٩ihpsofjb = null;
        rayknepf.vmkneqpo.f١٢٠٣٥rmykpgbt = null;
    }

    @Override // com.github.iielse.imageviewer.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalStateException, IllegalArgumentException, NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        rdywejbl.ihpsofjb ihpsofjbVar = rdywejbl.ihpsofjb.vmkneqpo.vmkneqpo;
        ihpsofjbVar.getClass();
        if (getActivity() == null) {
            throw new NullPointerException("fragment.getActivity() is null");
        }
        if (getDialog() == null) {
            throw new NullPointerException("fragment.getDialog() is null");
        }
        SupportRequestManagerFragment supportRequestManagerFragmentVmkneqpo = ihpsofjbVar.vmkneqpo(getChildFragmentManager(), ihpsofjbVar.rayksgxt + System.identityHashCode(this));
        if (supportRequestManagerFragmentVmkneqpo.rayksgxt == null) {
            supportRequestManagerFragmentVmkneqpo.rayksgxt = new rdywejbl.vrmdykex(this);
        }
        rdywejbl.adhwqgfj adhwqgfjVar = supportRequestManagerFragmentVmkneqpo.rayksgxt.rayksgxt;
        adhwqgfjVar.ameqpsol(false);
        adhwqgfjVar.ikhwpfjl(BarHide.rayksgxt);
        adhwqgfjVar.cmdkheqj(R.color.color_white);
        adhwqgfjVar.rmdnweqx(true);
        adhwqgfjVar.vrmdykex();
        kotlin.rayksgxt rayksgxtVar = this.f٧٤٩٣cmdkheqj;
        ((com.github.iielse.imageviewer.adapter.vmkneqpo) rayksgxtVar.getValue()).f٨٨٧٤adhwqgfj = (com.example.common.view.videoPhotoView.cmnpsoju) this.f٧٤٩٤ihpsofjb.getValue();
        akwqpsfx akwqpsfxVar = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar);
        RecyclerView childAt = akwqpsfxVar.ivramyku.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? childAt : null;
        if (recyclerView != null) {
            recyclerView.setClipChildren(false);
            recyclerView.setItemAnimator(null);
        }
        akwqpsfx akwqpsfxVar2 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar2);
        akwqpsfxVar2.ivramyku.setOrientation(0);
        akwqpsfx akwqpsfxVar3 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar3);
        akwqpsfxVar3.ivramyku.registerOnPageChangeCallback((com.example.common.view.videoPhotoView.ameqpsol) this.f٧٥٠١vrdkhpbx.getValue());
        akwqpsfx akwqpsfxVar4 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar4);
        akwqpsfxVar4.ivramyku.setOffscreenPageLimit(1);
        akwqpsfx akwqpsfxVar5 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar5);
        akwqpsfxVar5.ivramyku.setAdapter((com.github.iielse.imageviewer.adapter.vmkneqpo) rayksgxtVar.getValue());
        cnegblxt.vmkneqpo vmkneqpoVar = rayknepf.vmkneqpo.f١٢٠٣٥rmykpgbt;
        if (vmkneqpoVar == null) {
            vmkneqpoVar = new cnegblxt.vmkneqpo();
        }
        akwqpsfx akwqpsfxVar6 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar6);
        vmkneqpoVar.rayksgxt(akwqpsfxVar6.rayksgxt);
        kotlin.rayksgxt rayksgxtVar2 = this.f٧٤٩٧ivramyku;
        ((com.github.iielse.imageviewer.vrmdykex) rayksgxtVar2.getValue()).f٨٩٠١ivramyku.adhwqgfj(getViewLifecycleOwner(), new ameqpsol(new irckwqgf.rmykpgbt<cmykqsjt<yweoblxt.ikhwpfjl>, kotlin.cdhnwfbx>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment.onViewCreated.3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                cmykqsjt cmykqsjtVar = (cmykqsjt) obj;
                FullScreenImageViewerDialogFragment fullScreenImageViewerDialogFragment = FullScreenImageViewerDialogFragment.this;
                fullScreenImageViewerDialogFragment.f٧٥٠٠rmykpgbt = true;
                com.github.iielse.imageviewer.adapter.vmkneqpo vmkneqpoVar2 = (com.github.iielse.imageviewer.adapter.vmkneqpo) fullScreenImageViewerDialogFragment.f٧٤٩٣cmdkheqj.getValue();
                Lifecycle lifecycle = fullScreenImageViewerDialogFragment.getViewLifecycleOwner().getLifecycle();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(cmykqsjtVar, "it");
                vmkneqpoVar2.vmkneqpo(lifecycle, cmykqsjtVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.github.iielse.imageviewer.vrmdykex) rayksgxtVar2.getValue()).f٨٩٠٠adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.example.common.view.videoPhotoView.FullScreenImageViewerDialogFragment.onViewCreated.4
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                akwqpsfx akwqpsfxVar7 = FullScreenImageViewerDialogFragment.this.f٧٤٩٨rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar7);
                akwqpsfxVar7.ivramyku.setUserInputEnabled(bool == null ? true : bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.github.iielse.imageviewer.cmnpsoju) this.f٧٤٩٢adhwqgfj.getValue()).f٨٨٧٩ivramyku.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju());
    }

    public final Handler vcdkgjlt() {
        return (Handler) this.f٧٥٠٣vryhnwqf.getValue();
    }

    @Override // com.github.iielse.imageviewer.BaseDialogFragment
    public final void vrahqpbl() {
        if (rcmdsgjl.f٧٥٧٠vmkneqpo || rachnptu.f٧٥٦٧vmkneqpo) {
            return;
        }
        List<yweoblxt.ikhwpfjl> listVmkneqpo = ((com.github.iielse.imageviewer.vrmdykex) this.f٧٤٩٧ivramyku.getValue()).f٨٩٠٢rayksgxt.vmkneqpo();
        akwqpsfx akwqpsfxVar = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar);
        long jId = ((yweoblxt.ikhwpfjl) listVmkneqpo.get(akwqpsfxVar.ivramyku.getCurrentItem())).id();
        akwqpsfx akwqpsfxVar2 = this.f٧٤٩٨rayksgxt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar2);
        View viewIadhwegf = iadhwegf(akwqpsfxVar2.ivramyku, Long.valueOf(jId));
        if (viewIadhwegf != null) {
            yweoblxt.vrmdykex vrmdykexVar = (yweoblxt.vrmdykex) this.f٧٤٩٦irdyhqob.getValue();
            Object tag = viewIadhwegf.getTag(R.id.viewer_adapter_item_key);
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(tag, "null cannot be cast to non-null type kotlin.Long");
            ImageView view = vrmdykexVar.getView();
            akwqpsfx akwqpsfxVar3 = this.f٧٤٩٨rayksgxt;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(akwqpsfxVar3);
            akwqpsfxVar3.ameqpsol.vmkneqpo(0);
            Object tag2 = viewIadhwegf.getTag(R.id.viewer_adapter_item_holder);
            RecyclerView.ViewHolder viewHolder = tag2 instanceof RecyclerView.ViewHolder ? (RecyclerView.ViewHolder) tag2 : null;
            if (viewHolder != null) {
                rachnptu.vmkneqpo(view, this, viewHolder);
                mdkepoxu().adhwqgfj(viewHolder, viewIadhwegf);
            }
        }
    }
}