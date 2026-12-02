package p297i2;

import p008B.AbstractC0203L;
import p172U1.C4711s;
import p188W.AbstractC5147m;

/* renamed from: i2.m */
/* loaded from: classes3.dex */
public final class C7763m extends Exception {

    /* renamed from: m */
    public final int f31733m;

    /* renamed from: n */
    public final boolean f31734n;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7763m(int i8, int i9, int i10, int i11, int i12, C4711s c4711s, boolean z8, RuntimeException runtimeException) {
        super(r5.toString(), runtimeException);
        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "AudioTrack init failed ", " Config(", ", ");
        AbstractC5147m.m8424C(m517r, i10, ", ", i11, ", ");
        m517r.append(i12);
        m517r.append(") ");
        m517r.append(c4711s);
        m517r.append(z8 ? " (recoverable)" : "");
        this.f31733m = i8;
        this.f31734n = z8;
    }
}
