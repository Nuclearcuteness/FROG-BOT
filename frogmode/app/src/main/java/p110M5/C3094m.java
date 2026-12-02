package p110M5;

import p101L5.C2961c;

/* renamed from: M5.m */
/* loaded from: classes3.dex */
public final class C3094m extends UnsupportedOperationException {

    /* renamed from: m */
    public final C2961c f11109m;

    public C3094m(C2961c c2961c) {
        this.f11109m = c2961c;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f11109m));
    }
}
