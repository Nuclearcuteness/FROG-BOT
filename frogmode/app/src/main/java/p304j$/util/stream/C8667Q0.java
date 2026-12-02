package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.Q0 */
/* loaded from: classes2.dex */
public final class C8667Q0 extends C8662P0 implements InterfaceC8807s0 {
    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
    }

    @Override // p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceC8602D0 mo14527a() {
        mo14527a();
        return this;
    }

    @Override // p304j$.util.stream.InterfaceC8807s0, p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8832x0 mo14527a() {
        int i8 = this.f36695b;
        double[] dArr = this.f36694a;
        if (i8 >= dArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f36695b), Integer.valueOf(dArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        double[] dArr = this.f36694a;
        if (j8 != dArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j8), Integer.valueOf(dArr.length)));
        }
        this.f36695b = 0;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        int i8 = this.f36695b;
        double[] dArr = this.f36694a;
        if (i8 < dArr.length) {
            this.f36695b = 1 + i8;
            dArr[i8] = d8;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(dArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = this.f36695b;
        double[] dArr = this.f36694a;
        if (i8 < dArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f36695b), Integer.valueOf(dArr.length)));
        }
    }

    @Override // p304j$.util.stream.C8662P0
    public final String toString() {
        double[] dArr = this.f36694a;
        return String.format("DoubleFixedNodeBuilder[%d][%s]", Integer.valueOf(dArr.length - this.f36695b), Arrays.toString(dArr));
    }
}
