package p420w4;

import android.content.Context;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p100L4.C2880c2;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p322k7.C9528m0;
import p445z3.C12363D;

/* renamed from: w4.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11824s implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f50093m;

    /* renamed from: n */
    public final /* synthetic */ C12363D f50094n;

    /* renamed from: o */
    public final /* synthetic */ Context f50095o;

    public /* synthetic */ C11824s(C12363D c12363d, Context context, int i8) {
        this.f50093m = i8;
        this.f50094n = c12363d;
        this.f50095o = context;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C12363D c12363d = this.f50094n;
        Context context = this.f50095o;
        switch (this.f50093m) {
            case 0:
                int intValue = ((Integer) obj).intValue();
                C0812O c0812o = C0812O.f2913a;
                C0799B m1853i = C0812O.m1853i(intValue);
                if (m1853i == null) {
                    C12363D.m19579p(c12363d, AbstractC11802e0.m19024i(context, intValue, "auto", ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? "dub" : "sub", "1"), null, 6);
                    break;
                } else {
                    C12363D.m19579p(c12363d, AbstractC11802e0.m19024i(context, intValue, m1853i.f2866f, m1853i.f2867g, AbstractC0802E.m1836b(m1853i.f2864d)), null, 6);
                    break;
                }
            case 1:
                C0799B c0799b = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b, "e");
                C12363D.m19579p(c12363d, AbstractC11802e0.m19024i(context, c0799b.f2861a, c0799b.f2866f, c0799b.f2867g, AbstractC0802E.m1836b(c0799b.f2864d)), null, 6);
                break;
            default:
                C0799B c0799b2 = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b2, "e");
                C12363D.m19579p(c12363d, AbstractC11802e0.m19024i(context, c0799b2.f2861a, c0799b2.f2866f, c0799b2.f2867g, AbstractC0802E.m1836b(c0799b2.f2864d)), null, 6);
                break;
        }
        return c0900b;
    }
}
