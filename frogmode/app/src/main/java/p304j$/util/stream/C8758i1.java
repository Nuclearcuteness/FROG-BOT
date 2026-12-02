package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.i1 */
/* loaded from: classes2.dex */
public final class C8758i1 extends C8753h1 implements InterfaceC8817u0 {
    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14523k((Long) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2
    /* renamed from: k */
    public final /* synthetic */ void mo14523k(Long l8) {
        AbstractC8808s1.m14648i(this, l8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC8602D0 mo14527a() {
        mo14527a();
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8817u0, p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8592B0 mo14527a() {
        int i8 = this.f36850b;
        long[] jArr = this.f36849a;
        if (i8 >= jArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f36850b), Integer.valueOf(jArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        long[] jArr = this.f36849a;
        if (j8 != jArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j8), Integer.valueOf(jArr.length)));
        }
        this.f36850b = 0;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        int i8 = this.f36850b;
        long[] jArr = this.f36849a;
        if (i8 < jArr.length) {
            this.f36850b = 1 + i8;
            jArr[i8] = j8;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(jArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = this.f36850b;
        long[] jArr = this.f36849a;
        if (i8 < jArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f36850b), Integer.valueOf(jArr.length)));
        }
    }

    @Override // p304j$.util.stream.C8753h1
    public final String toString() {
        long[] jArr = this.f36849a;
        return String.format("LongFixedNodeBuilder[%d][%s]", Integer.valueOf(jArr.length - this.f36850b), Arrays.toString(jArr));
    }
}
