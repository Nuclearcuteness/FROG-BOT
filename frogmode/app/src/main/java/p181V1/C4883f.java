package p181V1;

import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: V1.f */
/* loaded from: classes3.dex */
public final class C4883f {

    /* renamed from: e */
    public static final C4883f f19510e = new C4883f(-1, -1, -1);

    /* renamed from: a */
    public final int f19511a;

    /* renamed from: b */
    public final int f19512b;

    /* renamed from: c */
    public final int f19513c;

    /* renamed from: d */
    public final int f19514d;

    public C4883f(C4711s c4711s) {
        this(c4711s.f18541G, c4711s.f18540F, c4711s.f18542H);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4883f)) {
            return false;
        }
        C4883f c4883f = (C4883f) obj;
        return this.f19511a == c4883f.f19511a && this.f19512b == c4883f.f19512b && this.f19513c == c4883f.f19513c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f19511a), Integer.valueOf(this.f19512b), Integer.valueOf(this.f19513c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.f19511a);
        sb.append(", channelCount=");
        sb.append(this.f19512b);
        sb.append(", encoding=");
        return AbstractC5147m.m8446q(sb, this.f19513c, ']');
    }

    public C4883f(int i8, int i9, int i10) {
        this.f19511a = i8;
        this.f19512b = i9;
        this.f19513c = i10;
        this.f19514d = AbstractC5617G.m9270O(i10) ? AbstractC5617G.m9316v(i10) * i9 : -1;
    }
}
