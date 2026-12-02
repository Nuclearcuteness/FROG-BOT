package p208Y1;

import p129P.AbstractC3489c;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;

/* renamed from: Y1.f */
/* loaded from: classes3.dex */
public final class C5725f implements InterfaceC4666Q {

    /* renamed from: a */
    public final float f22683a;

    /* renamed from: b */
    public final float f22684b;

    public C5725f(float f8, float f9) {
        AbstractC3489c.m6488y("Invalid latitude or longitude", f8 >= -90.0f && f8 <= 90.0f && f9 >= -180.0f && f9 <= 180.0f);
        this.f22683a = f8;
        this.f22684b = f9;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final /* synthetic */ void mo7207a(C4664O c4664o) {
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5725f.class == obj.getClass()) {
            C5725f c5725f = (C5725f) obj;
            if (this.f22683a == c5725f.f22683a && this.f22684b == c5725f.f22684b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f22684b).hashCode() + ((Float.valueOf(this.f22683a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f22683a + ", longitude=" + this.f22684b;
    }
}
