package p009B0;

import java.util.concurrent.CancellationException;

/* renamed from: B0.b */
/* loaded from: classes3.dex */
public final class C0285b extends CancellationException {

    /* renamed from: m */
    public static final C0285b f930m = new C0285b();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC0277H.f901a);
        return this;
    }
}
