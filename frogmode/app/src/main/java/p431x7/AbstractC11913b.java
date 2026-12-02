package p431x7;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p100L4.C2792A;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p266e7.AbstractC7056w;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p383r7.C10808d;
import p398t7.AbstractC11141e;
import p398t7.C11139c;
import p398t7.C11144h;
import p398t7.C11145i;
import p406u7.InterfaceC11321a;
import p414v7.AbstractC11584b;
import p414v7.C11557A;
import p414v7.C11576U;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11854k;
import p423w7.C11863t;
import p423w7.C11866w;
import p423w7.C11869z;
import p423w7.InterfaceC11855l;

/* renamed from: x7.b */
/* loaded from: classes3.dex */
public abstract class AbstractC11913b implements InterfaceC11855l, Decoder, InterfaceC11321a {

    /* renamed from: a */
    public final ArrayList f50359a = new ArrayList();

    /* renamed from: b */
    public boolean f50360b;

    /* renamed from: c */
    public final AbstractC11847d f50361c;

    /* renamed from: d */
    public final String f50362d;

    /* renamed from: e */
    public final C11854k f50363e;

    public AbstractC11913b(AbstractC11847d abstractC11847d, String str) {
        this.f50361c = abstractC11847d;
        this.f50362d = str;
        this.f50363e = abstractC11847d.f50143a;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: A */
    public final char mo16079A(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19118J(m19127S(c11576u, i8));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: B */
    public final short mo15785B() {
        return m19124P(m19129U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: C */
    public final String mo15786C() {
        return m19125Q(m19129U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: D */
    public final float mo15787D() {
        return m19120L(m19129U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: E */
    public final double mo15788E() {
        return m19119K(m19129U());
    }

    /* renamed from: F */
    public abstract AbstractC11857n mo19114F(String str);

    /* renamed from: G */
    public final AbstractC11857n m19115G() {
        AbstractC11857n mo19114F;
        String str = (String) AbstractC1147p.m2308T0(this.f50359a);
        return (str == null || (mo19114F = mo19114F(str)) == null) ? mo19128T() : mo19114F;
    }

    /* renamed from: H */
    public final boolean m19116H(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of boolean at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            Boolean m19047d = AbstractC11858o.m19047d(abstractC11841E);
            if (m19047d != null) {
                return m19047d.booleanValue();
            }
            m19132X(abstractC11841E, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "boolean", str);
            throw null;
        }
    }

    /* renamed from: I */
    public final byte m19117I(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of byte at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            int m19050g = AbstractC11858o.m19050g(abstractC11841E);
            Byte valueOf = (-128 > m19050g || m19050g > 127) ? null : Byte.valueOf((byte) m19050g);
            if (valueOf != null) {
                return valueOf.byteValue();
            }
            m19132X(abstractC11841E, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "byte", str);
            throw null;
        }
    }

    /* renamed from: J */
    public final char m19118J(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of char at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            String mo19035a = abstractC11841E.mo19035a();
            AbstractC5444k.m9028h(mo19035a, "<this>");
            int length = mo19035a.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return mo19035a.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "char", str);
            throw null;
        }
    }

    /* renamed from: K */
    public final double m19119K(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of double at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            C11557A c11557a = AbstractC11858o.f50173a;
            AbstractC5444k.m9028h(abstractC11841E, "<this>");
            double parseDouble = Double.parseDouble(abstractC11841E.mo19035a());
            C11854k c11854k = this.f50361c.f50143a;
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return parseDouble;
            }
            Double valueOf = Double.valueOf(parseDouble);
            String obj2 = m19115G().toString();
            AbstractC5444k.m9028h(obj2, "output");
            throw AbstractC11931t.m19150c(-1, AbstractC11931t.m19168u(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "double", str);
            throw null;
        }
    }

    /* renamed from: L */
    public final float m19120L(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of float at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            C11557A c11557a = AbstractC11858o.f50173a;
            AbstractC5444k.m9028h(abstractC11841E, "<this>");
            float parseFloat = Float.parseFloat(abstractC11841E.mo19035a());
            C11854k c11854k = this.f50361c.f50143a;
            if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                return parseFloat;
            }
            Float valueOf = Float.valueOf(parseFloat);
            String obj2 = m19115G().toString();
            AbstractC5444k.m9028h(obj2, "output");
            throw AbstractC11931t.m19150c(-1, AbstractC11931t.m19168u(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "float", str);
            throw null;
        }
    }

    /* renamed from: M */
    public final Decoder m19121M(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC5444k.m9028h(serialDescriptor, "inlineDescriptor");
        if (!AbstractC11908H.m19091b(serialDescriptor)) {
            this.f50359a.add(str);
            return this;
        }
        AbstractC11857n mo19114F = mo19114F(str);
        String mo15775b = serialDescriptor.mo15775b();
        if (mo19114F instanceof AbstractC11841E) {
            String mo19035a = ((AbstractC11841E) mo19114F).mo19035a();
            AbstractC11847d abstractC11847d = this.f50361c;
            AbstractC5444k.m9028h(abstractC11847d, "json");
            AbstractC5444k.m9028h(mo19035a, "source");
            return new C11926o(new C11909I(mo19035a), abstractC11847d);
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + m19131W(str), mo19114F.toString(), -1);
    }

    /* renamed from: N */
    public final int m19122N(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (mo19114F instanceof AbstractC11841E) {
            AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
            try {
                return AbstractC11858o.m19050g(abstractC11841E);
            } catch (IllegalArgumentException unused) {
                m19132X(abstractC11841E, "int", str);
                throw null;
            }
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of int at element: " + m19131W(str), mo19114F.toString(), -1);
    }

    /* renamed from: O */
    public final long m19123O(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of long at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            C11557A c11557a = AbstractC11858o.f50173a;
            AbstractC5444k.m9028h(abstractC11841E, "<this>");
            try {
                return new C11909I(abstractC11841E.mo19035a()).m19102i();
            } catch (C11927p e3) {
                throw new NumberFormatException(e3.getMessage());
            }
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "long", str);
            throw null;
        }
    }

    /* renamed from: P */
    public final short m19124P(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of short at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        try {
            int m19050g = AbstractC11858o.m19050g(abstractC11841E);
            Short valueOf = (-32768 > m19050g || m19050g > 32767) ? null : Short.valueOf((short) m19050g);
            if (valueOf != null) {
                return valueOf.shortValue();
            }
            m19132X(abstractC11841E, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m19132X(abstractC11841E, "short", str);
            throw null;
        }
    }

    /* renamed from: Q */
    public final String m19125Q(Object obj) {
        String str = (String) obj;
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        if (!(mo19114F instanceof AbstractC11841E)) {
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of string at element: " + m19131W(str), mo19114F.toString(), -1);
        }
        AbstractC11841E abstractC11841E = (AbstractC11841E) mo19114F;
        if (!(abstractC11841E instanceof C11863t)) {
            StringBuilder m8452w = AbstractC5147m.m8452w("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            m8452w.append(m19131W(str));
            throw AbstractC11931t.m19151d(m8452w.toString(), m19115G().toString(), -1);
        }
        C11863t c11863t = (C11863t) abstractC11841E;
        if (c11863t.f50177m || this.f50361c.f50143a.f50165c) {
            return c11863t.f50179o;
        }
        StringBuilder m8452w2 = AbstractC5147m.m8452w("String literal for key '", str, "' should be quoted at element: ");
        m8452w2.append(m19131W(str));
        m8452w2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw AbstractC11931t.m19151d(m8452w2.toString(), m19115G().toString(), -1);
    }

    /* renamed from: R */
    public String mo19126R(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return serialDescriptor.mo15779f(i8);
    }

    /* renamed from: S */
    public final String m19127S(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        String mo19126R = mo19126R(serialDescriptor, i8);
        AbstractC5444k.m9028h(mo19126R, "nestedName");
        return mo19126R;
    }

    /* renamed from: T */
    public abstract AbstractC11857n mo19128T();

    /* renamed from: U */
    public final Object m19129U() {
        ArrayList arrayList = this.f50359a;
        Object remove = arrayList.remove(AbstractC1148q.m2344g0(arrayList));
        this.f50360b = true;
        return remove;
    }

    /* renamed from: V */
    public final String m19130V() {
        ArrayList arrayList = this.f50359a;
        return arrayList.isEmpty() ? "$" : AbstractC1147p.m2306R0(arrayList, ".", "$.", null, 0, null, null, 60);
    }

    /* renamed from: W */
    public final String m19131W(String str) {
        AbstractC5444k.m9028h(str, "currentTag");
        return m19130V() + '.' + str;
    }

    /* renamed from: X */
    public final void m19132X(AbstractC11841E abstractC11841E, String str, String str2) {
        throw AbstractC11931t.m19151d("Failed to parse literal '" + abstractC11841E + "' as " + (AbstractC7056w.m12391I0(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + m19131W(str2), m19115G().toString(), -1);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: a */
    public InterfaceC11321a mo15789a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC11857n m19115G = m19115G();
        AbstractC8970b mo15776c = serialDescriptor.mo15776c();
        boolean m9023c = AbstractC5444k.m9023c(mo15776c, C11145i.f47446g);
        AbstractC11847d abstractC11847d = this.f50361c;
        if (m9023c || (mo15776c instanceof C11139c)) {
            String mo15775b = serialDescriptor.mo15775b();
            if (m19115G instanceof C11849f) {
                return new C11936y(abstractC11847d, (C11849f) m19115G);
            }
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11849f.class).m9017c() + ", but had " + AbstractC5458y.m9035a(m19115G.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + m19130V(), m19115G.toString(), -1);
        }
        if (!AbstractC5444k.m9023c(mo15776c, C11145i.f47447h)) {
            String mo15775b2 = serialDescriptor.mo15775b();
            if (m19115G instanceof C11869z) {
                return new C11935x(abstractC11847d, (C11869z) m19115G, this.f50362d, 8);
            }
            throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11869z.class).m9017c() + ", but had " + AbstractC5458y.m9035a(m19115G.getClass()).m9017c() + " as the serialized body of " + mo15775b2 + " at element: " + m19130V(), m19115G.toString(), -1);
        }
        SerialDescriptor m19153f = AbstractC11931t.m19153f(abstractC11847d.f50144b, serialDescriptor.mo15783k(0));
        AbstractC8970b mo15776c2 = m19153f.mo15776c();
        if (!(mo15776c2 instanceof AbstractC11141e) && !AbstractC5444k.m9023c(mo15776c2, C11144h.f47444f)) {
            throw AbstractC11931t.m19149b(m19153f);
        }
        String mo15775b3 = serialDescriptor.mo15775b();
        if (m19115G instanceof C11869z) {
            return new C11937z(abstractC11847d, (C11869z) m19115G);
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11869z.class).m9017c() + ", but had " + AbstractC5458y.m9035a(m19115G.getClass()).m9017c() + " as the serialized body of " + mo15775b3 + " at element: " + m19130V(), m19115G.toString(), -1);
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: b */
    public void mo16087b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    @Override // p423w7.InterfaceC11855l
    /* renamed from: c */
    public final AbstractC11847d mo19042c() {
        return this.f50361c;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: d */
    public final C2792A mo18535d() {
        return this.f50361c.f50144b;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: e */
    public final long mo15790e() {
        return m19123O(m19129U());
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: f */
    public final boolean mo16088f(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return m19116H(m19127S(serialDescriptor, i8));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: g */
    public final Object mo15791g(KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        if (!(kSerializer instanceof AbstractC11584b)) {
            return kSerializer.deserialize(this);
        }
        AbstractC11847d abstractC11847d = this.f50361c;
        C11854k c11854k = abstractC11847d.f50143a;
        AbstractC11584b abstractC11584b = (AbstractC11584b) kSerializer;
        String m19156i = AbstractC11931t.m19156i(abstractC11584b.getDescriptor(), abstractC11847d);
        AbstractC11857n m19115G = m19115G();
        String mo15775b = abstractC11584b.getDescriptor().mo15775b();
        if (m19115G instanceof C11869z) {
            C11869z c11869z = (C11869z) m19115G;
            AbstractC11857n abstractC11857n = (AbstractC11857n) c11869z.get(m19156i);
            try {
                return AbstractC11931t.m19163p(abstractC11847d, m19156i, c11869z, AbstractC10102f.m16053a0((AbstractC11584b) kSerializer, this, abstractC11857n != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n)) : null));
            } catch (C10808d e3) {
                String message = e3.getMessage();
                AbstractC5444k.m9025e(message);
                throw AbstractC11931t.m19151d(message, c11869z.toString(), -1);
            }
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11869z.class).m9017c() + ", but had " + AbstractC5458y.m9035a(m19115G.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + m19130V(), m19115G.toString(), -1);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: h */
    public final boolean mo15792h() {
        return m19116H(m19129U());
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: i */
    public final String mo16089i(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return m19125Q(m19127S(serialDescriptor, i8));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: j */
    public boolean mo15793j() {
        return !(m19115G() instanceof C11866w);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: k */
    public final char mo15794k() {
        return m19118J(m19129U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: l */
    public final int mo15795l(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        String str = (String) m19129U();
        AbstractC5444k.m9028h(str, "tag");
        AbstractC11857n mo19114F = mo19114F(str);
        String mo15775b = serialDescriptor.mo15775b();
        if (mo19114F instanceof AbstractC11841E) {
            return AbstractC11931t.m19159l(serialDescriptor, this.f50361c, ((AbstractC11841E) mo19114F).mo19035a(), "");
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(AbstractC11841E.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19114F.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + m19131W(str), mo19114F.toString(), -1);
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: m */
    public final byte mo16090m(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19117I(m19127S(c11576u, i8));
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: o */
    public final long mo16091o(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return m19123O(m19127S(serialDescriptor, i8));
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: p */
    public final Decoder mo16092p(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19121M(m19127S(c11576u, i8), c11576u.mo15783k(i8));
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: q */
    public final Object mo16093q(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        this.f50359a.add(m19127S(serialDescriptor, i8));
        Object mo15791g = (kSerializer.getDescriptor().mo15781i() || mo15793j()) ? mo15791g(kSerializer) : null;
        if (!this.f50360b) {
            m19129U();
        }
        this.f50360b = false;
        return mo15791g;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: r */
    public final Decoder mo15796r(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        if (AbstractC1147p.m2308T0(this.f50359a) != null) {
            return m19121M(m19129U(), serialDescriptor);
        }
        return new C11933v(this.f50361c, mo19128T(), this.f50362d).mo15796r(serialDescriptor);
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: s */
    public final double mo16094s(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return m19119K(m19127S(serialDescriptor, i8));
    }

    @Override // p423w7.InterfaceC11855l
    /* renamed from: t */
    public final AbstractC11857n mo19043t() {
        return m19115G();
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: u */
    public final Object mo16095u(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        this.f50359a.add(m19127S(serialDescriptor, i8));
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        Object mo15791g = mo15791g(kSerializer);
        if (!this.f50360b) {
            m19129U();
        }
        this.f50360b = false;
        return mo15791g;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: v */
    public final int mo15797v() {
        return m19122N(m19129U());
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: w */
    public final int mo16096w(SerialDescriptor serialDescriptor, int i8) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return m19122N(m19127S(serialDescriptor, i8));
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: x */
    public final float mo16097x(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19120L(m19127S(c11576u, i8));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* renamed from: y */
    public final byte mo15798y() {
        return m19117I(m19129U());
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: z */
    public final short mo16098z(C11576U c11576u, int i8) {
        AbstractC5444k.m9028h(c11576u, "descriptor");
        return m19124P(m19127S(c11576u, i8));
    }
}
