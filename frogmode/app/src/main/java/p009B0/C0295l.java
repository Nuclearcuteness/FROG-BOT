package p009B0;

import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;

/* renamed from: B0.l */
/* loaded from: classes.dex */
public final class C0295l extends CancellationException {
    public C0295l(long j8) {
        super(AbstractC0203L.m512m(j8, "Timed out waiting for ", " ms"));
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(AbstractC0277H.f901a);
        return this;
    }
}
