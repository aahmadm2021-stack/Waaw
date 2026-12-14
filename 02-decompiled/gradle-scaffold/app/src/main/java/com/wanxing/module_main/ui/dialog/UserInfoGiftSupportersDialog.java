package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.http.RetrofitManager2;
import iamdkhob.imynwpfb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.collections.neqsfblt;
import kotlin.jvm.internal.cdhnwfbx;
import rcmqpgjt.akwqpsfx;
import vadyqpsf.rcmdsgjl;

public final class UserInfoGiftSupportersDialog extends BaseDialogFragment<rcmdsgjl> {
    public String rayksgxt;

    public static final void vrahqpbl(UserInfoGiftSupportersDialog userInfoGiftSupportersDialog, ArrayList arrayList) throws NoSuchElementException, IllegalArgumentException {
        userInfoGiftSupportersDialog.getClass();
        Collection collectionCmykqsjt = neqsfblt.cmykqsjt((Iterable) (arrayList != null ? arrayList : EmptyList.rayksgxt), 6);
        int size = 6 - (arrayList != null ? arrayList.size() : 0);
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add((Object) null);
        }
        ArrayList arrayListIdynwqps = neqsfblt.idynwqps(collectionCmykqsjt, arrayList2);
        imynwpfb imynwpfbVar = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 0);
        if (imynwpfbVar == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).irdyhqob.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ameqpsol.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).irdyhqob, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cmdkheqj, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ameqpsol, false);
        } else {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).irdyhqob.setText(imynwpfbVar.ameqpsol());
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cmdkheqj.setText(imynwpfbVar.cmnpsoju());
            float f = 44;
            myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ameqpsol, imynwpfbVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).irdyhqob, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cmdkheqj, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ameqpsol, true);
        }
        imynwpfb imynwpfbVar2 = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 1);
        if (imynwpfbVar2 == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmdnweqx.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rayksgxt.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rayksgxt, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmdnweqx, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmykpgbt, false);
        } else {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmdnweqx.setText(imynwpfbVar2.ameqpsol());
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmykpgbt.setText(imynwpfbVar2.cmnpsoju());
            float f2 = 44;
            myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rayksgxt, imynwpfbVar2.vmkneqpo(), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rayksgxt, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmdnweqx, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rmykpgbt, true);
        }
        imynwpfb imynwpfbVar3 = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 2);
        if (imynwpfbVar3 == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ihpsofjb.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ivramyku.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrdkhpbx, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ihpsofjb, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ivramyku, false);
        } else {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ihpsofjb.setText(imynwpfbVar3.ameqpsol());
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrdkhpbx.setText(imynwpfbVar3.cmnpsoju());
            float f3 = 44;
            myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ivramyku, imynwpfbVar3.vmkneqpo(), iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3));
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrdkhpbx, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ihpsofjb, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ivramyku, true);
        }
        imynwpfb imynwpfbVar4 = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 3);
        if (imynwpfbVar4 == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vryhnwqf.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).adhwqgfj.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vryhnwqf, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).adhwqgfj, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cdhnwfbx, false);
        } else {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vryhnwqf.setText(imynwpfbVar4.ameqpsol());
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cdhnwfbx.setText(imynwpfbVar4.cmnpsoju());
            float f4 = 44;
            myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).adhwqgfj, imynwpfbVar4.vmkneqpo(), iramdesf.vmkneqpo(f4), iramdesf.vmkneqpo(f4));
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vryhnwqf, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).adhwqgfj, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).cdhnwfbx, true);
        }
        imynwpfb imynwpfbVar5 = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 4);
        if (imynwpfbVar5 == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rachnptu.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ikhwpfjl.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ircmdwst, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ikhwpfjl, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rachnptu, false);
        } else {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rachnptu.setText(imynwpfbVar5.ameqpsol());
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ircmdwst.setText(imynwpfbVar5.cmnpsoju());
            float f5 = 44;
            myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ikhwpfjl, imynwpfbVar5.vmkneqpo(), iramdesf.vmkneqpo(f5), iramdesf.vmkneqpo(f5));
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ircmdwst, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).ikhwpfjl, true);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rachnptu, true);
        }
        imynwpfb imynwpfbVar6 = (imynwpfb) neqsfblt.ivhgbltu(arrayListIdynwqps, 5);
        if (imynwpfbVar6 == null) {
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rcmdsgjl.setText("");
            ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrmdykex.setImageDrawable((Drawable) null);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rcmdsgjl, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrmdykex, false);
            hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).myweqsfj, false);
            return;
        }
        ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rcmdsgjl.setText(imynwpfbVar6.ameqpsol());
        ((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).myweqsfj.setText(imynwpfbVar6.cmnpsoju());
        float f6 = 44;
        myweqsfj.cmdkheqj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrmdykex, imynwpfbVar6.vmkneqpo(), iramdesf.vmkneqpo(f6), iramdesf.vmkneqpo(f6));
        hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).rcmdsgjl, true);
        hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).vrmdykex, true);
        hnqsgjbt.adhwqgfj(((rcmdsgjl) ((BaseDialogFragment) userInfoGiftSupportersDialog).mBinding).myweqsfj, true);
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("userId") : null;
        this.rayksgxt = string;
        if (string == null || string.length() == 0) {
            dismissAllowingStateLoss();
        }
        iadhwegf();
        ((rcmdsgjl) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new vrmdykex(this, 3));
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_dialog_user_info_gift_supporters, (ViewGroup) null, false);
        int i = R.id.iv_supporters_dismiss;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_dismiss, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_supporters_top1_avatar;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top1_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.iv_supporters_top2_avatar;
                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top2_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.iv_supporters_top3_avatar;
                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top3_avatar, constraintLayoutInflate);
                    if (imageViewIcdkqoxt4 != null) {
                        i = R.id.iv_supporters_top4_avatar;
                        ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top4_avatar, constraintLayoutInflate);
                        if (imageViewIcdkqoxt5 != null) {
                            i = R.id.iv_supporters_top5_avatar;
                            ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top5_avatar, constraintLayoutInflate);
                            if (imageViewIcdkqoxt6 != null) {
                                i = R.id.iv_supporters_top6_avatar;
                                ImageView imageViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_supporters_top6_avatar, constraintLayoutInflate);
                                if (imageViewIcdkqoxt7 != null) {
                                    i = R.id.tv_supporters_top;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top, constraintLayoutInflate) != null) {
                                        i = R.id.tv_supporters_top1_name;
                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top1_name, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt != null) {
                                            i = R.id.tv_supporters_top1_number;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top1_number, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_supporters_top2_name;
                                                MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top2_name, constraintLayoutInflate);
                                                if (marqueeTextViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_supporters_top2_number;
                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top2_number, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt2 != null) {
                                                        i = R.id.tv_supporters_top3_name;
                                                        MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top3_name, constraintLayoutInflate);
                                                        if (marqueeTextViewIcdkqoxt3 != null) {
                                                            i = R.id.tv_supporters_top3_number;
                                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top3_number, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt3 != null) {
                                                                i = R.id.tv_supporters_top4_name;
                                                                MarqueeTextView marqueeTextViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top4_name, constraintLayoutInflate);
                                                                if (marqueeTextViewIcdkqoxt4 != null) {
                                                                    i = R.id.tv_supporters_top4_number;
                                                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top4_number, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt4 != null) {
                                                                        i = R.id.tv_supporters_top5_name;
                                                                        MarqueeTextView marqueeTextViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top5_name, constraintLayoutInflate);
                                                                        if (marqueeTextViewIcdkqoxt5 != null) {
                                                                            i = R.id.tv_supporters_top5_number;
                                                                            TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top5_number, constraintLayoutInflate);
                                                                            if (textViewIcdkqoxt5 != null) {
                                                                                i = R.id.tv_supporters_top6_name;
                                                                                MarqueeTextView marqueeTextViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top6_name, constraintLayoutInflate);
                                                                                if (marqueeTextViewIcdkqoxt6 != null) {
                                                                                    i = R.id.tv_supporters_top6_number;
                                                                                    TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_supporters_top6_number, constraintLayoutInflate);
                                                                                    if (textViewIcdkqoxt6 != null) {
                                                                                        i = R.id.view_supporters_bg;
                                                                                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_bg, constraintLayoutInflate);
                                                                                        if (viewIcdkqoxt != null) {
                                                                                            i = R.id.view_supporters_top1;
                                                                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top1, constraintLayoutInflate);
                                                                                            if (viewIcdkqoxt2 != null) {
                                                                                                i = R.id.view_supporters_top2;
                                                                                                View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top2, constraintLayoutInflate);
                                                                                                if (viewIcdkqoxt3 != null) {
                                                                                                    i = R.id.view_supporters_top3;
                                                                                                    View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top3, constraintLayoutInflate);
                                                                                                    if (viewIcdkqoxt4 != null) {
                                                                                                        i = R.id.view_supporters_top4;
                                                                                                        View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top4, constraintLayoutInflate);
                                                                                                        if (viewIcdkqoxt5 != null) {
                                                                                                            i = R.id.view_supporters_top5;
                                                                                                            View viewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top5, constraintLayoutInflate);
                                                                                                            if (viewIcdkqoxt6 != null) {
                                                                                                                i = R.id.view_supporters_top6;
                                                                                                                View viewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_supporters_top6, constraintLayoutInflate);
                                                                                                                if (viewIcdkqoxt7 != null) {
                                                                                                                    return new rcmdsgjl(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt2, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt4, textViewIcdkqoxt4, marqueeTextViewIcdkqoxt5, textViewIcdkqoxt5, marqueeTextViewIcdkqoxt6, textViewIcdkqoxt6, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, viewIcdkqoxt4, viewIcdkqoxt5, viewIcdkqoxt6, viewIcdkqoxt7);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf() {
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vrqpsfbx(this.rayksgxt), new irckwqgf.rmykpgbt<akwqpsfx<ArrayList<imynwpfb>>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoGiftSupportersDialog$getSupportersList$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<ArrayList<imynwpfb>> akwqpsfxVar) throws NoSuchElementException, IllegalArgumentException {
                akwqpsfx<ArrayList<imynwpfb>> akwqpsfxVar2 = akwqpsfxVar;
                UserInfoGiftSupportersDialog.vrahqpbl(this.rayksgxt, akwqpsfxVar2 != null ? (ArrayList) akwqpsfxVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, false, null, 62), ((BaseDialogFragment) this).mCompositeDisposable);
    }
}