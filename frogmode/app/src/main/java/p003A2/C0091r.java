package p003A2;

import p029D2.AbstractC0558D;
import p125O4.C3340W2;
import p279g2.InterfaceC7413O;
import p292h6.InterfaceC7622h;
import p411v3.C11477M;

/* renamed from: A2.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0091r implements InterfaceC7622h {

    /* renamed from: m */
    public final /* synthetic */ int f334m;

    /* renamed from: n */
    public final /* synthetic */ Object f335n;

    public /* synthetic */ C0091r(int i8, Object obj) {
        this.f334m = i8;
        this.f335n = obj;
    }

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        switch (this.f334m) {
            case 0:
                try {
                    return (InterfaceC0038G) ((Class) this.f335n).getConstructor(null).newInstance(null);
                } catch (Exception e3) {
                    throw new IllegalStateException(e3);
                }
            case 1:
                return (C11477M) this.f335n;
            case 2:
                return (InterfaceC7413O) this.f335n;
            case 3:
                return (AbstractC0558D) this.f335n;
            case 4:
                return (InterfaceC0038G) this.f335n;
            default:
                return (C3340W2) this.f335n;
        }
    }
}
