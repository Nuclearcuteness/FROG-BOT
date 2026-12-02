package p358p;

import android.database.DataSetObserver;

/* renamed from: p.B0 */
/* loaded from: classes3.dex */
public final class C10382B0 extends DataSetObserver {

    /* renamed from: a */
    public final /* synthetic */ AbstractC10388E0 f44284a;

    public C10382B0(AbstractC10388E0 abstractC10388E0) {
        this.f44284a = abstractC10388E0;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        AbstractC10388E0 abstractC10388E0 = this.f44284a;
        if (abstractC10388E0.f44305K.isShowing()) {
            abstractC10388E0.mo16422c();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f44284a.dismiss();
    }
}
