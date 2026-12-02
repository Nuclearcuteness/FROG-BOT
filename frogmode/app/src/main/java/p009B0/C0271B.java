package p009B0;

import java.util.concurrent.CancellationException;

/* renamed from: B0.B */
/* loaded from: classes3.dex */
public final class C0271B extends CancellationException {

    /* renamed from: m */
    public final /* synthetic */ int f890m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0271B(int i8) {
        super("Pointer input was reset");
        this.f890m = i8;
        switch (i8) {
            case 1:
                super("Mutation interrupted");
                break;
            default:
                break;
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f890m) {
            case 0:
                setStackTrace(AbstractC0277H.f901a);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }
}
