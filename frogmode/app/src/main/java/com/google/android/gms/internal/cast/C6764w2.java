package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.w2 */
/* loaded from: classes3.dex */
public final class C6764w2 implements InterfaceC6572A2 {

    /* renamed from: a */
    public final InterfaceC6572A2[] f27184a;

    public C6764w2(InterfaceC6572A2... interfaceC6572A2Arr) {
        this.f27184a = interfaceC6572A2Arr;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6572A2
    /* renamed from: a */
    public final C6608J2 mo11683a(Class cls) {
        for (int i8 = 0; i8 < 2; i8++) {
            InterfaceC6572A2 interfaceC6572A2 = this.f27184a[i8];
            if (interfaceC6572A2.mo11684b(cls)) {
                return interfaceC6572A2.mo11683a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6572A2
    /* renamed from: b */
    public final boolean mo11684b(Class cls) {
        for (int i8 = 0; i8 < 2; i8++) {
            if (this.f27184a[i8].mo11684b(cls)) {
                return true;
            }
        }
        return false;
    }
}
