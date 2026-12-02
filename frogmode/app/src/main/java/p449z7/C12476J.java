package p449z7;

import java.io.Closeable;
import java.io.EOFException;
import p042E7.C0932e;
import p051F7.C1165h;
import p068H7.C1497g;
import p136P7.C3569E;
import p136P7.C3588j;
import p195W6.AbstractC5444k;

/* renamed from: z7.J */
/* loaded from: classes.dex */
public final class C12476J implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final C1497g f52600m;

    /* renamed from: n */
    public final EnumC12471E f52601n;

    /* renamed from: o */
    public final String f52602o;

    /* renamed from: p */
    public final int f52603p;

    /* renamed from: q */
    public final C12502w f52604q;

    /* renamed from: r */
    public final C12503x f52605r;

    /* renamed from: s */
    public final AbstractC12477K f52606s;

    /* renamed from: t */
    public final C12476J f52607t;

    /* renamed from: u */
    public final C12476J f52608u;

    /* renamed from: v */
    public final C12476J f52609v;

    /* renamed from: w */
    public final long f52610w;

    /* renamed from: x */
    public final long f52611x;

    /* renamed from: y */
    public final C0932e f52612y;

    /* renamed from: z */
    public C12487h f52613z;

    public C12476J(C1497g c1497g, EnumC12471E enumC12471E, String str, int i8, C12502w c12502w, C12503x c12503x, AbstractC12477K abstractC12477K, C12476J c12476j, C12476J c12476j2, C12476J c12476j3, long j8, long j9, C0932e c0932e) {
        AbstractC5444k.m9028h(c1497g, "request");
        AbstractC5444k.m9028h(enumC12471E, "protocol");
        AbstractC5444k.m9028h(str, "message");
        this.f52600m = c1497g;
        this.f52601n = enumC12471E;
        this.f52602o = str;
        this.f52603p = i8;
        this.f52604q = c12502w;
        this.f52605r = c12503x;
        this.f52606s = abstractC12477K;
        this.f52607t = c12476j;
        this.f52608u = c12476j2;
        this.f52609v = c12476j3;
        this.f52610w = j8;
        this.f52611x = j9;
        this.f52612y = c0932e;
    }

    /* renamed from: c */
    public static String m19737c(String str, C12476J c12476j) {
        c12476j.getClass();
        String m19768a = c12476j.f52605r.m19768a(str);
        if (m19768a == null) {
            return null;
        }
        return m19768a;
    }

    /* renamed from: b */
    public final C12487h m19738b() {
        C12487h c12487h = this.f52613z;
        if (c12487h != null) {
            return c12487h;
        }
        C12487h c12487h2 = C12487h.f52655n;
        C12487h m19731k = AbstractC12474H.m19731k(this.f52605r);
        this.f52613z = m19731k;
        return m19731k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC12477K abstractC12477K = this.f52606s;
        if (abstractC12477K == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC12477K.close();
    }

    /* renamed from: e */
    public final boolean m19739e() {
        int i8 = this.f52603p;
        return 200 <= i8 && i8 < 300;
    }

    /* renamed from: i */
    public final C12475I m19740i() {
        C12475I c12475i = new C12475I();
        c12475i.f52587a = this.f52600m;
        c12475i.f52588b = this.f52601n;
        c12475i.f52589c = this.f52603p;
        c12475i.f52590d = this.f52602o;
        c12475i.f52591e = this.f52604q;
        c12475i.f52592f = this.f52605r.m19770j();
        c12475i.f52593g = this.f52606s;
        c12475i.f52594h = this.f52607t;
        c12475i.f52595i = this.f52608u;
        c12475i.f52596j = this.f52609v;
        c12475i.f52597k = this.f52610w;
        c12475i.f52598l = this.f52611x;
        c12475i.f52599m = this.f52612y;
        return c12475i;
    }

    /* renamed from: l */
    public final C1165h m19741l(long j8) {
        AbstractC12477K abstractC12477K = this.f52606s;
        AbstractC5444k.m9025e(abstractC12477K);
        C3569E mo6566G = abstractC12477K.mo2384l().mo6566G();
        C3588j c3588j = new C3588j();
        mo6566G.mo6574j(j8);
        long min = Math.min(j8, mo6566G.f12942n.f12991n);
        while (min > 0) {
            long mo1177d = mo6566G.mo1177d(c3588j, min);
            if (mo1177d == -1) {
                throw new EOFException();
            }
            min -= mo1177d;
        }
        return new C1165h(abstractC12477K.mo2383i(), c3588j.f12991n, c3588j, 1);
    }

    public final String toString() {
        return "Response{protocol=" + this.f52601n + ", code=" + this.f52603p + ", message=" + this.f52602o + ", url=" + ((C12505z) this.f52600m.f5254b) + '}';
    }
}
