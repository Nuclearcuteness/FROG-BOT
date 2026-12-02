package p276g;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p071I1.C1670H;
import p129P.AbstractC3489c;
import p251d.C6801k;

/* renamed from: g.g */
/* loaded from: classes3.dex */
public final class C7336g extends AbstractC3489c {

    /* renamed from: e */
    public final /* synthetic */ C6801k f30114e;

    /* renamed from: f */
    public final /* synthetic */ String f30115f;

    /* renamed from: g */
    public final /* synthetic */ C1670H f30116g;

    public C7336g(C6801k c6801k, String str, C1670H c1670h) {
        this.f30114e = c6801k;
        this.f30115f = str;
        this.f30116g = c1670h;
    }

    /* renamed from: t0 */
    public final void m12666t0(Object obj) {
        C6801k c6801k = this.f30114e;
        LinkedHashMap linkedHashMap = c6801k.f27254b;
        String str = this.f30115f;
        Object obj2 = linkedHashMap.get(str);
        C1670H c1670h = this.f30116g;
        if (obj2 == null) {
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + c1670h + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
        int intValue = ((Number) obj2).intValue();
        ArrayList arrayList = c6801k.f27256d;
        arrayList.add(str);
        try {
            c6801k.m12125b(intValue, c1670h, obj);
        } catch (Exception e3) {
            arrayList.remove(str);
            throw e3;
        }
    }
}
