package p304j$.util.stream;

import java.util.function.LongConsumer;
import java.util.function.LongFunction;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import java.util.function.LongToIntFunction;
import java.util.function.LongUnaryOperator;

/* renamed from: j$.util.stream.a0 */
/* loaded from: classes2.dex */
public final class C8716a0 extends AbstractC8729c2 {

    /* renamed from: b */
    public final /* synthetic */ int f36803b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC8715a f36804c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8716a0(AbstractC8715a abstractC8715a, InterfaceC8754h2 interfaceC8754h2, int i8) {
        super(interfaceC8754h2);
        this.f36803b = i8;
        this.f36804c = abstractC8715a;
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        switch (this.f36803b) {
            case 4:
                this.f36820a.mo14467m(-1L);
                break;
            default:
                super.mo14467m(j8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        switch (this.f36803b) {
            case 0:
                this.f36820a.accept((InterfaceC8754h2) ((LongFunction) ((C8796q) this.f36804c).f36910n).apply(j8));
                return;
            case 1:
                ((C8811t) this.f36804c).getClass();
                LongUnaryOperator longUnaryOperator = null;
                longUnaryOperator.applyAsLong(j8);
                throw null;
            case 2:
                ((C8806s) this.f36804c).getClass();
                LongToIntFunction longToIntFunction = null;
                longToIntFunction.applyAsInt(j8);
                throw null;
            case 3:
                ((C8821v) this.f36804c).getClass();
                LongToDoubleFunction longToDoubleFunction = null;
                longToDoubleFunction.applyAsDouble(j8);
                throw null;
            case 4:
                ((C8811t) this.f36804c).getClass();
                LongPredicate longPredicate = null;
                longPredicate.test(j8);
                throw null;
            default:
                ((LongConsumer) ((C8732d0) this.f36804c).f36830n).accept(j8);
                this.f36820a.accept(j8);
                return;
        }
    }
}
