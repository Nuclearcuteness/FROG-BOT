package p358p;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: p.x0 */
/* loaded from: classes3.dex */
public final class C10488x0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: m */
    public final /* synthetic */ AbstractC10388E0 f44598m;

    public C10488x0(AbstractC10388E0 abstractC10388E0) {
        this.f44598m = abstractC10388E0;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i8, long j8) {
        C10476r0 c10476r0;
        if (i8 == -1 || (c10476r0 = this.f44598m.f44308o) == null) {
            return;
        }
        c10476r0.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
