package com.wanxing.module_main.ui.fragment.edUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.module_net.response.ImageBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.EdUserInfoViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.akwqpsfx;
import radynpso.ivmyhnfx;

public final class EdUserInfoAlbumFragment extends BaseFragment<akwqpsfx> {
    public final EdUserInfoAlbumAdapter ikhwpfjl = new EdUserInfoAlbumAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(EdUserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoAlbumFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoAlbumFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class EdUserInfoAlbumAdapter extends BaseBindingAdapter<ImageBean, ivmyhnfx> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_item_ed_user_info_album, viewGroup, false);
            int i2 = R.id.iv_ed_user_info_album;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_album, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.iv_ed_user_info_del;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_del, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    return new ivmyhnfx(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            ImageBean imageBean = (ImageBean) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            String strCmnpsoju = imageBean != null ? imageBean.cmnpsoju() : null;
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (strCmnpsoju == null || strCmnpsoju.length() == 0) {
                ivmyhnfx ivmyhnfxVar = (ivmyhnfx) vmkneqpoVar;
                ivmyhnfxVar.ameqpsol.setVisibility(4);
                ivmyhnfxVar.cmnpsoju.setImageResource(R.mipmap.icon_ed_user_info_add);
                return;
            }
            ivmyhnfx ivmyhnfxVar2 = (ivmyhnfx) vmkneqpoVar;
            ivmyhnfxVar2.ameqpsol.setVisibility(0);
            ImageView imageView = ivmyhnfxVar2.cmnpsoju;
            String strCmnpsoju2 = imageBean != null ? imageBean.cmnpsoju() : null;
            float f = 60;
            myweqsfj.vrdkhpbx(imageView, strCmnpsoju2, 8.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
            helper.vmkneqpo(new int[]{R.id.iv_ed_user_info_del});
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_ed_user_info_album, (ViewGroup) null, false);
        int i = R.id.rv_ed_user_info_album;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_ed_user_info_album, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.tv_ed_user_info_album_tip;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_album_tip, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new akwqpsfx(textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((EdUserInfoViewModel) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<iamdkhob.ircmdwst, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoAlbumFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.ircmdwst ircmdwstVar) {
                Iterable iterableVmkneqpo = ircmdwstVar.vmkneqpo();
                ArrayList arrayListIvmyhnfx = kotlin.collections.neqsfblt.ivmyhnfx(kotlin.collections.neqsfblt.cmykqsjt(iterableVmkneqpo == null ? EmptyList.rayksgxt : iterableVmkneqpo, 5));
                if (arrayListIvmyhnfx.size() < 5) {
                    arrayListIvmyhnfx.add((Object) null);
                }
                EdUserInfoAlbumFragment edUserInfoAlbumFragment = this.rayksgxt;
                edUserInfoAlbumFragment.ikhwpfjl.vmnepjlt(arrayListIvmyhnfx);
                akwqpsfx akwqpsfxVarVrahqpbl = edUserInfoAlbumFragment.vrahqpbl();
                String string = edUserInfoAlbumFragment.getString(R.string.text_upload_album_tip);
                cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…ng.text_upload_album_tip)");
                akwqpsfxVarVrahqpbl.ameqpsol.setText(String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iterableVmkneqpo != null ? iterableVmkneqpo.size() : 0)}, 1)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.wanxing.module_main.ui.fragment.edUserInfo.vmkneqpo vmkneqpoVar = new com.wanxing.module_main.ui.fragment.edUserInfo.vmkneqpo(this);
        EdUserInfoAlbumAdapter edUserInfoAlbumAdapter = this.ikhwpfjl;
        ((com.chad.library.adapter.base.vmkneqpo) edUserInfoAlbumAdapter).rmdnweqx = vmkneqpoVar;
        ((com.chad.library.adapter.base.vmkneqpo) edUserInfoAlbumAdapter).irdyhqob = new com.wanxing.module_main.ui.fragment.edUserInfo.vmkneqpo(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        akwqpsfx akwqpsfxVarVrahqpbl = vrahqpbl();
        akwqpsfxVarVrahqpbl.cmnpsoju.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        vrahqpbl().cmnpsoju.setAdapter(this.ikhwpfjl);
        ((EdUserInfoViewModel) this.vrmdykex.getValue()).rayksgxt(null);
    }
}