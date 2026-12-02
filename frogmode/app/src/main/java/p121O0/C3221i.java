package p121O0;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: O0.i */
/* loaded from: classes.dex */
public final class C3221i {

    /* renamed from: a */
    public final AbstractC5445l f11592a;

    /* renamed from: b */
    public final AbstractC5445l f11593b;

    /* renamed from: c */
    public final boolean f11594c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3221i(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8) {
        this.f11592a = (AbstractC5445l) interfaceC5040a;
        this.f11593b = (AbstractC5445l) interfaceC5040a2;
        this.f11594c = z8;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.a, W6.l] */
    /* renamed from: a */
    public final InterfaceC5040a m5608a() {
        return this.f11593b;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [V6.a, W6.l] */
    /* JADX WARN: Type inference failed for: r1v6, types: [V6.a, W6.l] */
    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f11592a.mo15a()).floatValue() + ", maxValue=" + ((Number) this.f11593b.mo15a()).floatValue() + ", reverseScrolling=" + this.f11594c + ')';
    }
}
