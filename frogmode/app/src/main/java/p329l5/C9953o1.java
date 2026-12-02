package p329l5;

import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: l5.o1 */
/* loaded from: classes3.dex */
public final class C9953o1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ float f42578m;

    public C9953o1(float f8) {
        this.f42578m = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(this.f42578m + "×", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
        }
        return C0900B.f3255a;
    }
}
