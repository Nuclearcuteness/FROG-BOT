package p113N0;

import p044F0.InterfaceC1041r;
import p062H0.AbstractC1383g0;
import p121O0.C3228p;
import p244c1.C6455j;

/* renamed from: N0.l */
/* loaded from: classes3.dex */
public final class C3164l {

    /* renamed from: a */
    public final C3228p f11334a;

    /* renamed from: b */
    public final int f11335b;

    /* renamed from: c */
    public final C6455j f11336c;

    /* renamed from: d */
    public final AbstractC1383g0 f11337d;

    public C3164l(C3228p c3228p, int i8, C6455j c6455j, AbstractC1383g0 abstractC1383g0) {
        this.f11334a = c3228p;
        this.f11335b = i8;
        this.f11336c = c6455j;
        this.f11337d = abstractC1383g0;
    }

    /* renamed from: a */
    public final InterfaceC1041r m5539a() {
        return this.f11337d;
    }

    /* renamed from: b */
    public final C3228p m5540b() {
        return this.f11334a;
    }

    /* renamed from: c */
    public final C6455j m5541c() {
        return this.f11336c;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.f11334a + ", depth=" + this.f11335b + ", viewportBoundsInWindow=" + this.f11336c + ", coordinates=" + this.f11337d + ')';
    }
}
