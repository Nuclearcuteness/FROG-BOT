package p308j2;

import p003A2.C0059b;
import p011B2.C0321e;
import p129P.AbstractC3489c;
import p317k2.AbstractC8984m;
import p317k2.C8973b;

/* renamed from: j2.i */
/* loaded from: classes3.dex */
public final class C8920i {

    /* renamed from: a */
    public final C0321e f37345a;

    /* renamed from: b */
    public final AbstractC8984m f37346b;

    /* renamed from: c */
    public final C8973b f37347c;

    /* renamed from: d */
    public final InterfaceC8919h f37348d;

    /* renamed from: e */
    public final long f37349e;

    /* renamed from: f */
    public final long f37350f;

    public C8920i(long j8, AbstractC8984m abstractC8984m, C8973b c8973b, C0321e c0321e, long j9, InterfaceC8919h interfaceC8919h) {
        this.f37349e = j8;
        this.f37346b = abstractC8984m;
        this.f37347c = c8973b;
        this.f37350f = j9;
        this.f37345a = c0321e;
        this.f37348d = interfaceC8919h;
    }

    /* renamed from: a */
    public final C8920i m14873a(long j8, AbstractC8984m abstractC8984m) {
        long mo1755e;
        long mo1755e2;
        InterfaceC8919h mo15075b = this.f37346b.mo15075b();
        InterfaceC8919h mo15075b2 = abstractC8984m.mo15075b();
        if (mo15075b == null) {
            return new C8920i(j8, abstractC8984m, this.f37347c, this.f37345a, this.f37350f, mo15075b);
        }
        if (!mo15075b.mo1767z()) {
            return new C8920i(j8, abstractC8984m, this.f37347c, this.f37345a, this.f37350f, mo15075b2);
        }
        long mo1734E = mo15075b.mo1734E(j8);
        if (mo1734E == 0) {
            return new C8920i(j8, abstractC8984m, this.f37347c, this.f37345a, this.f37350f, mo15075b2);
        }
        AbstractC3489c.m6427G(mo15075b2);
        long mo1733C = mo15075b.mo1733C();
        long mo1754c = mo15075b.mo1754c(mo1733C);
        long j9 = mo1734E + mo1733C;
        long j10 = j9 - 1;
        long mo1757j = mo15075b.mo1757j(j10, j8) + mo15075b.mo1754c(j10);
        long mo1733C2 = mo15075b2.mo1733C();
        long mo1754c2 = mo15075b2.mo1754c(mo1733C2);
        long j11 = this.f37350f;
        if (mo1757j == mo1754c2) {
            mo1755e = j9 - mo1733C2;
        } else {
            if (mo1757j < mo1754c2) {
                throw new C0059b();
            }
            if (mo1754c2 < mo1754c) {
                mo1755e2 = j11 - (mo15075b2.mo1755e(mo1754c, j8) - mo1733C);
                return new C8920i(j8, abstractC8984m, this.f37347c, this.f37345a, mo1755e2, mo15075b2);
            }
            mo1755e = mo15075b.mo1755e(mo1754c2, j8) - mo1733C2;
        }
        mo1755e2 = mo1755e + j11;
        return new C8920i(j8, abstractC8984m, this.f37347c, this.f37345a, mo1755e2, mo15075b2);
    }

    /* renamed from: b */
    public final long m14874b(long j8) {
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return interfaceC8919h.mo1762q(this.f37349e, j8) + this.f37350f;
    }

    /* renamed from: c */
    public final long m14875c(long j8) {
        long m14874b = m14874b(j8);
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return (interfaceC8919h.mo1736G(this.f37349e, j8) + m14874b) - 1;
    }

    /* renamed from: d */
    public final long m14876d() {
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return interfaceC8919h.mo1734E(this.f37349e);
    }

    /* renamed from: e */
    public final long m14877e(long j8) {
        long m14878f = m14878f(j8);
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return interfaceC8919h.mo1757j(j8 - this.f37350f, this.f37349e) + m14878f;
    }

    /* renamed from: f */
    public final long m14878f(long j8) {
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return interfaceC8919h.mo1754c(j8 - this.f37350f);
    }

    /* renamed from: g */
    public final boolean m14879g(long j8, long j9) {
        InterfaceC8919h interfaceC8919h = this.f37348d;
        AbstractC3489c.m6427G(interfaceC8919h);
        return interfaceC8919h.mo1767z() || j9 == -9223372036854775807L || m14877e(j8) <= j9;
    }
}
