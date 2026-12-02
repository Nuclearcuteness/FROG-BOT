package p184V4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p009B0.C0309z;
import p017C.C0396I;
import p017C.C0423w;
import p017C.C0424x;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p091K4.C2294V9;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p241b7.AbstractC6437i;
import p293h7.AbstractC7635F;
import p340m7.C10207e;
import p407v.AbstractC11365d;
import p407v.C11363c;

/* renamed from: V4.B */
/* loaded from: classes3.dex */
public final class C4902B {

    /* renamed from: a */
    public final C0396I f19620a;

    /* renamed from: b */
    public final C10207e f19621b;

    /* renamed from: c */
    public final C5136g0 f19622c;

    /* renamed from: d */
    public final C5136g0 f19623d;

    /* renamed from: e */
    public Object f19624e;

    /* renamed from: f */
    public final C5128c0 f19625f;

    /* renamed from: g */
    public float f19626g;

    /* renamed from: h */
    public final C11363c f19627h;

    /* renamed from: i */
    public final C5136g0 f19628i;

    /* renamed from: j */
    public Map f19629j;

    /* renamed from: k */
    public float f19630k;

    /* renamed from: l */
    public float f19631l;

    /* renamed from: m */
    public float f19632m;

    /* renamed from: n */
    public InterfaceC5040a f19633n;

    public C4902B(C0396I c0396i, C10207e c10207e) {
        AbstractC5444k.m9028h(c0396i, "listState");
        this.f19620a = c0396i;
        this.f19621b = c10207e;
        C5112U c5112u = C5112U.f20651r;
        this.f19622c = AbstractC5157r.m8564S(null, c5112u);
        this.f19623d = AbstractC5157r.m8564S(null, c5112u);
        this.f19625f = AbstractC5157r.m8561P(0.0f);
        this.f19627h = AbstractC11365d.m18570a(0.0f);
        this.f19628i = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        this.f19629j = C1119A.f3913m;
        this.f19633n = new C2294V9(24);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8158a(AbstractC3097c abstractC3097c) {
        C5028x c5028x;
        int i8;
        float f8;
        if (abstractC3097c instanceof C5028x) {
            c5028x = (C5028x) abstractC3097c;
            int i9 = c5028x.f20415r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5028x.f20415r = i9 - Integer.MIN_VALUE;
                Object obj = c5028x.f20413p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5028x.f20415r;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (m8160c() != null && this.f19632m > 0.0f) {
                        C0396I c0396i = this.f19620a;
                        C0423w m966h = c0396i.m966h();
                        float f9 = m966h.f1488k + this.f19630k;
                        float f10 = m966h.f1489l - this.f19631l;
                        float m8386f = this.f19625f.m8386f() + this.f19626g;
                        float f11 = this.f19632m;
                        float f12 = f9 + f11;
                        if (m8386f < f12) {
                            f8 = (-(f12 - m8386f)) / f11;
                        } else {
                            float f13 = f10 - f11;
                            f8 = m8386f > f13 ? (m8386f - f13) / f11 : 0.0f;
                        }
                        float m6300D = AbstractC3487a.m6300D(f8, -1.0f, 1.0f);
                        if (m6300D != 0.0f) {
                            c5028x.f20415r = 1;
                            if (AbstractC6437i.m11022L(c0396i, m6300D * 28.0f, c5028x) == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m8162e();
                return c0900b;
            }
        }
        c5028x = new C5028x(this, abstractC3097c);
        Object obj2 = c5028x.f20413p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5028x.f20415r;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        m8162e();
        return c0900b2;
    }

    /* renamed from: b */
    public final void m8159b() {
        C4977g m8160c = m8160c();
        if (m8160c == null) {
            return;
        }
        float m8163f = m8163f();
        C2880c2 c2880c2 = C2880c2.f10210a;
        C2880c2.m5184q0(m8160c.m8213b());
        this.f19622c.setValue(null);
        this.f19624e = null;
        this.f19628i.setValue(Boolean.TRUE);
        AbstractC7635F.m13243x(this.f19621b, null, null, new C5031y(this, m8163f, null), 3);
    }

    /* renamed from: c */
    public final C4977g m8160c() {
        return (C4977g) this.f19622c.getValue();
    }

    /* renamed from: d */
    public final C0424x m8161d(Object obj) {
        Object obj2;
        Iterator it = ((Iterable) this.f19620a.m966h().f1487j).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((C0424x) obj2).f1506l.equals(obj)) {
                break;
            }
        }
        return (C0424x) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8162e() {
        EnumC5007q enumC5007q;
        Object obj;
        C0911j c0911j;
        C0309z c0309z;
        EnumC5007q enumC5007q2;
        C4977g m8160c = m8160c();
        if (m8160c == null || (enumC5007q = (EnumC5007q) this.f19623d.getValue()) == null || (obj = this.f19624e) == null) {
            return;
        }
        C0396I c0396i = this.f19620a;
        Iterable iterable = (Iterable) c0396i.m966h().f1487j;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (this.f19629j.containsKey(((C0424x) obj2).f1506l)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i8 = -1;
                break;
            }
            Object obj3 = arrayList.get(i9);
            i9++;
            if (((C0424x) obj3).f1506l.equals(obj)) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 < 0) {
            return;
        }
        C0424x c0424x = (C0424x) arrayList.get(i8);
        float m8386f = this.f19625f.m8386f();
        float f8 = c0424x.f1511q + m8386f;
        C0424x c0424x2 = (C0424x) AbstractC1147p.m2302N0(i8 + 1, arrayList);
        C0424x c0424x3 = (C0424x) AbstractC1147p.m2302N0(i8 - 1, arrayList);
        if (c0424x2 != null) {
            if (f8 > (c0424x2.f1511q / 2.0f) + c0424x2.f1510p) {
                c0911j = new C0911j(c0424x2, Boolean.TRUE);
                C0424x c0424x4 = (C0424x) c0911j.f3268m;
                boolean booleanValue = ((Boolean) c0911j.f3269n).booleanValue();
                c0309z = c0396i.f1344d;
                if (c0424x.f1495a != ((C5130d0) c0309z.f1003b).m8389f() || c0424x4.f1495a == ((C5130d0) c0309z.f1003b).m8389f()) {
                    AbstractC7635F.m13243x(this.f19621b, null, null, new C4899A(this, ((C5130d0) c0309z.f1003b).m8389f(), ((C5130d0) c0309z.f1004c).m8389f(), null), 3);
                }
                enumC5007q2 = (EnumC5007q) this.f19629j.get(c0424x4.f1506l);
                if (enumC5007q2 != null) {
                    return;
                }
                this.f19622c.setValue(m8160c.m8216e(enumC5007q, enumC5007q2, booleanValue));
                this.f19633n.mo15a();
                return;
            }
        }
        if (c0424x3 == null) {
            return;
        }
        if (m8386f >= (c0424x3.f1511q / 2.0f) + c0424x3.f1510p) {
            return;
        }
        c0911j = new C0911j(c0424x3, Boolean.FALSE);
        C0424x c0424x42 = (C0424x) c0911j.f3268m;
        boolean booleanValue2 = ((Boolean) c0911j.f3269n).booleanValue();
        c0309z = c0396i.f1344d;
        if (c0424x.f1495a != ((C5130d0) c0309z.f1003b).m8389f()) {
        }
        AbstractC7635F.m13243x(this.f19621b, null, null, new C4899A(this, ((C5130d0) c0309z.f1003b).m8389f(), ((C5130d0) c0309z.f1004c).m8389f(), null), 3);
        enumC5007q2 = (EnumC5007q) this.f19629j.get(c0424x42.f1506l);
        if (enumC5007q2 != null) {
        }
    }

    /* renamed from: f */
    public final float m8163f() {
        C0424x m8161d;
        if (((Boolean) this.f19628i.getValue()).booleanValue()) {
            return ((Number) this.f19627h.m18567d()).floatValue();
        }
        Object obj = this.f19624e;
        if (obj == null || (m8161d = m8161d(obj)) == null) {
            return 0.0f;
        }
        return this.f19625f.m8386f() - m8161d.f1510p;
    }
}
