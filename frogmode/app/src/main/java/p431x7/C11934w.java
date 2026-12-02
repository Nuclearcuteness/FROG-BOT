package p431x7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import p041E6.C0907f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p383r7.C10808d;
import p398t7.AbstractC11141e;
import p398t7.C11139c;
import p398t7.C11144h;
import p398t7.C11145i;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11584b;
import p414v7.C11557A;
import p414v7.C11576U;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11854k;
import p423w7.C11859p;
import p423w7.C11863t;
import p423w7.C11866w;
import p423w7.C11869z;
import p423w7.InterfaceC11861r;

/* renamed from: x7.w */
/* loaded from: classes3.dex */
public class C11934w implements InterfaceC11861r, Encoder, InterfaceC11322b {

    /* renamed from: a */
    public final ArrayList f50400a;

    /* renamed from: b */
    public final AbstractC11847d f50401b;

    /* renamed from: c */
    public final InterfaceC5042c f50402c;

    /* renamed from: d */
    public final C11854k f50403d;

    /* renamed from: e */
    public String f50404e;

    /* renamed from: f */
    public String f50405f;

    /* renamed from: g */
    public final /* synthetic */ int f50406g;

    /* renamed from: h */
    public Object f50407h;

    public C11934w(AbstractC11847d abstractC11847d, InterfaceC5042c interfaceC5042c, char c6) {
        this.f50400a = new ArrayList();
        this.f50401b = abstractC11847d;
        this.f50402c = interfaceC5042c;
        this.f50403d = abstractC11847d.f50143a;
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: A */
    public final void mo16146A(C11576U c11576u, int i8, char c6) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo19073N(m19173L(c11576u, i8), AbstractC11858o.m19045b(String.valueOf(c6)));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: B */
    public final void mo16147B(SerialDescriptor serialDescriptor, int i8, long j8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo19073N(m19173L(serialDescriptor, i8), AbstractC11858o.m19044a(Long.valueOf(j8)));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: C */
    public final void mo16148C(SerialDescriptor serialDescriptor, int i8, boolean z8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        String m19173L = m19173L(serialDescriptor, i8);
        Boolean valueOf = Boolean.valueOf(z8);
        C11557A c11557a = AbstractC11858o.f50173a;
        mo19073N(m19173L, new C11863t(valueOf, false, null));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: D */
    public final void mo15799D(String str) {
        AbstractC5444k.m9028h(str, "value");
        String str2 = (String) m19174M();
        AbstractC5444k.m9028h(str2, "tag");
        mo19073N(str2, AbstractC11858o.m19045b(str));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: E */
    public final void mo16149E(SerialDescriptor serialDescriptor, int i8, String str) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(str, "value");
        mo19073N(m19173L(serialDescriptor, i8), AbstractC11858o.m19045b(str));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: F */
    public void mo16150F(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        switch (this.f50406g) {
            case 1:
                AbstractC5444k.m9028h(serialDescriptor, "descriptor");
                AbstractC5444k.m9028h(kSerializer, "serializer");
                if (obj != null || this.f50403d.f50167e) {
                    m19169G(serialDescriptor, i8, kSerializer, obj);
                    break;
                }
                break;
            default:
                m19169G(serialDescriptor, i8, kSerializer, obj);
                break;
        }
    }

    /* renamed from: G */
    public final void m19169G(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        this.f50400a.add(m19173L(serialDescriptor, i8));
        AbstractC8970b.m15030o(this, kSerializer, obj);
    }

    /* renamed from: H */
    public final void m19170H(Object obj, double d8) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Double.valueOf(d8)));
        this.f50403d.getClass();
        if (Double.isInfinite(d8) || Double.isNaN(d8)) {
            Double valueOf = Double.valueOf(d8);
            String obj2 = mo19072K().toString();
            AbstractC5444k.m9028h(obj2, "output");
            throw new C11929r(AbstractC11931t.m19168u(valueOf, str, obj2));
        }
    }

    /* renamed from: I */
    public final void m19171I(Object obj, float f8) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Float.valueOf(f8)));
        this.f50403d.getClass();
        if (Float.isInfinite(f8) || Float.isNaN(f8)) {
            Float valueOf = Float.valueOf(f8);
            String obj2 = mo19072K().toString();
            AbstractC5444k.m9028h(obj2, "output");
            throw new C11929r(AbstractC11931t.m19168u(valueOf, str, obj2));
        }
    }

    /* renamed from: J */
    public final Encoder m19172J(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC5444k.m9028h(serialDescriptor, "inlineDescriptor");
        if (AbstractC11908H.m19091b(serialDescriptor)) {
            return new C11915d(this, str);
        }
        if (AbstractC11908H.m19090a(serialDescriptor)) {
            return new C11915d(this, str, serialDescriptor);
        }
        this.f50400a.add(str);
        return this;
    }

    /* renamed from: K */
    public AbstractC11857n mo19072K() {
        switch (this.f50406g) {
            case 0:
                AbstractC11857n abstractC11857n = (AbstractC11857n) this.f50407h;
                if (abstractC11857n != null) {
                    return abstractC11857n;
                }
                throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
            case 1:
                return new C11869z((LinkedHashMap) this.f50407h);
            default:
                return new C11849f((ArrayList) this.f50407h);
        }
    }

    /* renamed from: L */
    public final String m19173L(SerialDescriptor serialDescriptor, int i8) {
        String valueOf;
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        switch (this.f50406g) {
            case 2:
                AbstractC5444k.m9028h(serialDescriptor, "descriptor");
                valueOf = String.valueOf(i8);
                break;
            default:
                AbstractC5444k.m9028h(serialDescriptor, "descriptor");
                AbstractC11847d abstractC11847d = this.f50401b;
                AbstractC5444k.m9028h(abstractC11847d, "json");
                AbstractC11931t.m19162o(serialDescriptor, abstractC11847d);
                valueOf = serialDescriptor.mo15779f(i8);
                break;
        }
        AbstractC5444k.m9028h(valueOf, "nestedName");
        return valueOf;
    }

    /* renamed from: M */
    public final Object m19174M() {
        ArrayList arrayList = this.f50400a;
        if (arrayList.isEmpty()) {
            throw new C10808d("No tag in stack for requested element");
        }
        return arrayList.remove(AbstractC1148q.m2344g0(arrayList));
    }

    /* renamed from: N */
    public void mo19073N(String str, AbstractC11857n abstractC11857n) {
        switch (this.f50406g) {
            case 0:
                AbstractC5444k.m9028h(str, "key");
                AbstractC5444k.m9028h(abstractC11857n, "element");
                if (str != "primitive") {
                    throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
                }
                if (((AbstractC11857n) this.f50407h) != null) {
                    throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                }
                this.f50407h = abstractC11857n;
                this.f50402c.mo350c(abstractC11857n);
                return;
            case 1:
                AbstractC5444k.m9028h(str, "key");
                AbstractC5444k.m9028h(abstractC11857n, "element");
                ((LinkedHashMap) this.f50407h).put(str, abstractC11857n);
                return;
            default:
                AbstractC5444k.m9028h(str, "key");
                AbstractC5444k.m9028h(abstractC11857n, "element");
                ((ArrayList) this.f50407h).add(Integer.parseInt(str), abstractC11857n);
                return;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: a */
    public final InterfaceC11322b mo15800a(SerialDescriptor serialDescriptor) {
        C11934w c11934w;
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        InterfaceC5042c c11914c = AbstractC1147p.m2308T0(this.f50400a) == null ? this.f50402c : new C11914c(0, this);
        AbstractC8970b mo15776c = serialDescriptor.mo15776c();
        boolean m9023c = AbstractC5444k.m9023c(mo15776c, C11145i.f47446g);
        AbstractC11847d abstractC11847d = this.f50401b;
        if (m9023c || (mo15776c instanceof C11139c)) {
            c11934w = new C11934w(abstractC11847d, c11914c, 2);
        } else if (AbstractC5444k.m9023c(mo15776c, C11145i.f47447h)) {
            SerialDescriptor m19153f = AbstractC11931t.m19153f(abstractC11847d.f50144b, serialDescriptor.mo15783k(0));
            AbstractC8970b mo15776c2 = m19153f.mo15776c();
            if (!(mo15776c2 instanceof AbstractC11141e) && !AbstractC5444k.m9023c(mo15776c2, C11144h.f47444f)) {
                throw AbstractC11931t.m19149b(m19153f);
            }
            AbstractC5444k.m9028h(c11914c, "nodeConsumer");
            C11901A c11901a = new C11901A(abstractC11847d, c11914c, 1);
            c11901a.f50309j = true;
            c11934w = c11901a;
        } else {
            c11934w = new C11934w(abstractC11847d, c11914c, 1);
        }
        String str = this.f50404e;
        if (str != null) {
            if (c11934w instanceof C11901A) {
                C11901A c11901a2 = (C11901A) c11934w;
                c11901a2.mo19073N("key", AbstractC11858o.m19045b(str));
                String str2 = this.f50405f;
                if (str2 == null) {
                    str2 = serialDescriptor.mo15775b();
                }
                c11901a2.mo19073N("value", AbstractC11858o.m19045b(str2));
            } else {
                String str3 = this.f50405f;
                if (str3 == null) {
                    str3 = serialDescriptor.mo15775b();
                }
                c11934w.mo19073N(str, AbstractC11858o.m19045b(str3));
            }
            this.f50404e = null;
            this.f50405f = null;
        }
        return c11934w;
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: b */
    public final void mo16153b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        if (!this.f50400a.isEmpty()) {
            m19174M();
        }
        this.f50402c.mo350c(mo19072K());
    }

    @Override // p423w7.InterfaceC11861r
    /* renamed from: c */
    public final AbstractC11847d mo19057c() {
        return this.f50401b;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: d */
    public final C2792A mo15801d() {
        return this.f50401b.f50144b;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: e */
    public final void mo15802e() {
        String str = (String) AbstractC1147p.m2308T0(this.f50400a);
        if (str == null) {
            this.f50402c.mo350c(C11866w.INSTANCE);
        } else {
            mo19073N(str, C11866w.INSTANCE);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: f */
    public final void mo15803f(double d8) {
        m19170H(m19174M(), d8);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: g */
    public final void mo15804g(short s7) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Short.valueOf(s7)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: h */
    public final InterfaceC11322b mo15805h(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return mo15800a(serialDescriptor);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: i */
    public final void mo16154i(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        this.f50400a.add(m19173L(serialDescriptor, i8));
        mo15811s(kSerializer, obj);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: j */
    public final void mo16155j(C11576U c11576u, int i8, short s7) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo19073N(m19173L(c11576u, i8), AbstractC11858o.m19044a(Short.valueOf(s7)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: k */
    public final void mo15806k(byte b8) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Byte.valueOf(b8)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: l */
    public final void mo15807l(boolean z8) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        Boolean valueOf = Boolean.valueOf(z8);
        C11557A c11557a = AbstractC11858o.f50173a;
        mo19073N(str, new C11863t(valueOf, false, null));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: m */
    public final void mo15808m(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19045b(serialDescriptor.mo15779f(i8)));
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: n */
    public final boolean mo16156n(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return this.f50403d.f50163a;
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: o */
    public final Encoder mo16157o(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19172J(m19173L(c11576u, i8), c11576u.mo15783k(i8));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: p */
    public final void mo15809p(int i8) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Integer.valueOf(i8)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: q */
    public final Encoder mo15810q(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        if (AbstractC1147p.m2308T0(this.f50400a) == null) {
            return new C11934w(this.f50401b, this.f50402c, 0).mo15810q(serialDescriptor);
        }
        if (this.f50404e != null) {
            this.f50405f = serialDescriptor.mo15775b();
        }
        return m19172J(m19174M(), serialDescriptor);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: r */
    public final void mo16158r(int i8, int i9, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        mo19073N(m19173L(serialDescriptor, i8), AbstractC11858o.m19044a(Integer.valueOf(i9)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r0.f50172j != p423w7.EnumC11844a.f50138m) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r0, p398t7.C11145i.f47448i) == false) goto L29;
     */
    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo15811s(KSerializer kSerializer, Object obj) {
        String m19156i;
        AbstractC5444k.m9028h(kSerializer, "serializer");
        Object m2308T0 = AbstractC1147p.m2308T0(this.f50400a);
        AbstractC11847d abstractC11847d = this.f50401b;
        if (m2308T0 == null) {
            SerialDescriptor m19153f = AbstractC11931t.m19153f(abstractC11847d.f50144b, kSerializer.getDescriptor());
            if ((m19153f.mo15776c() instanceof AbstractC11141e) || m19153f.mo15776c() == C11144h.f47444f) {
                new C11934w(abstractC11847d, this.f50402c, 0).mo15811s(kSerializer, obj);
                return;
            }
        }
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
            this.f50404e = m19156i;
            this.f50405f = mo15775b;
        }
        kSerializer.serialize(this, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: t */
    public final void mo15812t(float f8) {
        m19171I(m19174M(), f8);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: u */
    public final void mo16159u(C11576U c11576u, int i8, float f8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        m19171I(m19173L(c11576u, i8), f8);
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: v */
    public final void mo16160v(SerialDescriptor serialDescriptor, int i8, double d8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        m19170H(m19173L(serialDescriptor, i8), d8);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: w */
    public final void mo15813w(long j8) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19044a(Long.valueOf(j8)));
    }

    @Override // p423w7.InterfaceC11861r
    /* renamed from: x */
    public final void mo19058x(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "element");
        if (this.f50404e == null || (abstractC11857n instanceof C11869z)) {
            mo15811s(C11859p.f50174a, abstractC11857n);
        } else {
            AbstractC11931t.m19166s(this.f50405f, abstractC11857n);
            throw null;
        }
    }

    @Override // p406u7.InterfaceC11322b
    /* renamed from: y */
    public final void mo16161y(C11576U c11576u, int i8, byte b8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        mo19073N(m19173L(c11576u, i8), AbstractC11858o.m19044a(Byte.valueOf(b8)));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* renamed from: z */
    public final void mo15814z(char c6) {
        String str = (String) m19174M();
        AbstractC5444k.m9028h(str, "tag");
        mo19073N(str, AbstractC11858o.m19045b(String.valueOf(c6)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11934w(AbstractC11847d abstractC11847d, InterfaceC5042c interfaceC5042c, int i8) {
        this(abstractC11847d, interfaceC5042c, (char) 0);
        this.f50406g = i8;
        switch (i8) {
            case 1:
                AbstractC5444k.m9028h(abstractC11847d, "json");
                AbstractC5444k.m9028h(interfaceC5042c, "nodeConsumer");
                this(abstractC11847d, interfaceC5042c, (char) 0);
                this.f50407h = new LinkedHashMap();
                break;
            case 2:
                AbstractC5444k.m9028h(abstractC11847d, "json");
                AbstractC5444k.m9028h(interfaceC5042c, "nodeConsumer");
                this(abstractC11847d, interfaceC5042c, (char) 0);
                this.f50407h = new ArrayList();
                break;
            default:
                AbstractC5444k.m9028h(abstractC11847d, "json");
                AbstractC5444k.m9028h(interfaceC5042c, "nodeConsumer");
                this.f50400a.add("primitive");
                break;
        }
    }
}
