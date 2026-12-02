package p331l7;

import java.util.concurrent.CancellationException;

/* renamed from: l7.p */
/* loaded from: classes.dex */
public final class C10084p extends CancellationException {
    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
