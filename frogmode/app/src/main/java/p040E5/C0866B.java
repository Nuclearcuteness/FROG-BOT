package p040E5;

import p083J5.C1930b;
import p083J5.C1934f;
import p083J5.C1951w;
import p118N5.InterfaceC3191k;
import p283g6.C7516d;

/* renamed from: E5.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0866B implements InterfaceC3191k {

    /* renamed from: n */
    public static final /* synthetic */ C0866B f3061n = new C0866B(0);

    /* renamed from: o */
    public static final /* synthetic */ C0866B f3062o = new C0866B(1);

    /* renamed from: m */
    public final /* synthetic */ int f3063m;

    public /* synthetic */ C0866B(int i8) {
        this.f3063m = i8;
    }

    @Override // p118N5.InterfaceC3191k
    public final void accept(Object obj, Object obj2) {
        C1951w c1951w = (C1951w) obj;
        C7516d c7516d = (C7516d) obj2;
        switch (this.f3063m) {
            case 0:
                C1930b c1930b = C0872H.f3077F;
                ((C1934f) c1951w.m11621e()).m3981R1();
                c7516d.m13036b(null);
                break;
            default:
                C1930b c1930b2 = C0872H.f3077F;
                C1934f c1934f = (C1934f) c1951w.m11621e();
                c1934f.m9628Q1(c1934f.m9630k0(), 19);
                c7516d.m13036b(Boolean.TRUE);
                break;
        }
    }
}
