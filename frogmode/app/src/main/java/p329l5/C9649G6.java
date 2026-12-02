package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p304j$.time.format.DateTimeFormatter;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p437y4.C12135G1;

/* renamed from: l5.G6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9649G6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f40711m;

    public /* synthetic */ C9649G6(int i8) {
        this.f40711m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f40711m) {
            case 0:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 1:
                return AbstractC5157r.m8564S("", C5112U.f20651r);
            case 2:
                DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                return C0900B.f3255a;
            case 3:
                return AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
            case 4:
                return AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            case 5:
                return new C11588d(C11589d0.f49223a, 0);
            default:
                return new C11563G(C11589d0.f49223a, C12135G1.INSTANCE);
        }
    }
}
