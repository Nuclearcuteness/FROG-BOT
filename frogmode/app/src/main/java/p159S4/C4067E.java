package p159S4;

import java.util.Collection;
import java.util.Iterator;
import p017C.C0396I;
import p017C.C0424x;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;

/* renamed from: S4.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4067E implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14905m;

    /* renamed from: n */
    public final /* synthetic */ C0396I f14906n;

    public /* synthetic */ C4067E(C0396I c0396i, int i8) {
        this.f14905m = i8;
        this.f14906n = c0396i;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        boolean z8;
        switch (this.f14905m) {
            case 0:
                return Boolean.valueOf(((C5130d0) this.f14906n.f1344d.f1003b).m8389f() == 0);
            case 1:
                C0396I c0396i = this.f14906n;
                return Boolean.valueOf(c0396i.mo959a() && !c0396i.mo962d());
            case 2:
                Iterable iterable = (Iterable) this.f14906n.m966h().f1487j;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((C0424x) it.next()).f1506l.equals("tv-hero")) {
                            z8 = true;
                            return Boolean.valueOf(z8);
                        }
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            case 3:
                C0424x c0424x = (C0424x) AbstractC1147p.m2308T0(this.f14906n.m966h().f1487j);
                return Integer.valueOf(c0424x != null ? c0424x.f1495a : -1);
            case 4:
                return Integer.valueOf(((C5130d0) this.f14906n.f1344d.f1003b).m8389f());
            case 5:
                return Integer.valueOf(((C5130d0) this.f14906n.f1344d.f1003b).m8389f());
            case 6:
                return Integer.valueOf(((C5130d0) this.f14906n.f1344d.f1003b).m8389f());
            default:
                return this.f14906n.m966h();
        }
    }
}
