package p431x7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import p041E6.AbstractC0902a;
import p041E6.C0903b;
import p102L6.EnumC2975a;
import p111M6.AbstractC3095a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.C11849f;
import p423w7.C11854k;
import p423w7.C11863t;
import p423w7.C11866w;
import p423w7.C11869z;

/* renamed from: x7.D */
/* loaded from: classes.dex */
public final class C11904D {

    /* renamed from: a */
    public final AbstractC11912a f50320a;

    /* renamed from: b */
    public final boolean f50321b;

    /* renamed from: c */
    public int f50322c;

    public C11904D(C11854k c11854k, AbstractC11912a abstractC11912a) {
        this.f50320a = abstractC11912a;
        this.f50321b = c11854k.f50165c;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19074a(C11904D c11904d, C0903b c0903b, AbstractC3095a abstractC3095a) {
        C11903C c11903c;
        int i8;
        byte m19101g;
        LinkedHashMap linkedHashMap;
        AbstractC11912a abstractC11912a;
        C11904D c11904d2;
        byte b8;
        LinkedHashMap linkedHashMap2;
        if (abstractC3095a instanceof C11903C) {
            c11903c = (C11903C) abstractC3095a;
            int i9 = c11903c.f50319v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c11903c.f50319v = i9 - Integer.MIN_VALUE;
                Object obj = c11903c.f50317t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11903c.f50319v;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC11912a abstractC11912a2 = c11904d.f50320a;
                    m19101g = abstractC11912a2.m19101g((byte) 6);
                    if (abstractC11912a2.m19112x() == 4) {
                        AbstractC11912a.m19094r(abstractC11912a2, "Unexpected leading comma", 0, null, 6);
                        throw null;
                    }
                    linkedHashMap = new LinkedHashMap();
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str = c11903c.f50316s;
                    linkedHashMap2 = c11903c.f50315r;
                    c11904d2 = c11903c.f50314q;
                    C0903b c0903b2 = c11903c.f50313p;
                    AbstractC4759u.m7881Y(obj);
                    linkedHashMap2.put(str, (AbstractC11857n) obj);
                    b8 = c11904d2.f50320a.mo19084f();
                    if (b8 != 4) {
                        if (b8 != 7) {
                            AbstractC11912a.m19094r(c11904d2.f50320a, "Expected end of the object or comma", 0, null, 6);
                            throw null;
                        }
                        AbstractC11912a abstractC11912a3 = c11904d2.f50320a;
                        if (b8 != 6) {
                            abstractC11912a3.m19101g((byte) 7);
                        } else if (b8 == 4) {
                            AbstractC11931t.m19160m(abstractC11912a3, "object");
                            throw null;
                        }
                        return new C11869z(linkedHashMap2);
                    }
                    m19101g = b8;
                    c11904d = c11904d2;
                    linkedHashMap = linkedHashMap2;
                    c0903b = c0903b2;
                }
                abstractC11912a = c11904d.f50320a;
                if (abstractC11912a.mo19082c()) {
                    byte b9 = m19101g;
                    c11904d2 = c11904d;
                    b8 = b9;
                    linkedHashMap2 = linkedHashMap;
                    AbstractC11912a abstractC11912a32 = c11904d2.f50320a;
                    if (b8 != 6) {
                    }
                    return new C11869z(linkedHashMap2);
                }
                String m19105l = c11904d.f50321b ? abstractC11912a.m19105l() : abstractC11912a.m19103j();
                abstractC11912a.m19101g((byte) 5);
                c11903c.f50313p = c0903b;
                c11903c.f50314q = c11904d;
                c11903c.f50315r = linkedHashMap;
                c11903c.f50316s = m19105l;
                c11903c.f50319v = 1;
                c0903b.m1984a(c11903c);
                return enumC2975a;
            }
        }
        c11903c = new C11903C(c11904d, abstractC3095a);
        Object obj2 = c11903c.f50317t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11903c.f50319v;
        if (i8 != 0) {
        }
        abstractC11912a = c11904d.f50320a;
        if (abstractC11912a.mo19082c()) {
        }
    }

    /* renamed from: b */
    public final AbstractC11857n m19075b() {
        AbstractC11857n c11869z;
        AbstractC11912a abstractC11912a = this.f50320a;
        byte m19112x = abstractC11912a.m19112x();
        if (m19112x == 1) {
            return m19077d(true);
        }
        if (m19112x == 0) {
            return m19077d(false);
        }
        if (m19112x != 6) {
            if (m19112x == 8) {
                return m19076c();
            }
            AbstractC11912a.m19094r(abstractC11912a, "Cannot read Json element because of unexpected ".concat(AbstractC11931t.m19167t(m19112x)), 0, null, 6);
            throw null;
        }
        int i8 = this.f50322c + 1;
        this.f50322c = i8;
        if (i8 == 200) {
            C11902B c11902b = new C11902B(this, null);
            EnumC2975a enumC2975a = AbstractC0902a.f3258a;
            c11869z = (AbstractC11857n) new C0903b(c11902b).m1985b();
        } else {
            byte m19101g = abstractC11912a.m19101g((byte) 6);
            if (abstractC11912a.m19112x() == 4) {
                AbstractC11912a.m19094r(abstractC11912a, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!abstractC11912a.mo19082c()) {
                    break;
                }
                String m19105l = this.f50321b ? abstractC11912a.m19105l() : abstractC11912a.m19103j();
                abstractC11912a.m19101g((byte) 5);
                linkedHashMap.put(m19105l, m19075b());
                m19101g = abstractC11912a.mo19084f();
                if (m19101g != 4) {
                    if (m19101g != 7) {
                        AbstractC11912a.m19094r(abstractC11912a, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (m19101g == 6) {
                abstractC11912a.m19101g((byte) 7);
            } else if (m19101g == 4) {
                AbstractC11931t.m19160m(abstractC11912a, "object");
                throw null;
            }
            c11869z = new C11869z(linkedHashMap);
        }
        this.f50322c--;
        return c11869z;
    }

    /* renamed from: c */
    public final C11849f m19076c() {
        AbstractC11912a abstractC11912a = this.f50320a;
        byte mo19084f = abstractC11912a.mo19084f();
        if (abstractC11912a.m19112x() == 4) {
            AbstractC11912a.m19094r(abstractC11912a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC11912a.mo19082c()) {
            arrayList.add(m19075b());
            mo19084f = abstractC11912a.mo19084f();
            if (mo19084f != 4) {
                boolean z8 = mo19084f == 9;
                int i8 = abstractC11912a.f50355a;
                if (!z8) {
                    AbstractC11912a.m19094r(abstractC11912a, "Expected end of the array or comma", i8, null, 4);
                    throw null;
                }
            }
        }
        if (mo19084f == 8) {
            abstractC11912a.m19101g((byte) 9);
        } else if (mo19084f == 4) {
            AbstractC11931t.m19160m(abstractC11912a, "array");
            throw null;
        }
        return new C11849f(arrayList);
    }

    /* renamed from: d */
    public final AbstractC11841E m19077d(boolean z8) {
        AbstractC11912a abstractC11912a = this.f50320a;
        String m19105l = (this.f50321b || !z8) ? abstractC11912a.m19105l() : abstractC11912a.m19103j();
        return (z8 || !AbstractC5444k.m9023c(m19105l, "null")) ? new C11863t(m19105l, z8, null) : C11866w.INSTANCE;
    }
}
