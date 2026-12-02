package p329l5;

import p026D.C0517y;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p320k5.C9181U7;

/* renamed from: l5.M7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9704M7 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f41003m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f41004n;

    public /* synthetic */ C9704M7(int i8, C9181U7 c9181u7) {
        this.f41003m = i8;
        this.f41004n = c9181u7;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f41003m) {
            case 0:
                C0517y c0517y = (C0517y) AbstractC1147p.m2308T0(this.f41004n.f38658t.m1261g().f1832g);
                break;
            case 1:
                this.f41004n.f38653o.setValue(Boolean.TRUE);
                break;
            default:
                this.f41004n.m15324u(null);
                break;
        }
        return C0900B.f3255a;
    }
}
