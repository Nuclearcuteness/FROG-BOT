package p373q5;

import java.util.Collections;
import java.util.HashMap;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p382r6.C10798a;
import p382r6.InterfaceC10801d;
import p405u5.C11315b;

/* renamed from: q5.b */
/* loaded from: classes3.dex */
public final class C10705b implements InterfaceC10355d {

    /* renamed from: a */
    public static final C10705b f45606a = new C10705b();

    /* renamed from: b */
    public static final C10354c f45607b;

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45607b = new C10354c("storageMetrics", Collections.unmodifiableMap(new HashMap(hashMap)));
    }

    @Override // p356o6.InterfaceC10352a
    /* renamed from: a */
    public final void mo16580a(Object obj, Object obj2) {
        ((InterfaceC10356e) obj2).mo16583d(f45607b, ((C11315b) obj).f48039a);
    }
}
