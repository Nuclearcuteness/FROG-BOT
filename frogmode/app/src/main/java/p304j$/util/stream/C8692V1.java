package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.util.C8580n;
import p304j$.util.C8584r;
import p304j$.util.C8848v;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Objects;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.V1 */
/* loaded from: classes2.dex */
public final class C8692V1 extends AbstractC8734d2 {

    /* renamed from: b */
    public final /* synthetic */ int f36734b = 1;

    /* renamed from: c */
    public boolean f36735c;

    /* renamed from: d */
    public final Object f36736d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC8715a f36737e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8692V1(C8685U c8685u, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36737e = c8685u;
        InterfaceC8754h2 interfaceC8754h22 = this.f36831a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36736d = new C8584r(interfaceC8754h22, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8692V1(C8801r c8801r, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36737e = c8801r;
        InterfaceC8754h2 interfaceC8754h22 = this.f36831a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36736d = new C8580n(interfaceC8754h22, 1);
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        switch (this.f36734b) {
            case 0:
                this.f36831a.mo14467m(-1L);
                break;
            case 1:
                this.f36831a.mo14467m(-1L);
                break;
            default:
                this.f36831a.mo14467m(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        switch (this.f36734b) {
            case 0:
                InterfaceC8762j0 interfaceC8762j0 = (InterfaceC8762j0) ((C8572h) ((C8732d0) this.f36737e).f36830n).apply((C8572h) obj);
                if (interfaceC8762j0 != null) {
                    try {
                        boolean z8 = this.f36735c;
                        C8848v c8848v = (C8848v) this.f36736d;
                        if (!z8) {
                            interfaceC8762j0.sequential().forEach(c8848v);
                        } else {
                            InterfaceC8515J spliterator = interfaceC8762j0.sequential().spliterator();
                            while (!this.f36831a.mo14468o() && spliterator.tryAdvance((LongConsumer) c8848v)) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            interfaceC8762j0.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (interfaceC8762j0 != null) {
                    interfaceC8762j0.close();
                    return;
                }
                return;
            case 1:
                IntStream intStream = (IntStream) ((C8572h) ((C8685U) this.f36737e).f36723n).apply((C8572h) obj);
                if (intStream != null) {
                    try {
                        boolean z9 = this.f36735c;
                        C8584r c8584r = (C8584r) this.f36736d;
                        if (!z9) {
                            intStream.sequential().forEach(c8584r);
                        } else {
                            InterfaceC8512G spliterator2 = intStream.sequential().spliterator();
                            while (!this.f36831a.mo14468o() && spliterator2.tryAdvance((IntConsumer) c8584r)) {
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            intStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (intStream != null) {
                    intStream.close();
                    return;
                }
                return;
            default:
                InterfaceC8591B interfaceC8591B = (InterfaceC8591B) ((C8572h) ((C8801r) this.f36737e).f36921n).apply((C8572h) obj);
                if (interfaceC8591B != null) {
                    try {
                        boolean z10 = this.f36735c;
                        C8580n c8580n = (C8580n) this.f36736d;
                        if (!z10) {
                            interfaceC8591B.sequential().forEach(c8580n);
                        } else {
                            InterfaceC8509D spliterator3 = interfaceC8591B.sequential().spliterator();
                            while (!this.f36831a.mo14468o() && spliterator3.tryAdvance((DoubleConsumer) c8580n)) {
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            interfaceC8591B.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                }
                if (interfaceC8591B != null) {
                    interfaceC8591B.close();
                    return;
                }
                return;
        }
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        switch (this.f36734b) {
            case 0:
                this.f36735c = true;
                break;
            case 1:
                this.f36735c = true;
                break;
            default:
                this.f36735c = true;
                break;
        }
        return this.f36831a.mo14468o();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8692V1(C8732d0 c8732d0, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36737e = c8732d0;
        InterfaceC8754h2 interfaceC8754h22 = this.f36831a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36736d = new C8848v(interfaceC8754h22, 1);
    }
}
