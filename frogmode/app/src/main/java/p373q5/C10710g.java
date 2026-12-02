package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11320g;

/* renamed from: q5.g */
/* loaded from: classes3.dex */
public final class C10710g implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10710g f45618a = new C10710g();

    /* renamed from: b */
    public static final C10354c f45619b;

    /* renamed from: c */
    public static final C10354c f45620c;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45619b = new C10354c("startMs", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45620c = new C10354c("endMs", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        C11320g c11320g = (C11320g) obj;
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        interfaceC10356e.mo16582a(f45619b, c11320g.f48056a);
        interfaceC10356e.mo16582a(f45620c, c11320g.f48057b);
    }
}
