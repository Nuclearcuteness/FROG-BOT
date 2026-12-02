package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.t2 */
/* loaded from: classes3.dex */
public final class C6752t2 extends AbstractC6756u2 {
    @Override // com.google.android.gms.internal.cast.AbstractC6756u2
    /* renamed from: a */
    public final void mo12039a(long j8, Object obj) {
        AbstractC6666Y1 abstractC6666Y1 = (AbstractC6666Y1) ((InterfaceC6728n2) AbstractC6659W2.m11893g(j8, obj));
        if (abstractC6666Y1.f26930m) {
            abstractC6666Y1.f26930m = false;
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6756u2
    /* renamed from: b */
    public final void mo12040b(long j8, Object obj, Object obj2) {
        InterfaceC6728n2 interfaceC6728n2 = (InterfaceC6728n2) AbstractC6659W2.m11893g(j8, obj);
        InterfaceC6728n2 interfaceC6728n22 = (InterfaceC6728n2) AbstractC6659W2.m11893g(j8, obj2);
        int size = interfaceC6728n2.size();
        int size2 = interfaceC6728n22.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC6666Y1) interfaceC6728n2).f26930m) {
                interfaceC6728n2 = interfaceC6728n2.mo11821r(size2 + size);
            }
            interfaceC6728n2.addAll(interfaceC6728n22);
        }
        if (size > 0) {
            interfaceC6728n22 = interfaceC6728n2;
        }
        AbstractC6659W2.m11897k(j8, obj, interfaceC6728n22);
    }
}
