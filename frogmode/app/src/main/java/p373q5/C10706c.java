package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11317d;

/* renamed from: q5.c */
/* loaded from: classes3.dex */
public final class C10706c implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10706c f45608a = new C10706c();

    /* renamed from: b */
    public static final C10354c f45609b;

    /* renamed from: c */
    public static final C10354c f45610c;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45609b = new C10354c("eventsDroppedCount", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45610c = new C10354c("reason", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        C11317d c11317d = (C11317d) obj;
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        interfaceC10356e.mo16582a(f45609b, c11317d.f48049a);
        interfaceC10356e.mo16583d(f45610c, c11317d.f48050b);
    }
}
