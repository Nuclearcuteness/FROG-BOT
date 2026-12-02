package p293h7;

import p195W6.AbstractC5444k;

/* renamed from: h7.d */
/* loaded from: classes.dex */
public final class C7675d implements InterfaceC7687j {

    /* renamed from: m */
    public final C7673c[] f31504m;

    public C7675d(C7673c[] c7673cArr) {
        this.f31504m = c7673cArr;
    }

    /* renamed from: a */
    public final void m13289a() {
        for (C7673c c7673c : this.f31504m) {
            InterfaceC7660S interfaceC7660S = c7673c.f31501r;
            if (interfaceC7660S == null) {
                AbstractC5444k.m9032l("handle");
                throw null;
            }
            interfaceC7660S.mo13207a();
        }
    }

    @Override // p293h7.InterfaceC7687j
    /* renamed from: c */
    public final void mo13290c(Throwable th) {
        m13289a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f31504m + ']';
    }
}
