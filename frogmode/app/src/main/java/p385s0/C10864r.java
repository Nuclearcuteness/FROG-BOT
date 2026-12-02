package p385s0;

import android.graphics.Outline;
import p359p0.C10535k;
import p359p0.InterfaceC10511T;

/* renamed from: s0.r */
/* loaded from: classes.dex */
public final class C10864r {

    /* renamed from: a */
    public static final C10864r f46251a = new C10864r();

    /* renamed from: a */
    public final void m17545a(Outline outline, InterfaceC10511T interfaceC10511T) {
        if (!(interfaceC10511T instanceof C10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C10535k) interfaceC10511T).f44698a);
    }
}
