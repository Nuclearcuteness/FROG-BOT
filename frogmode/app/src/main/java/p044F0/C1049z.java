package p044F0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p206Y.C5704a;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;

/* renamed from: F0.z */
/* loaded from: classes.dex */
public final class C1049z implements InterfaceC1030i0 {

    /* renamed from: m */
    public EnumC6458m f3715m = EnumC6458m.f26000n;

    /* renamed from: n */
    public float f3716n;

    /* renamed from: o */
    public float f3717o;

    /* renamed from: p */
    public final /* synthetic */ C0993F f3718p;

    public C1049z(C0993F c0993f) {
        this.f3718p = c0993f;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: F */
    public final int mo609F(long j8) {
        return Math.round(mo613V(j8));
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: H */
    public final /* synthetic */ float mo610H(long j8) {
        return AbstractC5147m.m8435f(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: N */
    public final /* synthetic */ int mo611N(float f8) {
        return AbstractC5147m.m8433d(f8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: T */
    public final /* synthetic */ long mo612T(long j8) {
        return AbstractC5147m.m8438i(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: V */
    public final /* synthetic */ float mo613V(long j8) {
        return AbstractC5147m.m8437h(j8, this);
    }

    /* renamed from: a */
    public final InterfaceC0998K m2135a(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        if ((i8 & (-16777216)) == 0 && ((-16777216) & i9) == 0) {
            return new C1048y(i8, i9, map, this, this.f3718p, interfaceC5042c);
        }
        AbstractC5779a.m9577U("Size(" + i8 + " x " + i9 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: b */
    public final float mo615b() {
        return this.f3716n;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: c0 */
    public final long mo616c0(float f8) {
        return AbstractC5147m.m8439j(mo624k0(f8), this);
    }

    @Override // p044F0.InterfaceC1038o
    public final EnumC6458m getLayoutDirection() {
        return this.f3715m;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: i0 */
    public final float mo622i0(int i8) {
        return i8 / mo615b();
    }

    @Override // p044F0.InterfaceC1030i0
    /* renamed from: j0 */
    public final List mo2131j0(Object obj, InterfaceC5044e interfaceC5044e) {
        C1351G c1351g;
        C0993F c0993f = this.f3718p;
        c0993f.m2072b();
        C1351G c1351g2 = c0993f.f3613m;
        int i8 = c1351g2.f4652K.f4742c;
        if (!(i8 == 1 || i8 == 3 || i8 == 2 || i8 == 4)) {
            AbstractC5779a.m9577U("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap hashMap = c0993f.f3619s;
        Object obj2 = hashMap.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            C1351G c1351g3 = (C1351G) c0993f.f3622v.remove(obj);
            if (c1351g3 != null) {
                int i9 = c0993f.f3611A;
                if (i9 <= 0) {
                    AbstractC5779a.m9577U("Check failed.");
                    throw null;
                }
                c0993f.f3611A = i9 - 1;
                c1351g = c1351g3;
            } else {
                C1351G m2079j = c0993f.m2079j(obj);
                if (m2079j == null) {
                    int i10 = c0993f.f3616p;
                    C1351G c1351g4 = new C1351G(2);
                    c1351g2.f4676y = true;
                    c1351g2.m2884x(i10, c1351g4);
                    c1351g2.f4676y = false;
                    c1351g = c1351g4;
                } else {
                    c1351g = m2079j;
                }
            }
            hashMap.put(obj, c1351g);
            obj3 = c1351g;
        }
        C1351G c1351g5 = (C1351G) obj3;
        if (AbstractC1147p.m2302N0(c0993f.f3616p, c1351g2.m2876p()) != c1351g5) {
            int m9510j = ((C5704a) c1351g2.m2876p()).f22624m.m9510j(c1351g5);
            int i11 = c0993f.f3616p;
            if (m9510j < i11) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i11 != m9510j) {
                c1351g2.f4676y = true;
                c1351g2.m2849I(m9510j, i11, 1);
                c1351g2.f4676y = false;
            }
        }
        c0993f.f3616p++;
        c0993f.m2078h(c1351g5, obj, interfaceC5044e);
        return (i8 == 1 || i8 == 3) ? c1351g5.m2873m() : c1351g5.m2872l();
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: k0 */
    public final float mo624k0(float f8) {
        return f8 / mo615b();
    }

    @Override // p044F0.InterfaceC0999L
    /* renamed from: l0 */
    public final InterfaceC0998K mo1534l0(int i8, int i9, Map map, InterfaceC5042c interfaceC5042c) {
        return m2135a(i8, i9, map, interfaceC5042c);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: p */
    public final float mo625p() {
        return this.f3717o;
    }

    @Override // p044F0.InterfaceC1038o
    /* renamed from: t */
    public final boolean mo1535t() {
        int i8 = this.f3718p.f3613m.f4652K.f4742c;
        return i8 == 4 || i8 == 2;
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: v */
    public final /* synthetic */ long mo626v(long j8) {
        return AbstractC5147m.m8436g(j8, this);
    }

    @Override // p244c1.InterfaceC6447b
    /* renamed from: y */
    public final float mo627y(float f8) {
        return mo615b() * f8;
    }
}
