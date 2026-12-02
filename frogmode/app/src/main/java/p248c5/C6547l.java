package p248c5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p244c1.C6457l;
import p350o0.C10333c;
import p359p0.C10516Y;

/* renamed from: c5.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6547l implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f26454m;

    /* renamed from: n */
    public final /* synthetic */ C6535S f26455n;

    public /* synthetic */ C6547l(C6535S c6535s, int i8) {
        this.f26454m = i8;
        this.f26455n = c6535s;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f26454m) {
            case 0:
                this.f26455n.f26397b.setValue(new C6457l(((C6457l) obj).f25998a));
                break;
            case 1:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                C6535S c6535s = this.f26455n;
                long j8 = ((C10333c) c6535s.f26396a.m18567d()).f44133a;
                c10516y.m16936s(C10333c.m16533f(j8));
                c10516y.m16937u(C10333c.m16534g(j8));
                c10516y.m16929k((C10333c.m16533f(((C10333c) c6535s.f26396a.m18567d()).f44133a) / c6535s.m11478b()) * 16.0f * (c6535s.f26398c ? 1.0f : -1.0f));
                break;
            default:
                C10516Y c10516y2 = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y2, "$this$graphicsLayer");
                c10516y2.m16921a(Math.abs(this.f26455n.m11477a()) * 0.28f);
                break;
        }
        return C0900B.f3255a;
    }
}
