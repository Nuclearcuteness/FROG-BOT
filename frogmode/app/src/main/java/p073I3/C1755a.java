package p073I3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p195W6.AbstractC5444k;

/* renamed from: I3.a */
/* loaded from: classes3.dex */
public final class C1755a implements InterfaceC1759e {

    /* renamed from: a */
    public final LinkedHashSet f6277a;

    public C1755a(C1760f c1760f) {
        AbstractC5444k.m9028h(c1760f, "registry");
        this.f6277a = new LinkedHashSet();
        c1760f.m3841c("androidx.savedstate.Restarter", this);
    }

    @Override // p073I3.InterfaceC1759e
    /* renamed from: a */
    public final Bundle mo3269a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f6277a));
        return bundle;
    }

    /* renamed from: b */
    public final void m3838b(String str) {
        this.f6277a.add(str);
    }
}
