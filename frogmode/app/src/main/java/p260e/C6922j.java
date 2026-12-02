package p260e;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p251d.C6801k;
import p276g.C7337h;

/* renamed from: e.j */
/* loaded from: classes.dex */
public final class C6922j extends AbstractC3489c {

    /* renamed from: e */
    public final C6913a f27747e;

    public C6922j(C6913a c6913a) {
        this.f27747e = c6913a;
    }

    /* renamed from: t0 */
    public final void m12217t0(Object obj) {
        C0900B c0900b;
        C7337h c7337h = this.f27747e.f27727a;
        if (c7337h != null) {
            C6801k c6801k = c7337h.f30117e;
            LinkedHashMap linkedHashMap = c6801k.f27254b;
            String str = c7337h.f30118f;
            Object obj2 = linkedHashMap.get(str);
            AbstractC3487a abstractC3487a = c7337h.f30119g;
            if (obj2 == null) {
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + abstractC3487a + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            }
            int intValue = ((Number) obj2).intValue();
            ArrayList arrayList = c6801k.f27256d;
            arrayList.add(str);
            try {
                c6801k.m12125b(intValue, abstractC3487a, obj);
                c0900b = C0900B.f3255a;
            } catch (Exception e3) {
                arrayList.remove(str);
                throw e3;
            }
        } else {
            c0900b = null;
        }
        if (c0900b == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
