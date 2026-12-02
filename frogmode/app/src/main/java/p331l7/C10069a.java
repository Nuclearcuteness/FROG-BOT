package p331l7;

import java.util.concurrent.CancellationException;
import p322k7.InterfaceC9519i;

/* renamed from: l7.a */
/* loaded from: classes.dex */
public final class C10069a extends CancellationException {

    /* renamed from: m */
    public final transient InterfaceC9519i f43190m;

    public C10069a(InterfaceC9519i interfaceC9519i) {
        super("Flow was aborted, no more elements needed");
        this.f43190m = interfaceC9519i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
