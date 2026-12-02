package p304j$.util.stream;

import java.util.function.DoublePredicate;

/* renamed from: j$.util.stream.P3 */
/* loaded from: classes2.dex */
public final class C8665P3 extends AbstractC8718a2 implements InterfaceC8679S3 {

    /* renamed from: b */
    public final /* synthetic */ C8670Q3 f36702b;

    @Override // p304j$.util.stream.InterfaceC8679S3
    /* renamed from: g */
    public final long mo14495g() {
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8665P3(C8670Q3 c8670q3, InterfaceC8754h2 interfaceC8754h2, boolean z8) {
        super(interfaceC8754h2);
        this.f36702b = c8670q3;
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36702b.getClass();
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d8);
        throw null;
    }
}
