package p304j$.util.stream;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.Z0 */
/* loaded from: classes2.dex */
public final class C8711Z0 extends C8706Y0 implements InterfaceC8812t0 {
    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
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
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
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

    @Override // p304j$.util.stream.InterfaceC8812t0, p304j$.util.stream.InterfaceC8822v0
    /* renamed from: a */
    public final InterfaceC8842z0 mo14527a() {
        int i8 = this.f36781b;
        int[] iArr = this.f36780a;
        if (i8 >= iArr.length) {
            return this;
        }
        throw new IllegalStateException(String.format("Current size %d is less than fixed size %d", Integer.valueOf(this.f36781b), Integer.valueOf(iArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        int[] iArr = this.f36780a;
        if (j8 != iArr.length) {
            throw new IllegalStateException(String.format("Begin size %d is not equal to fixed size %d", Long.valueOf(j8), Integer.valueOf(iArr.length)));
        }
        this.f36781b = 0;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        int i9 = this.f36781b;
        int[] iArr = this.f36780a;
        if (i9 < iArr.length) {
            this.f36781b = 1 + i9;
            iArr[i9] = i8;
            return;
        }
        throw new IllegalStateException(String.format("Accept exceeded fixed size of %d", Integer.valueOf(iArr.length)));
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final void mo14466l() {
        int i8 = this.f36781b;
        int[] iArr = this.f36780a;
        if (i8 < iArr.length) {
            throw new IllegalStateException(String.format("End size %d is less than fixed size %d", Integer.valueOf(this.f36781b), Integer.valueOf(iArr.length)));
        }
    }

    @Override // p304j$.util.stream.C8706Y0
    public final String toString() {
        int[] iArr = this.f36780a;
        return String.format("IntFixedNodeBuilder[%d][%s]", Integer.valueOf(iArr.length - this.f36781b), Arrays.toString(iArr));
    }
}
