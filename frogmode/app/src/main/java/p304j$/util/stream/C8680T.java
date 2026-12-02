package p304j$.util.stream;

import java.util.function.IntConsumer;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;

/* renamed from: j$.util.stream.T */
/* loaded from: classes2.dex */
public final class C8680T extends AbstractC8724b2 {

    /* renamed from: b */
    public final /* synthetic */ int f36714b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC8715a f36715c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8680T(AbstractC8715a abstractC8715a, InterfaceC8754h2 interfaceC8754h2, int i8) {
        super(interfaceC8754h2);
        this.f36714b = i8;
        this.f36715c = abstractC8715a;
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        switch (this.f36714b) {
            case 5:
                this.f36811a.mo14467m(-1L);
                break;
            default:
                super.mo14467m(j8);
                break;
        }
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        switch (this.f36714b) {
            case 0:
                this.f36811a.accept((InterfaceC8754h2) ((IntFunction) ((C8796q) this.f36715c).f36910n).apply(i8));
                return;
            case 1:
                ((IntConsumer) ((C8685U) this.f36715c).f36723n).accept(i8);
                this.f36811a.accept(i8);
                return;
            case 2:
                ((C8806s) this.f36715c).getClass();
                IntUnaryOperator intUnaryOperator = null;
                intUnaryOperator.applyAsInt(i8);
                throw null;
            case 3:
                ((C8811t) this.f36715c).getClass();
                IntToLongFunction intToLongFunction = null;
                intToLongFunction.applyAsLong(i8);
                throw null;
            case 4:
                ((C8821v) this.f36715c).getClass();
                IntToDoubleFunction intToDoubleFunction = null;
                intToDoubleFunction.applyAsDouble(i8);
                throw null;
            default:
                ((C8806s) this.f36715c).getClass();
                IntPredicate intPredicate = null;
                intPredicate.test(i8);
                throw null;
        }
    }
}
