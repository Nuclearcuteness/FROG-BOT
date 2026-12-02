package p304j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.N0 */
/* loaded from: classes2.dex */
public abstract class AbstractC8652N0 extends AbstractC8612F0 implements InterfaceC8597C0 {
    @Override // p304j$.util.stream.InterfaceC8602D0
    /* renamed from: p */
    public final /* synthetic */ Object[] mo14492p(IntFunction intFunction) {
        return AbstractC8808s1.m14652m(this, intFunction);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: f */
    public final void mo14487f(Object obj) {
        ((InterfaceC8597C0) this.f36613a).mo14487f(obj);
        ((InterfaceC8597C0) this.f36614b).mo14487f(obj);
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: d */
    public final void mo14485d(Object obj, int i8) {
        InterfaceC8602D0 interfaceC8602D0 = this.f36613a;
        ((InterfaceC8597C0) interfaceC8602D0).mo14485d(obj, i8);
        ((InterfaceC8597C0) this.f36614b).mo14485d(obj, i8 + ((int) ((InterfaceC8597C0) interfaceC8602D0).count()));
    }

    @Override // p304j$.util.stream.InterfaceC8597C0
    /* renamed from: e */
    public final Object mo14486e() {
        long j8 = this.f36615c;
        if (j8 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object mo14484c = mo14484c((int) j8);
        mo14485d(mo14484c, 0);
        return mo14484c;
    }

    public final String toString() {
        long j8 = this.f36615c;
        return j8 < 32 ? String.format("%s[%s.%s]", getClass().getName(), this.f36613a, this.f36614b) : String.format("%s[size=%d]", getClass().getName(), Long.valueOf(j8));
    }
}
