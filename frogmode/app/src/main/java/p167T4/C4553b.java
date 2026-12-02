package p167T4;

import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: T4.b */
/* loaded from: classes3.dex */
public final class C4553b implements InterfaceC5046g {

    /* renamed from: m */
    public static final C4553b f17666m = new C4553b();

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Boolean) obj2).booleanValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue = ((Number) obj4).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "<this>");
        if ((intValue & 129) == 128 && c5155q.m8487E()) {
            c5155q.m8500S();
        }
        return C0900B.f3255a;
    }
}
