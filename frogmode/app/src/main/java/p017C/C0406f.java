package p017C;

import p035E.InterfaceC0695n;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p415w.EnumC11677k0;

/* renamed from: C.f */
/* loaded from: classes.dex */
public final class C0406f implements InterfaceC0695n {

    /* renamed from: m */
    public final C0396I f1400m;

    public /* synthetic */ C0406f(C0396I c0396i) {
        this.f1400m = c0396i;
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: a */
    public int mo725a() {
        return this.f1400m.m966h().f1490m;
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: c */
    public void mo727c(int i8, int i9) {
        this.f1400m.m968k(i8, i9);
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: f */
    public int mo729f() {
        return ((C5130d0) this.f1400m.f1344d.f1004c).m8389f();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0695n
    /* renamed from: g */
    public int mo730g() {
        C0424x c0424x = (C0424x) AbstractC1147p.m2308T0(this.f1400m.m966h().f1487j);
        if (c0424x != null) {
            return c0424x.f1495a;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // p035E.InterfaceC0695n
    /* renamed from: h */
    public float mo731h(int i8) {
        Object obj;
        C0423w m966h = this.f1400m.m966h();
        if (m966h.f1487j.isEmpty()) {
            return 0.0f;
        }
        ?? r12 = m966h.f1487j;
        int size = r12.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                obj = null;
                break;
            }
            obj = r12.get(i9);
            if (((C0424x) obj).f1495a == i8) {
                break;
            }
            i9++;
        }
        if (((C0424x) obj) != null) {
            return r5.f1510p;
        }
        int size2 = r12.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size2; i11++) {
            i10 += ((C0424x) r12.get(i11)).f1511q;
        }
        return ((i8 - mo733k()) * ((i10 / r12.size()) + m966h.f1493p)) - mo729f();
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: k */
    public int mo733k() {
        return ((C5130d0) this.f1400m.f1344d.f1003b).m8389f();
    }

    @Override // p035E.InterfaceC0695n
    /* renamed from: l */
    public Object mo734l(InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object mo961c = this.f1400m.mo961c(EnumC11677k0.f49443m, interfaceC5044e, interfaceC2717d);
        return mo961c == EnumC2975a.f10724m ? mo961c : C0900B.f3255a;
    }
}
