package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.m1 */
/* loaded from: classes2.dex */
public final class C8778m1 extends AbstractC8788o1 implements InterfaceC8749g2 {

    /* renamed from: h */
    public final long[] f36883h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14523k((Long) obj);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        AbstractC8808s1.m14648i(this, l8);
    }

    public C8778m1(Spliterator spliterator, AbstractC8715a abstractC8715a, long[] jArr) {
        super(spliterator, abstractC8715a, jArr.length);
        this.f36883h = jArr;
    }

    public C8778m1(C8778m1 c8778m1, Spliterator spliterator, long j8, long j9) {
        super(c8778m1, spliterator, j8, j9, c8778m1.f36883h.length);
        this.f36883h = c8778m1.f36883h;
    }

    @Override // p304j$.util.stream.AbstractC8788o1
    /* renamed from: b */
    public final AbstractC8788o1 mo14609b(Spliterator spliterator, long j8, long j9) {
        return new C8778m1(this, spliterator, j8, j9);
    }

    @Override // p304j$.util.stream.AbstractC8788o1, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        int i8 = this.f36898f;
        if (i8 >= this.f36899g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f36898f));
        }
        long[] jArr = this.f36883h;
        this.f36898f = i8 + 1;
        jArr[i8] = j8;
    }
}
