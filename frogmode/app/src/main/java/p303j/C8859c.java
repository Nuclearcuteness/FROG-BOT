package p303j;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import p270f2.C7148r;

/* renamed from: j.c */
/* loaded from: classes3.dex */
public final class C8859c implements AdapterView.OnItemClickListener {

    /* renamed from: m */
    public final /* synthetic */ C8862f f37032m;

    /* renamed from: n */
    public final /* synthetic */ C7148r f37033n;

    public C8859c(C7148r c7148r, C8862f c8862f) {
        this.f37033n = c7148r;
        this.f37032m = c8862f;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        C7148r c7148r = this.f37033n;
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) c7148r.f28763n;
        C8862f c8862f = this.f37032m;
        onClickListener.onClick(c8862f.f37042b, i8);
        if (c7148r.f28750a) {
            return;
        }
        c8862f.f37042b.dismiss();
    }
}
