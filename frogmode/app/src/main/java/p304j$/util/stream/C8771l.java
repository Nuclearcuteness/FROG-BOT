package p304j$.util.stream;

import java.util.HashSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;

/* renamed from: j$.util.stream.l */
/* loaded from: classes2.dex */
public final class C8771l extends AbstractC8734d2 {

    /* renamed from: b */
    public final /* synthetic */ int f36876b;

    /* renamed from: c */
    public Object f36877c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8771l(AbstractC8715a abstractC8715a, InterfaceC8754h2 interfaceC8754h2, int i8) {
        super(interfaceC8754h2);
        this.f36876b = i8;
        this.f36877c = abstractC8715a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8771l(InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36876b = 0;
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        switch (this.f36876b) {
            case 0:
                this.f36877c = null;
                this.f36831a.mo14466l();
                break;
            default:
                super.mo14466l();
                break;
        }
    }

    @Override // p304j$.util.stream.AbstractC8734d2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        switch (this.f36876b) {
            case 0:
                this.f36877c = new HashSet();
                this.f36831a.mo14467m(-1L);
                break;
            case 1:
            default:
                super.mo14467m(j8);
                break;
            case 2:
                this.f36831a.mo14467m(-1L);
                break;
        }
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f36876b) {
            case 0:
                if (!((HashSet) this.f36877c).contains(obj)) {
                    ((HashSet) this.f36877c).add(obj);
                    this.f36831a.accept((InterfaceC8754h2) obj);
                    break;
                }
                break;
            case 1:
                ((Consumer) ((C8796q) this.f36877c).f36910n).accept(obj);
                this.f36831a.accept((InterfaceC8754h2) obj);
                break;
            case 2:
                if (((Predicate) ((C8796q) this.f36877c).f36910n).test(obj)) {
                    this.f36831a.accept((InterfaceC8754h2) obj);
                    break;
                }
                break;
            case 3:
                this.f36831a.accept((InterfaceC8754h2) ((Function) ((C8796q) this.f36877c).f36910n).apply(obj));
                break;
            case 4:
                this.f36831a.accept(((ToIntFunction) ((C8685U) this.f36877c).f36723n).applyAsInt(obj));
                break;
            case 5:
                this.f36831a.accept(((ToLongFunction) ((C8732d0) this.f36877c).f36830n).applyAsLong(obj));
                break;
            default:
                this.f36831a.accept(((ToDoubleFunction) ((C8801r) this.f36877c).f36921n).applyAsDouble(obj));
                break;
        }
    }
}
