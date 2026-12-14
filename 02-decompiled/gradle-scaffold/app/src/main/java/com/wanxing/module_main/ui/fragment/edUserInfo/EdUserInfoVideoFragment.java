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
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.hnqsgjbt;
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
import radynpso.icmdnblx;
import radynpso.vmnepjlt;

public final class EdUserInfoVideoFragment extends BaseFragment<vmnepjlt> {
    public final EdUserInfoVideoAdapter ikhwpfjl = new EdUserInfoVideoAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(EdUserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoVideoFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoVideoFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class EdUserInfoVideoAdapter extends BaseBindingAdapter<ImageBean, icmdnblx> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_item_ed_user_info_video, viewGroup, false);
            int i2 = R.id.iv_ed_user_info_del;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_del, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.iv_ed_user_info_play;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_play, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i2 = R.id.iv_ed_user_info_video;
                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_video, constraintLayoutInflate);
                    if (imageViewIcdkqoxt3 != null) {
                        return new icmdnblx(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            ImageBean imageBean = (ImageBean) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (imageBean == null) {
                icmdnblx icmdnblxVar = (icmdnblx) vmkneqpoVar;
                hnqsgjbt.adhwqgfj(icmdnblxVar.cmnpsoju, false);
                hnqsgjbt.adhwqgfj(icmdnblxVar.ameqpsol, false);
                icmdnblxVar.rayksgxt.setImageResource(R.mipmap.icon_ed_user_info_add);
                return;
            }
            icmdnblx icmdnblxVar2 = (icmdnblx) vmkneqpoVar;
            hnqsgjbt.adhwqgfj(icmdnblxVar2.cmnpsoju, true);
            hnqsgjbt.adhwqgfj(icmdnblxVar2.ameqpsol, true);
            ImageView imageView = icmdnblxVar2.rayksgxt;
            String strAmeqpsol = imageBean.ameqpsol();
            float f = 60;
            myweqsfj.vrdkhpbx(imageView, strAmeqpsol, 8.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
            helper.vmkneqpo(new int[]{R.id.iv_ed_user_info_del});
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo implements vrmdykex.vmkneqpo {
        public final /* synthetic */ vrmdykex vmkneqpo;

        public vmkneqpo(vrmdykex vrmdykexVar) {
            this.vmkneqpo = vrmdykexVar;
        }

        public final void vmkneqpo(boolean z) {
            this.vmkneqpo.dismiss();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_ed_user_info_video, (ViewGroup) null, false);
        int i = R.id.iv_ed_user_info_more;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_more, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.rv_ed_user_info_video;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_ed_user_info_video, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.tv_ed_user_info_video_tip;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_ed_user_info_video_tip, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    return new vmnepjlt(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((EdUserInfoViewModel) this.vrmdykex.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new rmykpgbt<iamdkhob.myweqsfj, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.edUserInfo.EdUserInfoVideoFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.myweqsfj myweqsfjVar) {
                Iterable iterableVmkneqpo = myweqsfjVar.vmkneqpo();
                ArrayList arrayListIvmyhnfx = kotlin.collections.neqsfblt.ivmyhnfx(kotlin.collections.neqsfblt.cmykqsjt(iterableVmkneqpo == null ? EmptyList.rayksgxt : iterableVmkneqpo, 3));
                if (arrayListIvmyhnfx.size() < 3) {
                    arrayListIvmyhnfx.add((Object) null);
                }
                EdUserInfoVideoFragment edUserInfoVideoFragment = this.rayksgxt;
                edUserInfoVideoFragment.ikhwpfjl.vmnepjlt(arrayListIvmyhnfx);
                vmnepjlt vmnepjltVarVrahqpbl = edUserInfoVideoFragment.vrahqpbl();
                String string = edUserInfoVideoFragment.getString(R.string.text_upload_videos_tip);
                cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…g.text_upload_videos_tip)");
                vmnepjltVarVrahqpbl.rayksgxt.setText(String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(iterableVmkneqpo != null ? iterableVmkneqpo.size() : 0)}, 1)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vmnepjlt vmnepjltVarVrahqpbl = vrahqpbl();
        vmnepjltVarVrahqpbl.cmnpsoju.setOnClickListener(new com.wanxing.module_main.ui.fragment.edUserInfo.cmnpsoju(this, 5));
        ameqpsol ameqpsolVar = new ameqpsol(this);
        EdUserInfoVideoAdapter edUserInfoVideoAdapter = this.ikhwpfjl;
        ((com.chad.library.adapter.base.vmkneqpo) edUserInfoVideoAdapter).rmdnweqx = ameqpsolVar;
        ((com.chad.library.adapter.base.vmkneqpo) edUserInfoVideoAdapter).irdyhqob = new ameqpsol(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vmnepjlt vmnepjltVarVrahqpbl = vrahqpbl();
        vmnepjltVarVrahqpbl.ameqpsol.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        vrahqpbl().ameqpsol.setAdapter(this.ikhwpfjl);
        ((EdUserInfoViewModel) this.vrmdykex.getValue()).adhwqgfj(null);
    }
}