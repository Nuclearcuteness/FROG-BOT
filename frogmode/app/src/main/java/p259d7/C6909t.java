package p259d7;

import java.util.Iterator;
import p008B.AbstractC0203L;
import p243c0.C6445c;
import p349o.AbstractC10303E;

/* renamed from: d7.t */
/* loaded from: classes3.dex */
public final class C6909t implements InterfaceC6902m, InterfaceC6895f {

    /* renamed from: a */
    public final InterfaceC6902m f27716a;

    /* renamed from: b */
    public final int f27717b;

    /* renamed from: c */
    public final int f27718c;

    public C6909t(InterfaceC6902m interfaceC6902m, int i8, int i9) {
        this.f27716a = interfaceC6902m;
        this.f27717b = i8;
        this.f27718c = i9;
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "startIndex should be non-negative, but is ").toString());
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "endIndex should be non-negative, but is ").toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(AbstractC0203L.m509j(i9, i8, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // p259d7.InterfaceC6895f
    /* renamed from: a */
    public final InterfaceC6902m mo12189a(int i8) {
        int i9 = this.f27718c;
        int i10 = this.f27717b;
        if (i8 >= i9 - i10) {
            return this;
        }
        return new C6909t(this.f27716a, i10, i8 + i10);
    }

    @Override // p259d7.InterfaceC6895f
    /* renamed from: b */
    public final InterfaceC6902m mo12190b(int i8) {
        int i9 = this.f27718c;
        int i10 = this.f27717b;
        if (i8 >= i9 - i10) {
            return C6896g.f27689a;
        }
        return new C6909t(this.f27716a, i10 + i8, i9);
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        return new C6445c(this);
    }
}
