package p137Q0;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import p180V0.AbstractC4860i;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p195W6.AbstractC5444k;
import p198X0.C5608b;
import p235b1.C6299a;
import p235b1.C6301c;
import p235b1.C6308j;
import p235b1.C6310l;
import p235b1.C6312n;
import p235b1.InterfaceC6311m;
import p244c1.C6460o;
import p244c1.C6461p;
import p271f3.AbstractC7166j;
import p359p0.AbstractC10543s;
import p359p0.C10519a0;
import p359p0.C10548x;
import p377r0.AbstractC10743e;
import p395t2.AbstractC10980c;

/* renamed from: Q0.D */
/* loaded from: classes.dex */
public final class C3608D {

    /* renamed from: a */
    public final InterfaceC6311m f13072a;

    /* renamed from: b */
    public final long f13073b;

    /* renamed from: c */
    public final C4871t f13074c;

    /* renamed from: d */
    public final C4867p f13075d;

    /* renamed from: e */
    public final C4868q f13076e;

    /* renamed from: f */
    public final AbstractC4860i f13077f;

    /* renamed from: g */
    public final String f13078g;

    /* renamed from: h */
    public final long f13079h;

    /* renamed from: i */
    public final C6299a f13080i;

    /* renamed from: j */
    public final C6312n f13081j;

    /* renamed from: k */
    public final C5608b f13082k;

    /* renamed from: l */
    public final long f13083l;

    /* renamed from: m */
    public final C6308j f13084m;

    /* renamed from: n */
    public final C10519a0 f13085n;

    /* renamed from: o */
    public final C3643x f13086o;

    /* renamed from: p */
    public final AbstractC10743e f13087p;

    public C3608D(long j8, long j9, C4871t c4871t, C4867p c4867p, C4868q c4868q, AbstractC4860i abstractC4860i, String str, long j10, C6299a c6299a, C6312n c6312n, C5608b c5608b, long j11, C6308j c6308j, C10519a0 c10519a0, C3643x c3643x, AbstractC10743e abstractC10743e) {
        this(j8 != 16 ? new C6301c(j8) : C6310l.f25496a, j9, c4871t, c4867p, c4868q, abstractC4860i, str, j10, c6299a, c6312n, c5608b, j11, c6308j, c10519a0, c3643x, abstractC10743e);
    }

    /* renamed from: a */
    public final boolean m6692a(C3608D c3608d) {
        if (this == c3608d) {
            return true;
        }
        return C6460o.m11151a(this.f13073b, c3608d.f13073b) && AbstractC5444k.m9023c(this.f13074c, c3608d.f13074c) && AbstractC5444k.m9023c(this.f13075d, c3608d.f13075d) && AbstractC5444k.m9023c(this.f13076e, c3608d.f13076e) && AbstractC5444k.m9023c(this.f13077f, c3608d.f13077f) && AbstractC5444k.m9023c(this.f13078g, c3608d.f13078g) && C6460o.m11151a(this.f13079h, c3608d.f13079h) && AbstractC5444k.m9023c(this.f13080i, c3608d.f13080i) && AbstractC5444k.m9023c(this.f13081j, c3608d.f13081j) && AbstractC5444k.m9023c(this.f13082k, c3608d.f13082k) && C10548x.m17062d(this.f13083l, c3608d.f13083l) && AbstractC5444k.m9023c(this.f13086o, c3608d.f13086o);
    }

    /* renamed from: b */
    public final boolean m6693b(C3608D c3608d) {
        return AbstractC5444k.m9023c(this.f13072a, c3608d.f13072a) && AbstractC5444k.m9023c(this.f13084m, c3608d.f13084m) && AbstractC5444k.m9023c(this.f13085n, c3608d.f13085n) && AbstractC5444k.m9023c(this.f13087p, c3608d.f13087p);
    }

    /* renamed from: c */
    public final C3608D m6694c(C3608D c3608d) {
        if (c3608d == null) {
            return this;
        }
        InterfaceC6311m interfaceC6311m = c3608d.f13072a;
        return AbstractC3610F.m6695a(this, interfaceC6311m.mo10872b(), interfaceC6311m.mo10875e(), interfaceC6311m.mo10871a(), c3608d.f13073b, c3608d.f13074c, c3608d.f13075d, c3608d.f13076e, c3608d.f13077f, c3608d.f13078g, c3608d.f13079h, c3608d.f13080i, c3608d.f13081j, c3608d.f13082k, c3608d.f13083l, c3608d.f13084m, c3608d.f13085n, c3608d.f13086o, c3608d.f13087p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3608D)) {
            return false;
        }
        C3608D c3608d = (C3608D) obj;
        return m6692a(c3608d) && m6693b(c3608d);
    }

    public final int hashCode() {
        InterfaceC6311m interfaceC6311m = this.f13072a;
        long mo10872b = interfaceC6311m.mo10872b();
        int i8 = C10548x.f44722j;
        int m12518l = AbstractC7166j.m12518l(mo10872b) * 31;
        AbstractC10543s mo10875e = interfaceC6311m.mo10875e();
        int floatToIntBits = (Float.floatToIntBits(interfaceC6311m.mo10871a()) + ((m12518l + (mo10875e != null ? mo10875e.hashCode() : 0)) * 31)) * 31;
        C6461p[] c6461pArr = C6460o.f26003b;
        int m12518l2 = (AbstractC7166j.m12518l(this.f13073b) + floatToIntBits) * 31;
        C4871t c4871t = this.f13074c;
        int i9 = (m12518l2 + (c4871t != null ? c4871t.f19477m : 0)) * 31;
        C4867p c4867p = this.f13075d;
        int i10 = (i9 + (c4867p != null ? c4867p.f19464a : 0)) * 31;
        C4868q c4868q = this.f13076e;
        int i11 = (i10 + (c4868q != null ? c4868q.f19465a : 0)) * 31;
        AbstractC4860i abstractC4860i = this.f13077f;
        int hashCode = (i11 + (abstractC4860i != null ? abstractC4860i.hashCode() : 0)) * 31;
        String str = this.f13078g;
        int m12518l3 = (AbstractC7166j.m12518l(this.f13079h) + ((hashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31;
        C6299a c6299a = this.f13080i;
        int floatToIntBits2 = (m12518l3 + (c6299a != null ? Float.floatToIntBits(c6299a.f25474a) : 0)) * 31;
        C6312n c6312n = this.f13081j;
        int hashCode2 = (floatToIntBits2 + (c6312n != null ? c6312n.hashCode() : 0)) * 31;
        C5608b c5608b = this.f13082k;
        int m17929k = AbstractC10980c.m17929k((hashCode2 + (c5608b != null ? c5608b.f22429m.hashCode() : 0)) * 31, this.f13083l, 31);
        C6308j c6308j = this.f13084m;
        int i12 = (m17929k + (c6308j != null ? c6308j.f25494a : 0)) * 31;
        C10519a0 c10519a0 = this.f13085n;
        int hashCode3 = (i12 + (c10519a0 != null ? c10519a0.hashCode() : 0)) * 31;
        C3643x c3643x = this.f13086o;
        int hashCode4 = (hashCode3 + (c3643x != null ? c3643x.hashCode() : 0)) * 31;
        AbstractC10743e abstractC10743e = this.f13087p;
        return hashCode4 + (abstractC10743e != null ? abstractC10743e.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        InterfaceC6311m interfaceC6311m = this.f13072a;
        sb.append((Object) C10548x.m17068j(interfaceC6311m.mo10872b()));
        sb.append(", brush=");
        sb.append(interfaceC6311m.mo10875e());
        sb.append(", alpha=");
        sb.append(interfaceC6311m.mo10871a());
        sb.append(", fontSize=");
        sb.append((Object) C6460o.m11154d(this.f13073b));
        sb.append(", fontWeight=");
        sb.append(this.f13074c);
        sb.append(", fontStyle=");
        sb.append(this.f13075d);
        sb.append(", fontSynthesis=");
        sb.append(this.f13076e);
        sb.append(", fontFamily=");
        sb.append(this.f13077f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f13078g);
        sb.append(", letterSpacing=");
        sb.append((Object) C6460o.m11154d(this.f13079h));
        sb.append(", baselineShift=");
        sb.append(this.f13080i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f13081j);
        sb.append(", localeList=");
        sb.append(this.f13082k);
        sb.append(", background=");
        AbstractC10980c.m17934p(this.f13083l, ", textDecoration=", sb);
        sb.append(this.f13084m);
        sb.append(", shadow=");
        sb.append(this.f13085n);
        sb.append(", platformStyle=");
        sb.append(this.f13086o);
        sb.append(", drawStyle=");
        sb.append(this.f13087p);
        sb.append(')');
        return sb.toString();
    }

    public C3608D(InterfaceC6311m interfaceC6311m, long j8, C4871t c4871t, C4867p c4867p, C4868q c4868q, AbstractC4860i abstractC4860i, String str, long j9, C6299a c6299a, C6312n c6312n, C5608b c5608b, long j10, C6308j c6308j, C10519a0 c10519a0, C3643x c3643x, AbstractC10743e abstractC10743e) {
        this.f13072a = interfaceC6311m;
        this.f13073b = j8;
        this.f13074c = c4871t;
        this.f13075d = c4867p;
        this.f13076e = c4868q;
        this.f13077f = abstractC4860i;
        this.f13078g = str;
        this.f13079h = j9;
        this.f13080i = c6299a;
        this.f13081j = c6312n;
        this.f13082k = c5608b;
        this.f13083l = j10;
        this.f13084m = c6308j;
        this.f13085n = c10519a0;
        this.f13086o = c3643x;
        this.f13087p = abstractC10743e;
    }

    public C3608D(long j8, long j9, C4871t c4871t, C4867p c4867p, C4868q c4868q, AbstractC4860i abstractC4860i, String str, long j10, C6299a c6299a, C6312n c6312n, C5608b c5608b, long j11, C6308j c6308j, C10519a0 c10519a0, int i8) {
        this((i8 & 1) != 0 ? C10548x.f44721i : j8, (i8 & 2) != 0 ? C6460o.f26004c : j9, (i8 & 4) != 0 ? null : c4871t, (i8 & 8) != 0 ? null : c4867p, (i8 & 16) != 0 ? null : c4868q, (i8 & 32) != 0 ? null : abstractC4860i, (i8 & 64) != 0 ? null : str, (i8 & 128) != 0 ? C6460o.f26004c : j10, (i8 & 256) != 0 ? null : c6299a, (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? null : c6312n, (i8 & 1024) != 0 ? null : c5608b, (i8 & 2048) != 0 ? C10548x.f44721i : j11, (i8 & 4096) != 0 ? null : c6308j, (i8 & 8192) != 0 ? null : c10519a0, (C3643x) null, (AbstractC10743e) null);
    }
}
