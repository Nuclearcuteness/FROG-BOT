package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import java.util.function.DoubleFunction;
import java.util.function.DoublePredicate;
import java.util.function.DoubleToIntFunction;
import java.util.function.DoubleToLongFunction;
import java.util.function.DoubleUnaryOperator;

/* renamed from: j$.util.stream.p */
/* loaded from: classes2.dex */
public final class C8791p extends AbstractC8718a2 {

    /* renamed from: b */
    public final /* synthetic */ int f36903b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC8715a f36904c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8791p(AbstractC8715a abstractC8715a, InterfaceC8754h2 interfaceC8754h2, int i8) {
        super(interfaceC8754h2);
        this.f36903b = i8;
        this.f36904c = abstractC8715a;
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        switch (this.f36903b) {
            case 4:
                this.f36805a.mo14467m(-1L);
                break;
            default:
                super.mo14467m(j8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        switch (this.f36903b) {
            case 0:
                this.f36805a.accept((InterfaceC8754h2) ((DoubleFunction) ((C8796q) this.f36904c).f36910n).apply(d8));
                return;
            case 1:
                this.f36805a.accept(((DoubleUnaryOperator) ((C8801r) this.f36904c).f36921n).applyAsDouble(d8));
                return;
            case 2:
                ((C8806s) this.f36904c).getClass();
                DoubleToIntFunction doubleToIntFunction = null;
                doubleToIntFunction.applyAsInt(d8);
                throw null;
            case 3:
                ((C8811t) this.f36904c).getClass();
                DoubleToLongFunction doubleToLongFunction = null;
                doubleToLongFunction.applyAsLong(d8);
                throw null;
            case 4:
                ((C8821v) this.f36904c).getClass();
                DoublePredicate doublePredicate = null;
                doublePredicate.test(d8);
                throw null;
            default:
                ((DoubleConsumer) ((C8801r) this.f36904c).f36921n).accept(d8);
                this.f36805a.accept(d8);
                return;
        }
    }
}
