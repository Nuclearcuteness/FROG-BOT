package p340m7;

import p093K6.InterfaceC2723j;

/* renamed from: m7.g */
/* loaded from: classes3.dex */
public final class C10209g extends RuntimeException {

    /* renamed from: m */
    public final transient InterfaceC2723j f43582m;

    public C10209g(InterfaceC2723j interfaceC2723j) {
        this.f43582m = interfaceC2723j;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f43582m.toString();
    }
}
