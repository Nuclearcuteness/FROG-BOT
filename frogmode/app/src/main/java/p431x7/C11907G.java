package p431x7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0907f;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p398t7.C11145i;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11584b;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.C11854k;
import p423w7.C11859p;
import p423w7.C11869z;
import p423w7.InterfaceC11861r;

/* renamed from: x7.G */
/* loaded from: classes.dex */
public final class C11907G extends AbstractC10108l implements InterfaceC11861r {

    /* renamed from: a */
    public final C11922k f50334a;

    /* renamed from: b */
    public final AbstractC11847d f50335b;

    /* renamed from: c */
    public final EnumC11911K f50336c;

    /* renamed from: d */
    public final InterfaceC11861r[] f50337d;

    /* renamed from: e */
    public final C2792A f50338e;

    /* renamed from: f */
    public final C11854k f50339f;

    /* renamed from: g */
    public boolean f50340g;

    /* renamed from: h */
    public String f50341h;

    /* renamed from: i */
    public String f50342i;

    public C11907G(C11922k c11922k, AbstractC11847d abstractC11847d, EnumC11911K enumC11911K, InterfaceC11861r[] interfaceC11861rArr) {
        AbstractC5444k.m9028h(c11922k, "composer");
        AbstractC5444k.m9028h(abstractC11847d, "json");
        this.f50334a = c11922k;
        this.f50335b = abstractC11847d;
        this.f50336c = enumC11911K;
        this.f50337d = interfaceC11861rArr;
        this.f50338e = abstractC11847d.f50144b;
        this.f50339f = abstractC11847d.f50143a;
        int ordinal = enumC11911K.ordinal();
        if (interfaceC11861rArr != null) {
            InterfaceC11861r interfaceC11861r = interfaceC11861rArr[ordinal];
            if (interfaceC11861r == null && interfaceC11861r == this) {
                return;
            }
            interfaceC11861rArr[ordinal] = this;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: D */
    public final void mo15799D(String str) {
        AbstractC5444k.m9028h(str, "value");
        this.f50334a.mo19145j(str);
    }

    @Override // p333m0.AbstractC10108l, p406u7.InterfaceC11322b
    /* renamed from: F */
    public final void mo16150F(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        if (obj != null || this.f50339f.f50167e) {
            super.mo16150F(serialDescriptor, i8, kSerializer, obj);
        }
    }

    @Override // p333m0.AbstractC10108l
    /* renamed from: Z */
    public final void mo16151Z(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        int ordinal = this.f50336c.ordinal();
        boolean z8 = true;
        C11922k c11922k = this.f50334a;
        if (ordinal == 1) {
            if (!c11922k.f50383b) {
                c11922k.m19140e(',');
            }
            c11922k.mo19137b();
            return;
        }
        if (ordinal == 2) {
            if (c11922k.f50383b) {
                this.f50340g = true;
                c11922k.mo19137b();
                return;
            }
            if (i8 % 2 == 0) {
                c11922k.m19140e(',');
                c11922k.mo19137b();
            } else {
                c11922k.m19140e(':');
                c11922k.mo19146k();
                z8 = false;
            }
            this.f50340g = z8;
            return;
        }
        if (ordinal == 3) {
            if (i8 == 0) {
                this.f50340g = true;
            }
            if (i8 == 1) {
                c11922k.m19140e(',');
                c11922k.mo19146k();
                this.f50340g = false;
                return;
            }
            return;
        }
        if (!c11922k.f50383b) {
            c11922k.m19140e(',');
        }
        c11922k.mo19137b();
        AbstractC11847d abstractC11847d = this.f50335b;
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC11931t.m19162o(serialDescriptor, abstractC11847d);
        mo15799D(serialDescriptor.mo15779f(i8));
        c11922k.m19140e(':');
        c11922k.mo19146k();
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: a */
    public final InterfaceC11322b mo15800a(SerialDescriptor serialDescriptor) {
        InterfaceC11861r interfaceC11861r;
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC11847d abstractC11847d = this.f50335b;
        EnumC11911K m19164q = AbstractC11931t.m19164q(serialDescriptor, abstractC11847d);
        char c6 = m19164q.f50353m;
        C11922k c11922k = this.f50334a;
        c11922k.m19140e(c6);
        c11922k.mo19136a();
        String str = this.f50341h;
        if (str != null) {
            String str2 = this.f50342i;
            if (str2 == null) {
                str2 = serialDescriptor.mo15775b();
            }
            c11922k.mo19137b();
            mo15799D(str);
            c11922k.m19140e(':');
            c11922k.mo19146k();
            mo15799D(str2);
            this.f50341h = null;
            this.f50342i = null;
        }
        if (this.f50336c == m19164q) {
            return this;
        }
        InterfaceC11861r[] interfaceC11861rArr = this.f50337d;
        return (interfaceC11861rArr == null || (interfaceC11861r = interfaceC11861rArr[m19164q.ordinal()]) == null) ? new C11907G(c11922k, abstractC11847d, m19164q, interfaceC11861rArr) : interfaceC11861r;
    }

    @Override // p333m0.AbstractC10108l, p406u7.InterfaceC11322b
    /* renamed from: b */
    public final void mo16153b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        EnumC11911K enumC11911K = this.f50336c;
        C11922k c11922k = this.f50334a;
        c11922k.mo19147l();
        c11922k.mo19138c();
        c11922k.m19140e(enumC11911K.f50354n);
    }

    @Override // p423w7.InterfaceC11861r
    /* renamed from: c */
    public final AbstractC11847d mo19057c() {
        return this.f50335b;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: d */
    public final C2792A mo15801d() {
        return this.f50338e;
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: e */
    public final void mo15802e() {
        this.f50334a.m19143h("null");
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: f */
    public final void mo15803f(double d8) {
        boolean z8 = this.f50340g;
        C11922k c11922k = this.f50334a;
        if (z8) {
            mo15799D(String.valueOf(d8));
        } else {
            c11922k.f50382a.m2040j(String.valueOf(d8));
        }
        if (Double.isInfinite(d8) || Double.isNaN(d8)) {
            throw AbstractC11931t.m19148a(Double.valueOf(d8), c11922k.f50382a.toString());
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: g */
    public final void mo15804g(short s7) {
        if (this.f50340g) {
            mo15799D(String.valueOf((int) s7));
        } else {
            this.f50334a.mo19144i(s7);
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: k */
    public final void mo15806k(byte b8) {
        if (this.f50340g) {
            mo15799D(String.valueOf((int) b8));
        } else {
            this.f50334a.mo19139d(b8);
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: l */
    public final void mo15807l(boolean z8) {
        if (this.f50340g) {
            mo15799D(String.valueOf(z8));
        } else {
            this.f50334a.f50382a.m2040j(String.valueOf(z8));
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: m */
    public final void mo15808m(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        mo15799D(serialDescriptor.mo15779f(i8));
    }

    @Override // p333m0.AbstractC10108l, p406u7.InterfaceC11322b
    /* renamed from: n */
    public final boolean mo16156n(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this.f50339f.f50163a;
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: p */
    public final void mo15809p(int i8) {
        if (this.f50340g) {
            mo15799D(String.valueOf(i8));
        } else {
            this.f50334a.mo19141f(i8);
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: q */
    public final Encoder mo15810q(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        boolean m19091b = AbstractC11908H.m19091b(serialDescriptor);
        EnumC11911K enumC11911K = this.f50336c;
        AbstractC11847d abstractC11847d = this.f50335b;
        C11922k c11922k = this.f50334a;
        if (m19091b) {
            if (!(c11922k instanceof C11924m)) {
                c11922k = new C11924m(c11922k.f50382a, this.f50340g);
            }
            return new C11907G(c11922k, abstractC11847d, enumC11911K, null);
        }
        if (AbstractC11908H.m19090a(serialDescriptor)) {
            if (!(c11922k instanceof C11923l)) {
                c11922k = new C11923l(c11922k.f50382a, this.f50340g);
            }
            return new C11907G(c11922k, abstractC11847d, enumC11911K, null);
        }
        if (this.f50341h != null) {
            this.f50342i = serialDescriptor.mo15775b();
        }
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003f, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r1, p398t7.C11145i.f47448i) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r1.f50172j != p423w7.EnumC11844a.f50138m) goto L20;
     */
    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo15811s(KSerializer kSerializer, Object obj) {
        String m19156i;
        AbstractC5444k.m9028h(kSerializer, "serializer");
        AbstractC11847d abstractC11847d = this.f50335b;
        C11854k c11854k = abstractC11847d.f50143a;
        boolean z8 = kSerializer instanceof AbstractC11584b;
        if (!z8) {
            int ordinal = c11854k.f50172j.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    AbstractC8970b mo15776c = kSerializer.getDescriptor().mo15776c();
                    if (!AbstractC5444k.m9023c(mo15776c, C11145i.f47445f)) {
                    }
                    m19156i = AbstractC11931t.m19156i(kSerializer.getDescriptor(), abstractC11847d);
                } else if (ordinal != 2) {
                    throw new C0907f();
                }
            }
            m19156i = null;
        }
        if (z8) {
            AbstractC11584b abstractC11584b = (AbstractC11584b) kSerializer;
            if (obj == null) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC11584b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            KSerializer m16052Z = AbstractC10102f.m16052Z(abstractC11584b, this, obj);
            if (m19156i != null) {
                AbstractC11931t.m19152e(kSerializer, m16052Z, m19156i);
            }
            AbstractC11931t.m19155h(m16052Z.getDescriptor().mo15776c());
            kSerializer = m16052Z;
        }
        if (m19156i != null) {
            String mo15775b = kSerializer.getDescriptor().mo15775b();
            this.f50341h = m19156i;
            this.f50342i = mo15775b;
        }
        kSerializer.serialize(this, obj);
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: t */
    public final void mo15812t(float f8) {
        boolean z8 = this.f50340g;
        C11922k c11922k = this.f50334a;
        if (z8) {
            mo15799D(String.valueOf(f8));
        } else {
            c11922k.f50382a.m2040j(String.valueOf(f8));
        }
        if (Float.isInfinite(f8) || Float.isNaN(f8)) {
            throw AbstractC11931t.m19148a(Float.valueOf(f8), c11922k.f50382a.toString());
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: w */
    public final void mo15813w(long j8) {
        if (this.f50340g) {
            mo15799D(String.valueOf(j8));
        } else {
            this.f50334a.mo19142g(j8);
        }
    }

    @Override // p423w7.InterfaceC11861r
    /* renamed from: x */
    public final void mo19058x(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "element");
        if (this.f50341h == null || (abstractC11857n instanceof C11869z)) {
            mo15811s(C11859p.f50174a, abstractC11857n);
        } else {
            AbstractC11931t.m19166s(this.f50342i, abstractC11857n);
            throw null;
        }
    }

    @Override // p333m0.AbstractC10108l, kotlinx.serialization.encoding.Encoder
    /* renamed from: z */
    public final void mo15814z(char c6) {
        mo15799D(String.valueOf(c6));
    }
}
