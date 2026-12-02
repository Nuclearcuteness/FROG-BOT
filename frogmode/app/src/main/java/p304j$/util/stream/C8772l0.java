package p304j$.util.stream;

import java.util.function.Predicate;

/* renamed from: j$.util.stream.l0 */
/* loaded from: classes2.dex */
public final class C8772l0 extends AbstractC8792p0 {

    /* renamed from: c */
    public final /* synthetic */ EnumC8797q0 f36878c;

    /* renamed from: d */
    public final /* synthetic */ Predicate f36879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8772l0(EnumC8797q0 enumC8797q0, Predicate predicate) {
        super(enumC8797q0);
        this.f36878c = enumC8797q0;
        this.f36879d = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.f36905a) {
            return;
        }
        boolean test = this.f36879d.test(obj);
        EnumC8797q0 enumC8797q0 = this.f36878c;
        if (test == enumC8797q0.f36912a) {
            this.f36905a = true;
            this.f36906b = enumC8797q0.f36913b;
        }
    }
}
