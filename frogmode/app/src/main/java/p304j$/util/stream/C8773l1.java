package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.l1 */
/* loaded from: classes2.dex */
public final class C8773l1 extends AbstractC8788o1 implements InterfaceC8744f2 {

    /* renamed from: h */
    public final int[] f36880h;

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
    }

    public C8773l1(Spliterator spliterator, AbstractC8715a abstractC8715a, int[] iArr) {
        super(spliterator, abstractC8715a, iArr.length);
        this.f36880h = iArr;
    }

    public C8773l1(C8773l1 c8773l1, Spliterator spliterator, long j8, long j9) {
        super(c8773l1, spliterator, j8, j9, c8773l1.f36880h.length);
        this.f36880h = c8773l1.f36880h;
    }

    @Override // p304j$.util.stream.AbstractC8788o1
    /* renamed from: b */
    public final AbstractC8788o1 mo14609b(Spliterator spliterator, long j8, long j9) {
        return new C8773l1(this, spliterator, j8, j9);
    }

    @Override // p304j$.util.stream.AbstractC8788o1, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        int i9 = this.f36898f;
        if (i9 >= this.f36899g) {
            throw new IndexOutOfBoundsException(Integer.toString(this.f36898f));
        }
        int[] iArr = this.f36880h;
        this.f36898f = i9 + 1;
        iArr[i9] = i8;
    }
}
