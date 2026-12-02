package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11314a;

/* renamed from: q5.a */
/* loaded from: classes3.dex */
public final class C10704a implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10704a f45601a = new C10704a();

    /* renamed from: b */
    public static final C10354c f45602b;

    /* renamed from: c */
    public static final C10354c f45603c;

    /* renamed from: d */
    public static final C10354c f45604d;

    /* renamed from: e */
    public static final C10354c f45605e;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45602b = new C10354c("window", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45603c = new C10354c("logSourceMetrics", Collections.unmodifiableMap(new HashMap(hashMap2)));
        C10798a c10798a3 = new C10798a(3);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(InterfaceC10801d.class, c10798a3);
        f45604d = new C10354c("globalMetrics", Collections.unmodifiableMap(new HashMap(hashMap3)));
        C10798a c10798a4 = new C10798a(4);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(InterfaceC10801d.class, c10798a4);
        f45605e = new C10354c("appNamespace", Collections.unmodifiableMap(new HashMap(hashMap4)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        C11314a c11314a = (C11314a) obj;
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        interfaceC10356e.mo16583d(f45602b, c11314a.f48035a);
        interfaceC10356e.mo16583d(f45603c, c11314a.f48036b);
        interfaceC10356e.mo16583d(f45604d, c11314a.f48037c);
        interfaceC10356e.mo16583d(f45605e, c11314a.f48038d);
    }
}
