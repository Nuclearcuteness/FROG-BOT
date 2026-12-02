package p293h7;

import java.util.concurrent.CancellationException;
import p195W6.AbstractC5444k;

/* renamed from: h7.m0 */
/* loaded from: classes.dex */
public final class C7694m0 extends CancellationException {

    /* renamed from: m */
    public final transient C7716x0 f31527m;

    public C7694m0(String str, Throwable th, C7716x0 c7716x0) {
        super(str);
        this.f31527m = c7716x0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7694m0)) {
            return false;
        }
        C7694m0 c7694m0 = (C7694m0) obj;
        return AbstractC5444k.m9023c(c7694m0.getMessage(), getMessage()) && AbstractC5444k.m9023c(c7694m0.f31527m, this.f31527m) && AbstractC5444k.m9023c(c7694m0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC5444k.m9025e(message);
        int hashCode = (this.f31527m.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f31527m;
    }
}
