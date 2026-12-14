package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.fragment.BaseLazyFragment;
import com.wanxing.module_main.present.ShareToRecentContactPresenter;
import com.wanxing.module_main.ui.adapter.ShareToContactAdapter;
import irmdqstu.ircmdwst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.neqsfblt;
import rcmqpgjt.cmkqpolu;
import vradygfx.myweqsfj;

public final class ShareRecentContactFragment extends BaseLazyFragment<ShareToRecentContactPresenter, myweqsfj> implements ircmdwst {
    public final ShareToContactAdapter irdyhqob = new ShareToContactAdapter(new irckwqgf.rmykpgbt<ShareToContactAdapter, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.ShareRecentContactFragment$contactAdapter$1
        {
            super(1);
        }

        @Override // irckwqgf.rmykpgbt
        public final kotlin.cdhnwfbx invoke(ShareToContactAdapter shareToContactAdapter) {
            Object next;
            ShareToContactAdapter $receiver = shareToContactAdapter;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj($receiver, "$this$$receiver");
            myweqsfj myweqsfjVar = (myweqsfj) this.rayksgxt.iadhwegf();
            Iterable data = ((com.chad.library.adapter.base.vmkneqpo) $receiver).neqsfblt;
            kotlin.jvm.internal.cdhnwfbx.ivramyku(data, "data");
            Iterator it = data.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((cmkqpolu) next).adhwqgfj, Boolean.TRUE));
            myweqsfjVar.rayksgxt.setEnabled(next != null);
            return kotlin.cdhnwfbx.vmkneqpo;
        }
    });
    public final ViewModelLazy cmdkheqj = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.wanxing.module_main.present.rmdnweqx.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.ShareRecentContactFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.ShareRecentContactFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return myweqsfj.vmkneqpo(layoutInflater);
    }

    public final void vcdkgjlt() {
        ((myweqsfj) iadhwegf()).cmnpsoju.setLayoutManager(new LinearLayoutManager(getActivity()));
        RecyclerView recyclerView = ((myweqsfj) iadhwegf()).cmnpsoju;
        ShareToContactAdapter shareToContactAdapter = this.irdyhqob;
        recyclerView.setAdapter(shareToContactAdapter);
        shareToContactAdapter.ivramyku(((myweqsfj) iadhwegf()).cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) shareToContactAdapter).rmkwqpsb = true;
        shareToContactAdapter.rweobxtu(((myweqsfj) iadhwegf()).cmnpsoju, R.layout.view_empty);
        shareToContactAdapter.iramdesf(new rachnptu(this), ((myweqsfj) iadhwegf()).cmnpsoju);
        ((myweqsfj) iadhwegf()).ameqpsol.idwesgbx = new rachnptu(this);
        ((ShareToRecentContactPresenter) mdkepoxu()).ameqpsol(true);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((myweqsfj) iadhwegf()).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.ShareRecentContactFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ShareRecentContactFragment shareRecentContactFragment = this.rayksgxt;
                String str = ((com.wanxing.module_main.present.rmdnweqx) shareRecentContactFragment.cmdkheqj.getValue()).cmdkheqj;
                ViewModelLazy viewModelLazy = shareRecentContactFragment.cmdkheqj;
                ShareToContactAdapter shareToContactAdapter2 = shareRecentContactFragment.irdyhqob;
                if (str == null || str.length() == 0) {
                    com.wanxing.module_main.present.rmdnweqx rmdnweqxVar = (com.wanxing.module_main.present.rmdnweqx) viewModelLazy.getValue();
                    Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) shareToContactAdapter2).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "contactAdapter.data");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : iterable) {
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((cmkqpolu) obj).adhwqgfj, Boolean.TRUE)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((cmkqpolu) it2.next()).vmkneqpo);
                    }
                    rmdnweqxVar.ivramyku(neqsfblt.myweqsfj(arrayList2));
                } else {
                    com.wanxing.module_main.present.rmdnweqx rmdnweqxVar2 = (com.wanxing.module_main.present.rmdnweqx) viewModelLazy.getValue();
                    Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) shareToContactAdapter2).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "contactAdapter.data");
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : iterable2) {
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((cmkqpolu) obj2).adhwqgfj, Boolean.TRUE)) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((cmkqpolu) it3.next()).vmkneqpo);
                    }
                    rmdnweqxVar2.rayksgxt(neqsfblt.myweqsfj(arrayList4));
                }
                DialogFragment parentFragment = shareRecentContactFragment.getParentFragment();
                DialogFragment dialogFragment = parentFragment instanceof DialogFragment ? parentFragment : null;
                if (dialogFragment != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_invite_success);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // irmdqstu.ircmdwst
    public final void vmkneqpo(List list, boolean z, boolean z2) {
        ShareToContactAdapter shareToContactAdapter = this.irdyhqob;
        if (z) {
            shareToContactAdapter.vmnepjlt(list);
        } else if (list != null) {
            shareToContactAdapter.ameqpsol(list);
        }
        ((myweqsfj) iadhwegf()).ameqpsol.ihpsofjb(true);
        if (z2) {
            shareToContactAdapter.rachnptu();
        } else {
            shareToContactAdapter.ircmdwst(true);
        }
    }

    public final ivrchsgj.vmkneqpo vrahqpbl() {
        return new ShareToRecentContactPresenter(this);
    }
}