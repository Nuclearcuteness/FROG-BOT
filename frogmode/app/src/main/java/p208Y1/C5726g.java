package p208Y1;

import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p244c1.AbstractC6453h;

/* renamed from: Y1.g */
/* loaded from: classes3.dex */
public final class C5726g implements InterfaceC4666Q {

    /* renamed from: a */
    public final long f22685a;

    /* renamed from: b */
    public final long f22686b;

    /* renamed from: c */
    public final long f22687c;

    public C5726g(long j8, long j9, long j10) {
        this.f22685a = j8;
        this.f22686b = j9;
        this.f22687c = j10;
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
        if (!(obj instanceof C5726g)) {
            return false;
        }
        C5726g c5726g = (C5726g) obj;
        return this.f22685a == c5726g.f22685a && this.f22686b == c5726g.f22686b && this.f22687c == c5726g.f22687c;
    }

    public final int hashCode() {
        return AbstractC6453h.m11103w(this.f22687c) + ((AbstractC6453h.m11103w(this.f22686b) + ((AbstractC6453h.m11103w(this.f22685a) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f22685a + ", modification time=" + this.f22686b + ", timescale=" + this.f22687c;
    }
}
