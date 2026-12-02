package p259d7;

import java.util.Iterator;

/* renamed from: d7.e */
/* loaded from: classes3.dex */
public final class C6894e implements InterfaceC6902m, InterfaceC6895f {

    /* renamed from: a */
    public final /* synthetic */ int f27686a;

    /* renamed from: b */
    public final InterfaceC6902m f27687b;

    /* renamed from: c */
    public final int f27688c;

    public C6894e(InterfaceC6902m interfaceC6902m, int i8, int i9) {
        this.f27686a = i9;
        switch (i9) {
            case 1:
                this.f27687b = interfaceC6902m;
                this.f27688c = i8;
                if (i8 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i8 + '.').toString());
            default:
                this.f27687b = interfaceC6902m;
                this.f27688c = i8;
                if (i8 >= 0) {
                    return;
                }
                throw new IllegalArgumentException(("count must be non-negative, but was " + i8 + '.').toString());
        }
    }

    @Override // p259d7.InterfaceC6895f
    /* renamed from: a */
    public final InterfaceC6902m mo12189a(int i8) {
        switch (this.f27686a) {
            case 0:
                int i9 = this.f27688c;
                int i10 = i9 + i8;
                return i10 < 0 ? new C6894e(this, i8, 1) : new C6909t(this.f27687b, i9, i10);
            default:
                return i8 >= this.f27688c ? this : new C6894e(this.f27687b, i8, 1);
        }
    }

    @Override // p259d7.InterfaceC6895f
    /* renamed from: b */
    public final InterfaceC6902m mo12190b(int i8) {
        switch (this.f27686a) {
            case 0:
                int i9 = this.f27688c + i8;
                return i9 < 0 ? new C6894e(this, i8, 0) : new C6894e(this.f27687b, i9, 0);
            default:
                int i10 = this.f27688c;
                return i8 >= i10 ? C6896g.f27689a : new C6909t(this.f27687b, i8, i10);
        }
    }

    @Override // p259d7.InterfaceC6902m
    public final Iterator iterator() {
        switch (this.f27686a) {
            case 0:
                return new C6893d(this);
            default:
                return new C6893d(this, (byte) 0);
        }
    }
}
