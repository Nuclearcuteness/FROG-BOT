package p299i4;

import p013B4.C0339a;
import p093K6.C2724k;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;
import p380r4.C10786m;

/* renamed from: i4.e */
/* loaded from: classes.dex */
public final class C7782e {

    /* renamed from: a */
    public final AbstractC7791n f31895a;

    /* renamed from: b */
    public final C10786m f31896b;

    /* renamed from: c */
    public final C10730h f31897c;

    /* renamed from: d */
    public final EnumC7787j f31898d;

    public C7782e(AbstractC7791n abstractC7791n, C10786m c10786m, C10730h c10730h, EnumC7787j enumC7787j) {
        this.f31895a = abstractC7791n;
        this.f31896b = c10786m;
        this.f31897c = c10730h;
        this.f31898d = enumC7787j;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m13448a(AbstractC3097c abstractC3097c) {
        C7781d c7781d;
        EnumC2975a enumC2975a;
        int i8;
        C10730h c10730h;
        C7782e c7782e;
        InterfaceC10727e interfaceC10727e;
        Throwable th;
        Object m13210B;
        try {
            if (abstractC3097c instanceof C7781d) {
                c7781d = (C7781d) abstractC3097c;
                int i9 = c7781d.f31894t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c7781d.f31894t = i9 - Integer.MIN_VALUE;
                    Object obj = c7781d.f31892r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c7781d.f31894t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c7781d.f31890p = this;
                        c10730h = this.f31897c;
                        c7781d.f31891q = c10730h;
                        c7781d.f31894t = 1;
                        if (c10730h.m17203a(c7781d) != enumC2975a) {
                            c7782e = this;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC10727e = (InterfaceC10727e) c7781d.f31890p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            C7784g c7784g = (C7784g) obj;
                            ((C10730h) interfaceC10727e).m17205c();
                            return c7784g;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C10730h) interfaceC10727e).m17205c();
                            throw th;
                        }
                    }
                    C10730h c10730h2 = c7781d.f31891q;
                    c7782e = (C7782e) c7781d.f31890p;
                    AbstractC4759u.m7881Y(obj);
                    c10730h = c10730h2;
                    C0339a c0339a = new C0339a(11, c7782e);
                    c7781d.f31890p = c10730h;
                    c7781d.f31891q = null;
                    c7781d.f31894t = 2;
                    m13210B = AbstractC7635F.m13210B(C2724k.f9706m, c0339a, c7781d);
                    if (m13210B != enumC2975a) {
                        interfaceC10727e = c10730h;
                        obj = m13210B;
                        C7784g c7784g2 = (C7784g) obj;
                        ((C10730h) interfaceC10727e).m17205c();
                        return c7784g2;
                    }
                    return enumC2975a;
                }
            }
            C0339a c0339a2 = new C0339a(11, c7782e);
            c7781d.f31890p = c10730h;
            c7781d.f31891q = null;
            c7781d.f31894t = 2;
            m13210B = AbstractC7635F.m13210B(C2724k.f9706m, c0339a2, c7781d);
            if (m13210B != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th3) {
            interfaceC10727e = c10730h;
            th = th3;
            ((C10730h) interfaceC10727e).m17205c();
            throw th;
        }
        c7781d = new C7781d(this, abstractC3097c);
        Object obj2 = c7781d.f31892r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c7781d.f31894t;
        if (i8 != 0) {
        }
    }
}
