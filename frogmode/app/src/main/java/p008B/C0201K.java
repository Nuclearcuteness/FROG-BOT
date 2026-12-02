package p008B;

import p041E6.C0907f;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p384s.C10828h;
import p407v.AbstractC11375i;

/* renamed from: B.K */
/* loaded from: classes3.dex */
public final class C0201K {

    /* renamed from: a */
    public final C0211T f697a;

    /* renamed from: b */
    public final long f698b;

    /* renamed from: c */
    public final int f699c;

    /* renamed from: d */
    public final int f700d;

    public C0201K(C0211T c0211t, long j8, int i8, int i9) {
        this.f697a = c0211t;
        this.f698b = j8;
        this.f699c = i8;
        this.f700d = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0197I m494a(C0199J c0199j, boolean z8, int i8, int i9, int i10, int i11) {
        C0197I c0197i;
        InterfaceC0996I interfaceC0996I;
        C10828h c10828h;
        AbstractC1007U abstractC1007U;
        if (c0199j.f695b) {
            C0211T c0211t = this.f697a;
            c0211t.getClass();
            int m18602c = AbstractC11375i.m18602c(2);
            boolean z9 = true;
            if (m18602c != 0 && m18602c != 1) {
                if (m18602c != 2 && m18602c != 3) {
                    throw new C0907f();
                }
                if (z8) {
                    interfaceC0996I = c0211t.f728a;
                    c10828h = c0211t.f732e;
                    abstractC1007U = c0211t.f729b;
                } else {
                    interfaceC0996I = (i8 < -1 || i9 < 0) ? null : c0211t.f730c;
                    c10828h = c0211t.f733f;
                    abstractC1007U = c0211t.f731d;
                }
                if (interfaceC0996I != null) {
                    AbstractC5444k.m9025e(c10828h);
                    c0197i = new C0197I(interfaceC0996I, abstractC1007U, c10828h.f46051a);
                    if (c0197i != null) {
                        if (i8 < 0 || (i11 != 0 && (i10 - ((int) (c0197i.f690c >> 32)) < 0 || i11 >= Integer.MAX_VALUE))) {
                            z9 = false;
                        }
                        c0197i.f691d = z9;
                        return c0197i;
                    }
                }
            }
            c0197i = null;
            if (c0197i != null) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0054, code lost:
    
        if ((((int) (r22 >> 32)) - ((int) (r12 >> 32))) < 0) goto L21;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0199J m495b(boolean z8, int i8, long j8, C10828h c10828h, int i9, int i10, int i11, boolean z9, boolean z10) {
        long j9;
        int i12;
        int i13 = i10 + i11;
        if (c10828h == null) {
            return new C0199J(true, true);
        }
        C0211T c0211t = this.f697a;
        c0211t.getClass();
        if (i9 < Integer.MAX_VALUE) {
            int i14 = (int) (j8 & 4294967295L);
            long j10 = c10828h.f46051a;
            if (i14 - ((int) (j10 & 4294967295L)) >= 0) {
                int i15 = this.f699c;
                int i16 = this.f700d;
                long j11 = this.f698b;
                if (i8 != 0) {
                    if (i8 >= Integer.MAX_VALUE) {
                        j9 = 4294967295L;
                        i12 = i13;
                    } else {
                        j9 = 4294967295L;
                        i12 = i13;
                    }
                    return z9 ? new C0199J(true, true) : new C0199J(true, m495b(z8, 0, C10828h.m17389a(C6446a.m11061h(j11), (((int) (j8 & j9)) - i16) - i11), new C10828h(C10828h.m17389a(((int) (j10 >> 32)) - i15, (int) (j10 & j9))), i9 + 1, i12, 0, true, false).f695b);
                }
                j9 = 4294967295L;
                int i17 = (int) (j10 & j9);
                int max = Math.max(i11, i17) + i10;
                C10828h m532a = z10 ? null : c0211t.m532a(i9, max, z8);
                if (m532a == null || (i8 + 1 < Integer.MAX_VALUE && ((((int) (j8 >> 32)) - ((int) (j10 >> 32))) - i15) - ((int) (m532a.f46051a >> 32)) >= 0)) {
                    return new C0199J(false, false);
                }
                if (z10) {
                    return new C0199J(true, true);
                }
                boolean z11 = m495b(false, 0, C10828h.m17389a(C6446a.m11061h(j11), (((int) (j8 & j9)) - i16) - Math.max(i11, i17)), m532a, i9 + 1, max, 0, true, true).f695b;
                return new C0199J(z11, z11);
            }
        }
        return new C0199J(true, true);
    }
}
