package p188W;

import java.util.concurrent.CancellationException;
import p295i0.AbstractC7739r;

/* renamed from: W.T */
/* loaded from: classes.dex */
public final class C5110T extends CancellationException {

    /* renamed from: m */
    public final /* synthetic */ int f20643m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5110T(String str, int i8) {
        super(str);
        this.f20643m = i8;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f20643m) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(AbstractC7739r.f31638a);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5110T() {
        super("The coroutine scope left the composition");
        this.f20643m = 0;
    }
}
