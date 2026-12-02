package p246c3;

import p297i2.C7755e;

/* renamed from: c3.c */
/* loaded from: classes3.dex */
public final class C6473c {

    /* renamed from: a */
    public boolean f26050a;

    /* renamed from: b */
    public boolean f26051b;

    /* renamed from: c */
    public boolean f26052c;

    /* renamed from: a */
    public C7755e m11214a() {
        if (this.f26050a || !(this.f26051b || this.f26052c)) {
            return new C7755e(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }
}
