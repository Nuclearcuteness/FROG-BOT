package p407v;

import p009B0.C0307x;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: v.e0 */
/* loaded from: classes.dex */
public final class C11368e0 implements InterfaceC11325B {

    /* renamed from: a */
    public final float f48249a;

    /* renamed from: b */
    public final float f48250b;

    /* renamed from: c */
    public final Object f48251c;

    public C11368e0(float f8, float f9, Object obj) {
        this.f48249a = f8;
        this.f48250b = f9;
        this.f48251c = obj;
    }

    @Override // p407v.InterfaceC11381l
    /* renamed from: a */
    public final InterfaceC11332E0 mo18541a(C11328C0 c11328c0) {
        Object obj = this.f48251c;
        return new C0307x(this.f48249a, this.f48250b, obj == null ? null : (AbstractC11393r) c11328c0.f48066a.mo350c(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11368e0) {
            C11368e0 c11368e0 = (C11368e0) obj;
            if (c11368e0.f48249a == this.f48249a && c11368e0.f48250b == this.f48250b && AbstractC5444k.m9023c(c11368e0.f48251c, this.f48251c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f48251c;
        return Float.floatToIntBits(this.f48250b) + AbstractC10980c.m17928j(this.f48249a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C11368e0(int i8, Object obj) {
        this(1.0f, 1500.0f, (i8 & 4) != 0 ? null : obj);
    }
}
