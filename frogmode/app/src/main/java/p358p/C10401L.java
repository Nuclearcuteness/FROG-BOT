package p358p;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: p.L */
/* loaded from: classes3.dex */
public final class C10401L implements AdapterView.OnItemClickListener {

    /* renamed from: m */
    public final /* synthetic */ C10405N f44341m;

    public C10401L(C10405N c10405n) {
        this.f44341m = c10405n;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        C10405N c10405n = this.f44341m;
        c10405n.f44359S.setSelection(i8);
        C10411Q c10411q = c10405n.f44359S;
        if (c10411q.getOnItemClickListener() != null) {
            c10411q.performItemClick(view, i8, c10405n.f44356P.getItemId(i8));
        }
        c10405n.dismiss();
    }
}
