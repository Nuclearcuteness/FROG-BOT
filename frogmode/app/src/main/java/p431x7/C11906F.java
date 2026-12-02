package p431x7;

import java.util.ArrayList;
import java.util.Arrays;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import p008B.AbstractC0203L;
import p035E.C0698o0;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p070I0.C1639s;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10102f;
import p340m7.C10225w;
import p383r7.C10805a;
import p383r7.C10808d;
import p398t7.C11144h;
import p406u7.InterfaceC11321a;
import p414v7.AbstractC11584b;
import p414v7.C11619t;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11854k;
import p423w7.C11869z;
import p423w7.InterfaceC11855l;

/* renamed from: x7.F */
/* loaded from: classes.dex */
public final class C11906F extends AbstractC10102f implements InterfaceC11855l {

    /* renamed from: j */
    public final AbstractC11847d f50326j;

    /* renamed from: k */
    public final EnumC11911K f50327k;

    /* renamed from: l */
    public final AbstractC11912a f50328l;

    /* renamed from: m */
    public final C2792A f50329m;

    /* renamed from: n */
    public int f50330n;

    /* renamed from: o */
    public C10225w f50331o;

    /* renamed from: p */
    public final C11854k f50332p;

    /* renamed from: q */
    public final C11928q f50333q;

    public C11906F(AbstractC11847d abstractC11847d, EnumC11911K enumC11911K, AbstractC11912a abstractC11912a, SerialDescriptor serialDescriptor, C10225w c10225w) {
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        this.f50326j = abstractC11847d;
        this.f50327k = enumC11911K;
        this.f50328l = abstractC11912a;
        this.f50329m = abstractC11847d.f50144b;
        this.f50330n = -1;
        this.f50331o = c10225w;
        C11854k c11854k = abstractC11847d.f50143a;
        this.f50332p = c11854k;
        this.f50333q = c11854k.f50167e ? null : new C11928q(serialDescriptor);
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: B */
    public final short mo15785B() {
        AbstractC11912a abstractC11912a = this.f50328l;
        long m19102i = abstractC11912a.m19102i();
        short s7 = (short) m19102i;
        if (m19102i == s7) {
            return s7;
        }
        AbstractC11912a.m19094r(abstractC11912a, "Failed to parse short for input '" + m19102i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: C */
    public final String mo15786C() {
        C11854k c11854k = this.f50332p;
        AbstractC11912a abstractC11912a = this.f50328l;
        return c11854k.f50165c ? abstractC11912a.m19106m() : abstractC11912a.m19103j();
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: D */
    public final float mo15787D() {
        AbstractC11912a abstractC11912a = this.f50328l;
        String m19105l = abstractC11912a.m19105l();
        try {
            float parseFloat = Float.parseFloat(m19105l);
            C11854k c11854k = this.f50326j.f50143a;
            if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                return parseFloat;
            }
            AbstractC11931t.m19165r(abstractC11912a, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'float' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: E */
    public final double mo15788E() {
        AbstractC11912a abstractC11912a = this.f50328l;
        String m19105l = abstractC11912a.m19105l();
        try {
            double parseDouble = Double.parseDouble(m19105l);
            C11854k c11854k = this.f50326j.f50143a;
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return parseDouble;
            }
            AbstractC11931t.m19165r(abstractC11912a, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Failed to parse type 'double' for input '", m19105l), 0, null, 6);
            throw null;
        }
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: a */
    public final InterfaceC11321a mo15789a(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC11847d abstractC11847d = this.f50326j;
        EnumC11911K m19164q = AbstractC11931t.m19164q(serialDescriptor, abstractC11847d);
        AbstractC11912a abstractC11912a = this.f50328l;
        C0698o0 c0698o0 = abstractC11912a.f50356b;
        int i8 = c0698o0.f2457n + 1;
        c0698o0.f2457n = i8;
        Object[] objArr = (Object[]) c0698o0.f2458o;
        if (i8 == objArr.length) {
            int i9 = i8 * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i9);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            c0698o0.f2458o = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) c0698o0.f2459p, i9);
            AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
            c0698o0.f2459p = copyOf2;
        }
        ((Object[]) c0698o0.f2458o)[i8] = serialDescriptor;
        abstractC11912a.mo19085h(m19164q.f50353m);
        if (abstractC11912a.m19112x() == 4) {
            AbstractC11912a.m19094r(abstractC11912a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int ordinal = m19164q.ordinal();
        if (ordinal == 1 || ordinal == 2 || ordinal == 3) {
            return new C11906F(this.f50326j, m19164q, abstractC11912a, serialDescriptor, this.f50331o);
        }
        if (this.f50327k == m19164q && abstractC11847d.f50143a.f50167e) {
            return this;
        }
        return new C11906F(this.f50326j, m19164q, abstractC11912a, serialDescriptor, this.f50331o);
    }

    @Override // p333m0.AbstractC10102f, p406u7.InterfaceC11321a
    /* renamed from: b */
    public final void mo16087b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        if (this.f50326j.f50143a.f50164b && serialDescriptor.mo15778e() == 0) {
            while (mo18536n(serialDescriptor) != -1) {
            }
        }
        AbstractC11912a abstractC11912a = this.f50328l;
        if (abstractC11912a.m19096C()) {
            AbstractC11931t.m19160m(abstractC11912a, "");
            throw null;
        }
        abstractC11912a.mo19085h(this.f50327k.f50354n);
        C0698o0 c0698o0 = abstractC11912a.f50356b;
        int i8 = c0698o0.f2457n;
        int[] iArr = (int[]) c0698o0.f2459p;
        if (iArr[i8] == -2) {
            iArr[i8] = -1;
            c0698o0.f2457n = i8 - 1;
        }
        int i9 = c0698o0.f2457n;
        if (i9 != -1) {
            c0698o0.f2457n = i9 - 1;
        }
    }

    @Override // p423w7.InterfaceC11855l
    /* renamed from: c */
    public final AbstractC11847d mo19042c() {
        return this.f50326j;
    }

    @Override // p406u7.InterfaceC11321a
    /* renamed from: d */
    public final C2792A mo18535d() {
        return this.f50329m;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: e */
    public final long mo15790e() {
        return this.f50328l.m19102i();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011c  */
    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15791g(KSerializer kSerializer) {
        String message;
        AbstractC11847d abstractC11847d = this.f50326j;
        AbstractC11912a abstractC11912a = this.f50328l;
        C0698o0 c0698o0 = abstractC11912a.f50356b;
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        try {
        } catch (C10805a e3) {
            message = e3.getMessage();
            AbstractC5444k.m9025e(message);
            if (!AbstractC7049p.m12340O0(message, "at path", false)) {
            }
        }
        if (!(kSerializer instanceof AbstractC11584b)) {
            return kSerializer.deserialize(this);
        }
        C11854k c11854k = abstractC11847d.f50143a;
        String m19156i = AbstractC11931t.m19156i(((AbstractC11584b) kSerializer).getDescriptor(), abstractC11847d);
        String mo19088w = abstractC11912a.mo19088w(m19156i, this.f50332p.f50165c);
        if (mo19088w != null) {
            try {
                KSerializer m16053a0 = AbstractC10102f.m16053a0((AbstractC11584b) kSerializer, this, mo19088w);
                C10225w c10225w = new C10225w();
                c10225w.f43614b = m19156i;
                this.f50331o = c10225w;
                return m16053a0.deserialize(this);
            } catch (C10808d e8) {
                String message2 = e8.getMessage();
                AbstractC5444k.m9025e(message2);
                String m12364m1 = AbstractC7049p.m12364m1(AbstractC7049p.m12376y1('\n', message2, message2), ".");
                String message3 = e8.getMessage();
                AbstractC5444k.m9025e(message3);
                AbstractC11912a.m19094r(abstractC11912a, m12364m1, 0, AbstractC7049p.m12373v1('\n', message3, ""), 2);
                throw null;
            }
        }
        if (!(kSerializer instanceof AbstractC11584b)) {
            return kSerializer.deserialize(this);
        }
        C11854k c11854k2 = abstractC11847d.f50143a;
        String m19156i2 = AbstractC11931t.m19156i(((AbstractC11584b) kSerializer).getDescriptor(), abstractC11847d);
        AbstractC11857n mo19043t = mo19043t();
        String mo15775b = ((AbstractC11584b) kSerializer).getDescriptor().mo15775b();
        if (mo19043t instanceof C11869z) {
            C11869z c11869z = (C11869z) mo19043t;
            AbstractC11857n abstractC11857n = (AbstractC11857n) c11869z.get(m19156i2);
            try {
                return AbstractC11931t.m19163p(abstractC11847d, m19156i2, c11869z, AbstractC10102f.m16053a0((AbstractC11584b) kSerializer, this, abstractC11857n != null ? AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n)) : null));
            } catch (C10808d e9) {
                String message4 = e9.getMessage();
                AbstractC5444k.m9025e(message4);
                throw AbstractC11931t.m19151d(message4, c11869z.toString(), -1);
            }
        }
        throw AbstractC11931t.m19151d("Expected " + AbstractC5458y.m9035a(C11869z.class).m9017c() + ", but had " + AbstractC5458y.m9035a(mo19043t.getClass()).m9017c() + " as the serialized body of " + mo15775b + " at element: " + c0698o0.m1563g(), mo19043t.toString(), -1);
        message = e3.getMessage();
        AbstractC5444k.m9025e(message);
        if (!AbstractC7049p.m12340O0(message, "at path", false)) {
            throw e3;
        }
        throw new C10805a(e3.f45992m, e3.getMessage() + " at path: " + c0698o0.m1563g(), e3);
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: h */
    public final boolean mo15792h() {
        boolean z8;
        boolean z9;
        AbstractC11912a abstractC11912a = this.f50328l;
        int mo19078A = abstractC11912a.mo19078A();
        if (mo19078A == abstractC11912a.mo19087u().length()) {
            AbstractC11912a.m19094r(abstractC11912a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC11912a.mo19087u().charAt(mo19078A) == '\"') {
            mo19078A++;
            z8 = true;
        } else {
            z8 = false;
        }
        int mo19089z = abstractC11912a.mo19089z(mo19078A);
        if (mo19089z >= abstractC11912a.mo19087u().length() || mo19089z == -1) {
            AbstractC11912a.m19094r(abstractC11912a, "EOF", 0, null, 6);
            throw null;
        }
        int i8 = mo19089z + 1;
        int charAt = abstractC11912a.mo19087u().charAt(mo19089z) | ' ';
        if (charAt == 102) {
            abstractC11912a.m19100d(i8, "alse");
            z9 = false;
        } else {
            if (charAt != 116) {
                AbstractC11912a.m19094r(abstractC11912a, "Expected valid boolean literal prefix, but had '" + abstractC11912a.m19105l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC11912a.m19100d(i8, "rue");
            z9 = true;
        }
        if (!z8) {
            return z9;
        }
        if (abstractC11912a.f50355a == abstractC11912a.mo19087u().length()) {
            AbstractC11912a.m19094r(abstractC11912a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC11912a.mo19087u().charAt(abstractC11912a.f50355a) == '\"') {
            abstractC11912a.f50355a++;
            return z9;
        }
        AbstractC11912a.m19094r(abstractC11912a, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: j */
    public final boolean mo15793j() {
        C11928q c11928q = this.f50333q;
        return ((c11928q != null ? c11928q.f50391b : false) || this.f50328l.m19097D(true)) ? false : true;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: k */
    public final char mo15794k() {
        AbstractC11912a abstractC11912a = this.f50328l;
        String m19105l = abstractC11912a.m19105l();
        if (m19105l.length() == 1) {
            return m19105l.charAt(0);
        }
        AbstractC11912a.m19094r(abstractC11912a, AbstractC0203L.m508i('\'', "Expected single char, but got '", m19105l), 0, null, 6);
        throw null;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: l */
    public final int mo15795l(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "enumDescriptor");
        return AbstractC11931t.m19159l(serialDescriptor, this.f50326j, mo15786C(), " at path ".concat(this.f50328l.f50356b.m1563g()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0128, code lost:
    
        r1 = r12.f50390a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x012c, code lost:
    
        if (r10 >= 64) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x012e, code lost:
    
        r1.f49275c |= 1 << r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0138, code lost:
    
        r3 = (r10 >>> 6) - 1;
        r1 = r1.f49276d;
        r1[r3] = r1[r3] | (1 << (r10 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0162, code lost:
    
        r4.m19109q(p008B.AbstractC0203L.m508i('\'', "Encountered an unknown key '", r8), p266e7.AbstractC7049p.m12356e1(0, 6, r4.mo19079B(0, r4.f50355a), r8), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x017d, code lost:
    
        throw null;
     */
    @Override // p406u7.InterfaceC11321a
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo18536n(SerialDescriptor serialDescriptor) {
        int m19158k;
        boolean z8;
        boolean z9;
        String m19113y;
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        EnumC11911K enumC11911K = this.f50327k;
        int ordinal = enumC11911K.ordinal();
        AbstractC11912a abstractC11912a = this.f50328l;
        boolean z10 = true;
        boolean z11 = false;
        char c6 = ':';
        AbstractC11847d abstractC11847d = this.f50326j;
        int i8 = -1;
        C0698o0 c0698o0 = abstractC11912a.f50356b;
        if (ordinal == 0) {
            boolean m19096C = abstractC11912a.m19096C();
            while (true) {
                boolean mo19082c = abstractC11912a.mo19082c();
                C11928q c11928q = this.f50333q;
                if (mo19082c) {
                    C11854k c11854k = this.f50332p;
                    boolean z12 = c11854k.f50165c;
                    String m19106m = z12 ? abstractC11912a.m19106m() : abstractC11912a.mo19083e();
                    abstractC11912a.mo19085h(c6);
                    m19158k = AbstractC11931t.m19158k(serialDescriptor, abstractC11847d, m19106m);
                    if (m19158k == -3) {
                        z8 = false;
                        z9 = true;
                    } else {
                        if (!c11854k.f50169g) {
                            break;
                        }
                        boolean mo15784l = serialDescriptor.mo15784l(m19158k);
                        SerialDescriptor mo15783k = serialDescriptor.mo15783k(m19158k);
                        if (!mo15784l || mo15783k.mo15781i() || !abstractC11912a.m19097D(z10)) {
                            if (!AbstractC5444k.m9023c(mo15783k.mo15776c(), C11144h.f47444f) || ((mo15783k.mo15781i() && abstractC11912a.m19097D(false)) || (m19113y = abstractC11912a.m19113y(z12)) == null)) {
                                break;
                            }
                            int m19158k2 = AbstractC11931t.m19158k(mo15783k, abstractC11847d, m19113y);
                            boolean z13 = !abstractC11847d.f50143a.f50167e && mo15783k.mo15781i();
                            if (m19158k2 != -3 || (!mo15784l && !z13)) {
                                break;
                            }
                            abstractC11912a.m19103j();
                        }
                        z8 = abstractC11912a.m19096C();
                        z9 = false;
                    }
                    if (z9) {
                        if (!c11854k.f50164b) {
                            C10225w c10225w = this.f50331o;
                            if (c10225w == null || !AbstractC5444k.m9023c(c10225w.f43614b, m19106m)) {
                                break;
                            }
                            c10225w.f43614b = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte m19112x = abstractC11912a.m19112x();
                        if (m19112x == 8 || m19112x == 6) {
                            while (true) {
                                byte m19112x2 = abstractC11912a.m19112x();
                                if (m19112x2 != 1) {
                                    if (m19112x2 == 8 || m19112x2 == 6) {
                                        arrayList.add(Byte.valueOf(m19112x2));
                                    } else if (m19112x2 == 9) {
                                        if (((Number) AbstractC1147p.m2307S0(arrayList)).byteValue() != 8) {
                                            throw AbstractC11931t.m19151d("found ] instead of } at path: " + c0698o0, abstractC11912a.mo19087u(), abstractC11912a.f50355a);
                                        }
                                        AbstractC1154w.m2359B0(arrayList);
                                    } else if (m19112x2 == 7) {
                                        if (((Number) AbstractC1147p.m2307S0(arrayList)).byteValue() != 6) {
                                            throw AbstractC11931t.m19151d("found } instead of ] at path: " + c0698o0, abstractC11912a.mo19087u(), abstractC11912a.f50355a);
                                        }
                                        AbstractC1154w.m2359B0(arrayList);
                                    } else if (m19112x2 == 10) {
                                        AbstractC11912a.m19094r(abstractC11912a, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    abstractC11912a.mo19084f();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z12) {
                                    abstractC11912a.m19105l();
                                } else {
                                    abstractC11912a.mo19083e();
                                }
                            }
                        } else {
                            abstractC11912a.m19105l();
                        }
                        m19096C = abstractC11912a.m19096C();
                    } else {
                        m19096C = z8;
                    }
                    z10 = true;
                    c6 = ':';
                } else {
                    int i9 = 0;
                    if (m19096C) {
                        C11854k c11854k2 = abstractC11847d.f50143a;
                        AbstractC11931t.m19160m(abstractC11912a, "object");
                        throw null;
                    }
                    if (c11928q != null) {
                        C11619t c11619t = c11928q.f50390a;
                        SerialDescriptor serialDescriptor2 = c11619t.f49273a;
                        int mo15778e = serialDescriptor2.mo15778e();
                        while (true) {
                            long j8 = c11619t.f49275c;
                            C1639s c1639s = c11619t.f49274b;
                            long j9 = -1;
                            if (j8 != -1) {
                                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j8);
                                c11619t.f49275c |= 1 << numberOfTrailingZeros;
                                if (((Boolean) c1639s.mo3i(serialDescriptor2, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                    i8 = numberOfTrailingZeros;
                                    break;
                                }
                            } else if (mo15778e > 64) {
                                long[] jArr = c11619t.f49276d;
                                int length = jArr.length;
                                loop3: while (i9 < length) {
                                    int i10 = i9 + 1;
                                    int i11 = i10 * 64;
                                    long j10 = jArr[i9];
                                    while (j10 != j9) {
                                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j10);
                                        j10 |= 1 << numberOfTrailingZeros2;
                                        int i12 = numberOfTrailingZeros2 + i11;
                                        if (((Boolean) c1639s.mo3i(serialDescriptor2, Integer.valueOf(i12))).booleanValue()) {
                                            jArr[i9] = j10;
                                            i8 = i12;
                                            break loop3;
                                        }
                                        j9 = -1;
                                    }
                                    jArr[i9] = j10;
                                    i9 = i10;
                                    j9 = -1;
                                }
                            }
                        }
                    }
                    i8 = -1;
                }
            }
            i8 = m19158k;
        } else if (ordinal != 2) {
            boolean m19096C2 = abstractC11912a.m19096C();
            if (abstractC11912a.mo19082c()) {
                int i13 = this.f50330n;
                if (i13 != -1 && !m19096C2) {
                    AbstractC11912a.m19094r(abstractC11912a, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i8 = i13 + 1;
                this.f50330n = i8;
            } else if (m19096C2) {
                C11854k c11854k3 = abstractC11847d.f50143a;
                AbstractC11931t.m19160m(abstractC11912a, "array");
                throw null;
            }
        } else {
            int i14 = this.f50330n;
            boolean z14 = i14 % 2 != 0;
            if (!z14) {
                abstractC11912a.mo19085h(':');
            } else if (i14 != -1) {
                z11 = abstractC11912a.m19096C();
            }
            if (abstractC11912a.mo19082c()) {
                if (z14) {
                    if (this.f50330n == -1) {
                        int i15 = abstractC11912a.f50355a;
                        if (z11) {
                            AbstractC11912a.m19094r(abstractC11912a, "Unexpected leading comma", i15, null, 4);
                            throw null;
                        }
                    } else {
                        int i16 = abstractC11912a.f50355a;
                        if (!z11) {
                            AbstractC11912a.m19094r(abstractC11912a, "Expected comma after the key-value pair", i16, null, 4);
                            throw null;
                        }
                    }
                }
                i8 = this.f50330n + 1;
                this.f50330n = i8;
            } else if (z11) {
                C11854k c11854k4 = abstractC11847d.f50143a;
                AbstractC11931t.m19160m(abstractC11912a, "object");
                throw null;
            }
        }
        if (enumC11911K != EnumC11911K.f50349q) {
            ((int[]) c0698o0.f2459p)[c0698o0.f2457n] = i8;
        }
        return i8;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: r */
    public final Decoder mo15796r(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        return AbstractC11908H.m19091b(serialDescriptor) ? new C11926o(this.f50328l, this.f50326j) : this;
    }

    @Override // p423w7.InterfaceC11855l
    /* renamed from: t */
    public final AbstractC11857n mo19043t() {
        return new C11904D(this.f50326j.f50143a, this.f50328l).m19075b();
    }

    @Override // p333m0.AbstractC10102f, p406u7.InterfaceC11321a
    /* renamed from: u */
    public final Object mo16095u(SerialDescriptor serialDescriptor, int i8, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        boolean z8 = this.f50327k == EnumC11911K.f50349q && (i8 & 1) == 0;
        C0698o0 c0698o0 = this.f50328l.f50356b;
        if (z8) {
            int[] iArr = (int[]) c0698o0.f2459p;
            int i9 = c0698o0.f2457n;
            if (iArr[i9] == -2) {
                ((Object[]) c0698o0.f2458o)[i9] = C11932u.f50398a;
            }
        }
        Object mo16095u = super.mo16095u(serialDescriptor, i8, kSerializer, obj);
        if (z8) {
            int[] iArr2 = (int[]) c0698o0.f2459p;
            int i10 = c0698o0.f2457n;
            if (iArr2[i10] != -2) {
                int i11 = i10 + 1;
                c0698o0.f2457n = i11;
                Object[] objArr = (Object[]) c0698o0.f2458o;
                if (i11 == objArr.length) {
                    int i12 = i11 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i12);
                    AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                    c0698o0.f2458o = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) c0698o0.f2459p, i12);
                    AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
                    c0698o0.f2459p = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) c0698o0.f2458o;
            int i13 = c0698o0.f2457n;
            objArr2[i13] = mo16095u;
            ((int[]) c0698o0.f2459p)[i13] = -2;
        }
        return mo16095u;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: v */
    public final int mo15797v() {
        AbstractC11912a abstractC11912a = this.f50328l;
        long m19102i = abstractC11912a.m19102i();
        int i8 = (int) m19102i;
        if (m19102i == i8) {
            return i8;
        }
        AbstractC11912a.m19094r(abstractC11912a, "Failed to parse int for input '" + m19102i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p333m0.AbstractC10102f, kotlinx.serialization.encoding.Decoder
    /* renamed from: y */
    public final byte mo15798y() {
        AbstractC11912a abstractC11912a = this.f50328l;
        long m19102i = abstractC11912a.m19102i();
        byte b8 = (byte) m19102i;
        if (m19102i == b8) {
            return b8;
        }
        AbstractC11912a.m19094r(abstractC11912a, "Failed to parse byte for input '" + m19102i + '\'', 0, null, 6);
        throw null;
    }
}
