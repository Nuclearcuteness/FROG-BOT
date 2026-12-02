package p200X2;

import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p244c1.AbstractC6453h;

/* renamed from: X2.a */
/* loaded from: classes3.dex */
public final class C5644a implements InterfaceC4666Q {

    /* renamed from: a */
    public final long f22545a;

    /* renamed from: b */
    public final long f22546b;

    /* renamed from: c */
    public final long f22547c;

    /* renamed from: d */
    public final long f22548d;

    /* renamed from: e */
    public final long f22549e;

    public C5644a(long j8, long j9, long j10, long j11, long j12) {
        this.f22545a = j8;
        this.f22546b = j9;
        this.f22547c = j10;
        this.f22548d = j11;
        this.f22549e = j12;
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
        if (obj != null && C5644a.class == obj.getClass()) {
            C5644a c5644a = (C5644a) obj;
            if (this.f22545a == c5644a.f22545a && this.f22546b == c5644a.f22546b && this.f22547c == c5644a.f22547c && this.f22548d == c5644a.f22548d && this.f22549e == c5644a.f22549e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC6453h.m11103w(this.f22549e) + ((AbstractC6453h.m11103w(this.f22548d) + ((AbstractC6453h.m11103w(this.f22547c) + ((AbstractC6453h.m11103w(this.f22546b) + ((AbstractC6453h.m11103w(this.f22545a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f22545a + ", photoSize=" + this.f22546b + ", photoPresentationTimestampUs=" + this.f22547c + ", videoStartPosition=" + this.f22548d + ", videoSize=" + this.f22549e;
    }
}
