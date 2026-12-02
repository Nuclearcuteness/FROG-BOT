package p035E;

import p349o.AbstractC10303E;

/* renamed from: E.h */
/* loaded from: classes.dex */
public final class C0683h {

    /* renamed from: a */
    public final int f2395a;

    /* renamed from: b */
    public final int f2396b;

    /* renamed from: c */
    public final InterfaceC0711v f2397c;

    public C0683h(int i8, int i9, InterfaceC0711v interfaceC0711v) {
        this.f2395a = i8;
        this.f2396b = i9;
        this.f2397c = interfaceC0711v;
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "startIndex should be >= 0, but was ").toString());
        }
        if (i9 <= 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "size should be >0, but was ").toString());
        }
    }
}
