package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import p001A0.C0020b;
import p041E6.C0916o;
import p073I3.C1760f;
import p073I3.InterfaceC1759e;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: androidx.lifecycle.T */
/* loaded from: classes.dex */
public final class C6196T implements InterfaceC1759e {

    /* renamed from: a */
    public final C1760f f24836a;

    /* renamed from: b */
    public boolean f24837b;

    /* renamed from: c */
    public Bundle f24838c;

    /* renamed from: d */
    public final C0916o f24839d;

    public C6196T(C1760f c1760f, InterfaceC6210d0 interfaceC6210d0) {
        AbstractC5444k.m9028h(c1760f, "savedStateRegistry");
        this.f24836a = c1760f;
        this.f24839d = AbstractC12295c.m19507B(new C0020b(25, interfaceC6210d0));
    }

    @Override // p073I3.InterfaceC1759e
    /* renamed from: a */
    public final Bundle mo3269a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f24838c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C6197U) this.f24839d.getValue()).f24840b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle mo3269a = ((C6193P) entry.getValue()).f24828e.mo3269a();
            if (!AbstractC5444k.m9023c(mo3269a, Bundle.EMPTY)) {
                bundle.putBundle(str, mo3269a);
            }
        }
        this.f24837b = false;
        return bundle;
    }

    /* renamed from: b */
    public final void m10584b() {
        if (this.f24837b) {
            return;
        }
        Bundle m3839a = this.f24836a.m3839a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f24838c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (m3839a != null) {
            bundle.putAll(m3839a);
        }
        this.f24838c = bundle;
        this.f24837b = true;
    }
}
