package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.EmojiListVO;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.EmoticonsItemAdapter;
import com.voiceroom.ui.dialog.VoiceRoomEmoticonsDialog;
import java.io.Serializable;
import java.util.ArrayList;
import rykwsojt.cyknegbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomEmoticonsFragment extends BaseFragment<cyknegbt> {
    public VoiceRoomEmoticonsDialog.vmkneqpo irdyhqob;
    public final EmoticonsItemAdapter ikhwpfjl = new EmoticonsItemAdapter();
    public ArrayList<EmojiListVO> vrmdykex = new ArrayList<>();

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_emoticons, (ViewGroup) null, false);
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_emoticons_list, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            return new cyknegbt(constraintLayoutInflate, recyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_emoticons_list)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("emoticonsList") : null;
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(serializable, "null cannot be cast to non-null type java.util.ArrayList<com.net.retrofit.bean.EmojiListVO>{ kotlin.collections.TypeAliasesKt.ArrayList<com.net.retrofit.bean.EmojiListVO> }");
        ArrayList<EmojiListVO> arrayList = (ArrayList) serializable;
        this.vrmdykex = arrayList;
        this.ikhwpfjl.vmnepjlt(arrayList);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vrahqpbl().cmnpsoju.setAdapter((RecyclerView.Adapter) null);
        this.irdyhqob = null;
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        cyknegbt cyknegbtVarVrahqpbl = vrahqpbl();
        cyknegbtVarVrahqpbl.cmnpsoju.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        EmoticonsItemAdapter emoticonsItemAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(emoticonsItemAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) emoticonsItemAdapter).irdyhqob = new adhwqgfj(this, 2);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}