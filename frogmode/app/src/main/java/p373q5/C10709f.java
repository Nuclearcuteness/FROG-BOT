package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11319f;

/* renamed from: q5.f */
/* loaded from: classes3.dex */
public final class C10709f implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10709f f45615a = new C10709f();

    /* renamed from: b */
    public static final C10354c f45616b;

    /* renamed from: c */
    public static final C10354c f45617c;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45616b = new C10354c("currentCacheSizeBytes", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45617c = new C10354c("maxCacheSizeBytes", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        C11319f c11319f = (C11319f) obj;
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        interfaceC10356e.mo16582a(f45616b, c11319f.f48054a);
        interfaceC10356e.mo16582a(f45617c, c11319f.f48055b);
    }
}
