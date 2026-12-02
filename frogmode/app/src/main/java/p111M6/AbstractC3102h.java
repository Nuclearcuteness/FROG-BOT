package p111M6;

import p093K6.InterfaceC2717d;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5459z;
import p195W6.InterfaceC5441h;

/* renamed from: M6.h */
/* loaded from: classes.dex */
public abstract class AbstractC3102h extends AbstractC3101g implements InterfaceC5441h {

    /* renamed from: n */
    public final int f11116n;

    public AbstractC3102h(int i8, InterfaceC2717d interfaceC2717d) {
        super(interfaceC2717d);
        this.f11116n = i8;
    }

    @Override // p195W6.InterfaceC5441h
    /* renamed from: d */
    public final int mo5484d() {
        return this.f11116n;
    }

    @Override // p111M6.AbstractC3095a
    public final String toString() {
        if (this.f11110m != null) {
            return super.toString();
        }
        AbstractC5458y.f22114a.getClass();
        String m9036a = C5459z.m9036a(this);
        AbstractC5444k.m9027g(m9036a, "renderLambdaToString(...)");
        return m9036a;
    }
}
