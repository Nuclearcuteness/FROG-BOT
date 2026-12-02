package p407v;

import p271f3.AbstractC7166j;

/* renamed from: v.F */
/* loaded from: classes.dex */
public final class C11333F implements InterfaceC11381l {

    /* renamed from: a */
    public final InterfaceC11407y f48084a;

    /* renamed from: b */
    public final int f48085b;

    /* renamed from: c */
    public final long f48086c;

    public C11333F(InterfaceC11407y interfaceC11407y, int i8, long j8) {
        this.f48084a = interfaceC11407y;
        this.f48085b = i8;
        this.f48086c = j8;
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        return new C11338H0(this.f48084a.mo18541a(c11328c0), this.f48085b, this.f48086c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11333F)) {
            return false;
        }
        C11333F c11333f = (C11333F) obj;
        if (c11333f.f48084a.equals(this.f48084a) && c11333f.f48085b == this.f48085b) {
            return c11333f.f48086c == this.f48086c;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f48086c) + ((AbstractC11375i.m18602c(this.f48085b) + (this.f48084a.hashCode() * 31)) * 31);
    }
}
