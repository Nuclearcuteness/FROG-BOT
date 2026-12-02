package p118N5;

import java.util.Arrays;
import p110M5.InterfaceC3083b;
import p134P5.AbstractC3556s;
import p403u3.C11272S;

/* renamed from: N5.b */
/* loaded from: classes3.dex */
public final class C3182b {

    /* renamed from: a */
    public final int f11499a;

    /* renamed from: b */
    public final C11272S f11500b;

    /* renamed from: c */
    public final InterfaceC3083b f11501c;

    /* renamed from: d */
    public final String f11502d;

    public C3182b(C11272S c11272s, InterfaceC3083b interfaceC3083b, String str) {
        this.f11500b = c11272s;
        this.f11501c = interfaceC3083b;
        this.f11502d = str;
        this.f11499a = Arrays.hashCode(new Object[]{c11272s, interfaceC3083b, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3182b)) {
            return false;
        }
        C3182b c3182b = (C3182b) obj;
        return AbstractC3556s.m6547h(this.f11500b, c3182b.f11500b) && AbstractC3556s.m6547h(this.f11501c, c3182b.f11501c) && AbstractC3556s.m6547h(this.f11502d, c3182b.f11502d);
    }

    public final int hashCode() {
        return this.f11499a;
    }
}
