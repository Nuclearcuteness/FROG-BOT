package p044F0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p050F6.C1157z;
import p062H0.C1351G;
import p062H0.C1358N;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p206Y.C5704a;
import p206Y.C5707d;
import p244c1.EnumC6458m;

/* renamed from: F0.x */
/* loaded from: classes.dex */
public final class C1047x implements InterfaceC1030i0, InterfaceC0999L {

    /* renamed from: m */
    public final /* synthetic */ C1049z f3707m;

    /* renamed from: n */
    public final /* synthetic */ C0993F f3708n;

    public C1047x(C0993F c0993f) {
        this.f3708n = c0993f;
        this.f3707m = c0993f.f3620t;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return this.f3707m.mo609F(j8);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final float mo610H(long j8) {
        C1049z c1049z = this.f3707m;
        c1049z.getClass();
        return AbstractC5147m.m8435f(j8, c1049z);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final int mo611N(float f8) {
        C1049z c1049z = this.f3707m;
        c1049z.getClass();
        return AbstractC5147m.m8433d(f8, c1049z);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final long mo612T(long j8) {
        C1049z c1049z = this.f3707m;
        c1049z.getClass();
        return AbstractC5147m.m8438i(j8, c1049z);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final float mo613V(long j8) {
        C1049z c1049z = this.f3707m;
        c1049z.getClass();
        return AbstractC5147m.m8437h(j8, c1049z);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f3707m.f3716n;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return this.f3707m.mo616c0(f8);
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f3707m.f3715m;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return this.f3707m.mo622i0(i8);
    }

    @Override // p044F0.InterfaceC1030i0
    /* renamed from: j0 */
    public final List mo2131j0(Object obj, InterfaceC5044e interfaceC5044e) {
        C0993F c0993f = this.f3708n;
        C1351G c1351g = (C1351G) c0993f.f3619s.get(obj);
        List m2873m = c1351g != null ? c1351g.m2873m() : null;
        if (m2873m != null) {
            return m2873m;
        }
        C5707d c5707d = c0993f.f3625y;
        int i8 = c5707d.f22632o;
        int i9 = c0993f.f3617q;
        if (i8 < i9) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if (i8 == i9) {
            c5707d.m9502b(obj);
        } else {
            Object[] objArr = c5707d.f22630m;
            Object obj2 = objArr[i9];
            objArr[i9] = obj;
        }
        c0993f.f3617q++;
        HashMap hashMap = c0993f.f3622v;
        if (!hashMap.containsKey(obj)) {
            c0993f.f3624x.put(obj, c0993f.m2076f(obj, interfaceC5044e));
            C1351G c1351g2 = c0993f.f3613m;
            if (c1351g2.f4652K.f4742c == 3) {
                c1351g2.m2856Q(true);
            } else {
                C1351G.m2838R(c1351g2, true, 6);
            }
        }
        C1351G c1351g3 = (C1351G) hashMap.get(obj);
        if (c1351g3 == null) {
            return C1157z.f3959m;
        }
        List m2924n0 = c1351g3.f4652K.f4757r.m2924n0();
        C5704a c5704a = (C5704a) m2924n0;
        int i10 = c5704a.f22624m.f22632o;
        for (int i11 = 0; i11 < i10; i11++) {
            ((C1358N) c5704a.get(i11)).f4727T.f4741b = true;
        }
        return m2924n0;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / this.f3707m.mo615b();
    }

    @Override // p044F0.InterfaceC0999L
    /* renamed from: l0 */
    public final InterfaceC0998K mo1534l0(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        return this.f3707m.m2135a(i8, i9, map, interfaceC5042c);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f3707m.f3717o;
    }

    @Override // p044F0.InterfaceC1038o
    /* renamed from: t */
    public final boolean mo1535t() {
        return this.f3707m.mo1535t();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final long mo626v(long j8) {
        C1049z c1049z = this.f3707m;
        c1049z.getClass();
        return AbstractC5147m.m8436g(j8, c1049z);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return this.f3707m.mo615b() * f8;
    }
}
