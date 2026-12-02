package com.google.android.gms.internal.cast;

import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.G */
/* loaded from: classes3.dex */
public final class C6593G implements InterfaceC6585E {

    /* renamed from: a */
    public volatile InterfaceC6585E f26802a;

    /* renamed from: b */
    public Object f26803b;

    @Override // com.google.android.gms.internal.cast.InterfaceC6585E
    /* renamed from: a */
    public final Object mo11802a() {
        InterfaceC6585E interfaceC6585E = this.f26802a;
        C6589F c6589f = C6589F.f26770a;
        if (interfaceC6585E != c6589f) {
            synchronized (this) {
                try {
                    if (this.f26802a != c6589f) {
                        Object mo11802a = this.f26802a.mo11802a();
                        this.f26803b = mo11802a;
                        this.f26802a = c6589f;
                        return mo11802a;
                    }
                } finally {
                }
            }
        }
        return this.f26803b;
    }

    public final String toString() {
        Object obj = this.f26802a;
        if (obj == C6589F.f26770a) {
            obj = AbstractC5147m.m8443n("<supplier that returned ", String.valueOf(this.f26803b), ">");
        }
        return AbstractC5147m.m8443n("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}
