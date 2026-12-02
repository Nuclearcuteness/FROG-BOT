package p415w;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import p009B0.C0271B;
import p375q7.C10725c;

/* renamed from: w.o0 */
/* loaded from: classes.dex */
public final class C11685o0 {

    /* renamed from: a */
    public final AtomicReference f49486a = new AtomicReference(null);

    /* renamed from: b */
    public final C10725c f49487b = new C10725c();

    /* renamed from: a */
    public static final void m18909a(C11685o0 c11685o0, C11679l0 c11679l0) {
        while (true) {
            AtomicReference atomicReference = c11685o0.f49486a;
            C11679l0 c11679l02 = (C11679l0) atomicReference.get();
            if (c11679l02 != null && c11679l0.f49452a.compareTo(c11679l02.f49452a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(c11679l02, c11679l0)) {
                if (atomicReference.get() != c11679l02) {
                    break;
                }
            }
            if (c11679l02 != null) {
                c11679l02.f49453b.mo13203c(new C0271B(1));
                return;
            }
            return;
        }
    }
}
