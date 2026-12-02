package com.google.android.gms.internal.cast;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p040E5.AbstractC0898z;
import p049F5.BinderC1085A;
import p049F5.C1095c;
import p095L.C2770w;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.f */
/* loaded from: classes3.dex */
public final class C6693f {

    /* renamed from: a */
    public final Context f27011a;

    /* renamed from: b */
    public final String f27012b;

    /* renamed from: c */
    public final BinderC1085A f27013c;

    /* renamed from: d */
    public final C1095c f27014d;

    /* renamed from: e */
    public final BinderC6737q f27015e;

    public C6693f(Context context, C1095c c1095c, BinderC6737q binderC6737q) {
        String m5033L;
        boolean isEmpty = Collections.unmodifiableList(c1095c.f3875n).isEmpty();
        String str = c1095c.f3874m;
        if (isEmpty) {
            m5033L = AbstractC0898z.m1982a(str);
        } else {
            List unmodifiableList = Collections.unmodifiableList(c1095c.f3875n);
            if (str == null) {
                throw new IllegalArgumentException("applicationId cannot be null");
            }
            if (unmodifiableList == null) {
                throw new IllegalArgumentException("namespaces cannot be null");
            }
            m5033L = C2770w.m5033L(new C2770w(str, unmodifiableList));
        }
        this.f27013c = new BinderC1085A(this);
        this.f27011a = context.getApplicationContext();
        AbstractC3556s.m6542c(m5033L);
        this.f27012b = m5033L;
        this.f27014d = c1095c;
        this.f27015e = binderC6737q;
    }
}
