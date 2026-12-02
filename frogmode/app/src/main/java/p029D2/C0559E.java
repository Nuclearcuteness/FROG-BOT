package p029D2;

import p129P.AbstractC3489c;
import p172U1.C4722x0;
import p279g2.C7469w0;
import p304j$.util.Objects;

/* renamed from: D2.E */
/* loaded from: classes3.dex */
public final class C0559E {

    /* renamed from: a */
    public final int f1945a;

    /* renamed from: b */
    public final C7469w0[] f1946b;

    /* renamed from: c */
    public final InterfaceC0583x[] f1947c;

    /* renamed from: d */
    public final C4722x0 f1948d;

    /* renamed from: e */
    public final C0585z f1949e;

    public C0559E(C7469w0[] c7469w0Arr, InterfaceC0583x[] interfaceC0583xArr, C4722x0 c4722x0, C0585z c0585z) {
        AbstractC3489c.m6489z(c7469w0Arr.length == interfaceC0583xArr.length);
        this.f1946b = c7469w0Arr;
        this.f1947c = (InterfaceC0583x[]) interfaceC0583xArr.clone();
        this.f1948d = c4722x0;
        this.f1949e = c0585z;
        this.f1945a = c7469w0Arr.length;
    }

    /* renamed from: a */
    public final boolean m1381a(C0559E c0559e, int i8) {
        return c0559e != null && Objects.equals(this.f1946b[i8], c0559e.f1946b[i8]) && Objects.equals(this.f1947c[i8], c0559e.f1947c[i8]);
    }

    /* renamed from: b */
    public final boolean m1382b(int i8) {
        return this.f1946b[i8] != null;
    }
}
