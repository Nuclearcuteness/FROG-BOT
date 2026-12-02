package com.google.android.gms.internal.cast;

import p041E6.C0899A;

/* renamed from: com.google.android.gms.internal.cast.h2 */
/* loaded from: classes3.dex */
public abstract class AbstractC6704h2 implements Cloneable {

    /* renamed from: m */
    public final AbstractC6708i2 f27050m;

    /* renamed from: n */
    public AbstractC6708i2 f27051n;

    public AbstractC6704h2(AbstractC6708i2 abstractC6708i2) {
        this.f27050m = abstractC6708i2;
        if (abstractC6708i2.m12008g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f27051n = (AbstractC6708i2) abstractC6708i2.mo11682h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r3 != false) goto L12;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC6708i2 m11997a() {
        AbstractC6708i2 m11998b = m11998b();
        byte byteValue = ((Byte) m11998b.mo11682h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean mo11760e = C6600H2.f26816c.m11818a(m11998b.getClass()).mo11760e(m11998b);
                m11998b.mo11682h(2, true == mo11760e ? m11998b : null);
            }
            throw new C0899A("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return m11998b;
    }

    /* renamed from: b */
    public final AbstractC6708i2 m11998b() {
        if (!this.f27051n.m12008g()) {
            return this.f27051n;
        }
        AbstractC6708i2 abstractC6708i2 = this.f27051n;
        abstractC6708i2.getClass();
        C6600H2.f26816c.m11818a(abstractC6708i2.getClass()).mo11759d(abstractC6708i2);
        abstractC6708i2.m12006d();
        return this.f27051n;
    }

    /* renamed from: c */
    public final void m11999c() {
        if (this.f27051n.m12008g()) {
            return;
        }
        AbstractC6708i2 abstractC6708i2 = (AbstractC6708i2) this.f27050m.mo11682h(4, null);
        C6600H2.f26816c.m11818a(abstractC6708i2.getClass()).mo11761f(abstractC6708i2, this.f27051n);
        this.f27051n = abstractC6708i2;
    }

    public final Object clone() {
        AbstractC6704h2 abstractC6704h2 = (AbstractC6704h2) this.f27050m.mo11682h(5, null);
        abstractC6704h2.f27051n = m11998b();
        return abstractC6704h2;
    }
}
