package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11318e;

/* renamed from: q5.d */
/* loaded from: classes3.dex */
public final class C10707d implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10707d f45611a = new C10707d();

    /* renamed from: b */
    public static final C10354c f45612b;

    /* renamed from: c */
    public static final C10354c f45613c;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45612b = new C10354c("logSource", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45613c = new C10354c("logEventDropped", Collections.unmodifiableMap(new HashMap(hashMap2)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        C11318e c11318e = (C11318e) obj;
        InterfaceC10356e interfaceC10356e = (InterfaceC10356e) obj2;
        interfaceC10356e.mo16583d(f45612b, c11318e.f48052a);
        interfaceC10356e.mo16583d(f45613c, c11318e.f48053b);
    }
}
