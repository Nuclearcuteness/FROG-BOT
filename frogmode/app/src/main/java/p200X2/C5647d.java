package p200X2;

import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;

/* renamed from: X2.d */
/* loaded from: classes3.dex */
public final class C5647d implements InterfaceC4666Q {

    /* renamed from: a */
    public final float f22554a;

    /* renamed from: b */
    public final int f22555b;

    public C5647d(int i8, float f8) {
        this.f22554a = f8;
        this.f22555b = i8;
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
        if (obj != null && C5647d.class == obj.getClass()) {
            C5647d c5647d = (C5647d) obj;
            if (this.f22554a == c5647d.f22554a && this.f22555b == c5647d.f22555b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f22554a).hashCode() + 527) * 31) + this.f22555b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f22554a + ", svcTemporalLayerCount=" + this.f22555b;
    }
}
