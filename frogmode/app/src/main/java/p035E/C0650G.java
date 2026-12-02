package p035E;

import androidx.compose.foundation.lazy.layout.C6080a;
import java.util.Arrays;
import p017C.C0399L;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p340m7.C10207e;
import p359p0.InterfaceC10501I;

/* renamed from: E.G */
/* loaded from: classes.dex */
public final class C0650G {

    /* renamed from: b */
    public C6446a f2311b;

    /* renamed from: c */
    public int f2312c;

    /* renamed from: d */
    public int f2313d;

    /* renamed from: f */
    public int f2315f;

    /* renamed from: g */
    public int f2316g;

    /* renamed from: h */
    public final /* synthetic */ C6080a f2317h;

    /* renamed from: a */
    public C0647D[] f2310a = AbstractC0653J.f2322a;

    /* renamed from: e */
    public int f2314e = 1;

    public C0650G(C6080a c6080a) {
        this.f2317h = c6080a;
    }

    /* renamed from: b */
    public static void m1515b(C0650G c0650g, InterfaceC0664V interfaceC0664V, C10207e c10207e, InterfaceC10501I interfaceC10501I, int i8, int i9) {
        c0650g.f2317h.getClass();
        long mo1003f = interfaceC0664V.mo1003f(0);
        c0650g.m1516a(interfaceC0664V, c10207e, interfaceC10501I, i8, i9, (int) (!interfaceC0664V.mo1000c() ? mo1003f & 4294967295L : mo1003f >> 32));
    }

    /* renamed from: a */
    public final void m1516a(InterfaceC0664V interfaceC0664V, C10207e c10207e, InterfaceC10501I interfaceC10501I, int i8, int i9, int i10) {
        C0647D[] c0647dArr = this.f2310a;
        int length = c0647dArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                this.f2315f = i8;
                this.f2316g = i9;
                break;
            } else {
                C0647D c0647d = c0647dArr[i11];
                if (c0647d != null && c0647d.f2296e) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        int length2 = this.f2310a.length;
        for (int mo999b = interfaceC0664V.mo999b(); mo999b < length2; mo999b++) {
            C0647D c0647d2 = this.f2310a[mo999b];
            if (c0647d2 != null) {
                c0647d2.m1512c();
            }
        }
        if (this.f2310a.length != interfaceC0664V.mo999b()) {
            Object[] copyOf = Arrays.copyOf(this.f2310a, interfaceC0664V.mo999b());
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f2310a = (C0647D[]) copyOf;
        }
        this.f2311b = new C6446a(interfaceC0664V.mo1007j());
        this.f2312c = i10;
        this.f2313d = interfaceC0664V.mo1006i();
        this.f2314e = interfaceC0664V.mo1004g();
        int mo999b2 = interfaceC0664V.mo999b();
        for (int i12 = 0; i12 < mo999b2; i12++) {
            Object mo1005h = interfaceC0664V.mo1005h(i12);
            C0697o c0697o = mo1005h instanceof C0697o ? (C0697o) mo1005h : null;
            if (c0697o == null) {
                C0647D c0647d3 = this.f2310a[i12];
                if (c0647d3 != null) {
                    c0647d3.m1512c();
                }
                this.f2310a[i12] = null;
            } else {
                C0647D c0647d4 = this.f2310a[i12];
                if (c0647d4 == null) {
                    c0647d4 = new C0647D(c10207e, interfaceC10501I, new C0399L(1, this.f2317h));
                    this.f2310a[i12] = c0647d4;
                }
                c0647d4.f2295d = c0697o.f2455z;
            }
        }
    }
}
