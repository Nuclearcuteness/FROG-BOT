package p044F0;

import java.util.Map;
import p186V6.InterfaceC5042c;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;

/* renamed from: F0.q */
/* loaded from: classes3.dex */
public final class C1040q implements InterfaceC0999L, InterfaceC1038o {

    /* renamed from: m */
    public final EnumC6458m f3695m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC1038o f3696n;

    public C1040q(InterfaceC1038o interfaceC1038o, EnumC6458m enumC6458m) {
        this.f3695m = enumC6458m;
        this.f3696n = interfaceC1038o;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return this.f3696n.mo609F(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        return this.f3696n.mo610H(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final int mo611N(float f8) {
        return this.f3696n.mo611N(f8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final long mo612T(long j8) {
        return this.f3696n.mo612T(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final float mo613V(long j8) {
        return this.f3696n.mo613V(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f3696n.mo615b();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return this.f3696n.mo616c0(f8);
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f3695m;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return this.f3696n.mo622i0(i8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return this.f3696n.mo624k0(f8);
    }

    @Override // p044F0.InterfaceC0999L
    /* renamed from: l0 */
    public final InterfaceC0998K mo1534l0(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        if (i8 < 0) {
            i8 = 0;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        if ((i8 & (-16777216)) == 0 && ((-16777216) & i9) == 0) {
            return new C1039p(i8, i9, map);
        }
        AbstractC5779a.m9577U("Size(" + i8 + " x " + i9 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f3696n.mo625p();
    }

    @Override // p044F0.InterfaceC1038o
    /* renamed from: t */
    public final boolean mo1535t() {
        return this.f3696n.mo1535t();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final long mo626v(long j8) {
        return this.f3696n.mo626v(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return this.f3696n.mo627y(f8);
    }
}
