package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.X0 */
/* loaded from: classes2.dex */
public final class C8701X0 extends C8617G0 implements InterfaceC8822v0 {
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

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8602D0 mo14527a() {
        int i8 = this.f36628b;
        Object[] objArr = this.f36627a;
        if (i8 >= objArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f36628b), Integer.valueOf(objArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        Object[] objArr = this.f36627a;
        if (j8 != objArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j8), Integer.valueOf(objArr.length)));
        }
        this.f36628b = 0;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        int i8 = this.f36628b;
        Object[] objArr = this.f36627a;
        if (i8 < objArr.length) {
            this.f36628b = 1 + i8;
            objArr[i8] = obj;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(objArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = this.f36628b;
        Object[] objArr = this.f36627a;
        if (i8 < objArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f36628b), Integer.valueOf(objArr.length)));
        }
    }

    @Override // p304j$.util.stream.C8617G0
    public final String toString() {
        Object[] objArr = this.f36627a;
        return String.format("FixedNodeBuilder[%d][%s]", Integer.valueOf(objArr.length - this.f36628b), Arrays.toString(objArr));
    }
}
