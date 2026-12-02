package p396t3;

import android.os.Bundle;
import p008B.AbstractC0203L;
import p304j$.util.Objects;
import p403u3.C11274U;

/* renamed from: t3.t0 */
/* loaded from: classes3.dex */
public final class C11114t0 {

    /* renamed from: a */
    public final C11274U f47308a;

    /* renamed from: b */
    public final int f47309b;

    /* renamed from: c */
    public final int f47310c;

    /* renamed from: d */
    public final boolean f47311d;

    /* renamed from: e */
    public final InterfaceC11111s0 f47312e;

    /* renamed from: f */
    public final Bundle f47313f;

    public C11114t0(C11274U c11274u, int i8, int i9, boolean z8, InterfaceC11111s0 interfaceC11111s0, Bundle bundle) {
        this.f47308a = c11274u;
        this.f47309b = i8;
        this.f47310c = i9;
        this.f47311d = z8;
        this.f47312e = interfaceC11111s0;
        this.f47313f = bundle;
    }

    /* renamed from: a */
    public static C11114t0 m18369a() {
        return new C11114t0(new C11274U(-1, -1, "android.media.session.MediaController"), 0, 0, false, null, Bundle.EMPTY);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11114t0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C11114t0 c11114t0 = (C11114t0) obj;
        InterfaceC11111s0 interfaceC11111s0 = this.f47312e;
        return (interfaceC11111s0 == null && c11114t0.f47312e == null) ? this.f47308a.equals(c11114t0.f47308a) : Objects.equals(interfaceC11111s0, c11114t0.f47312e);
    }

    public final int hashCode() {
        return Objects.hash(this.f47312e, this.f47308a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        C11274U c11274u = this.f47308a;
        sb.append(c11274u.f47931a.f47932a);
        sb.append(", uid=");
        return AbstractC0203L.m514o(sb, c11274u.f47931a.f47934c, "}");
    }
}
