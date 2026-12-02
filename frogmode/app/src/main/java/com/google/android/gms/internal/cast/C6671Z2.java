package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p049F5.C1096d;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p172U1.C4679c;
import p304j$.util.DesugarCollections;

/* renamed from: com.google.android.gms.internal.cast.Z2 */
/* loaded from: classes3.dex */
public final class C6671Z2 {

    /* renamed from: n */
    public static final C1930b f26933n = new C1930b("SessionFlowSummary", null);

    /* renamed from: o */
    public static final String f26934o = "21.4.0";

    /* renamed from: p */
    public static long f26935p = System.currentTimeMillis();

    /* renamed from: a */
    public final C6593G f26936a;

    /* renamed from: b */
    public final List f26937b;

    /* renamed from: c */
    public final List f26938c;

    /* renamed from: d */
    public final List f26939d;

    /* renamed from: e */
    public final Map f26940e;

    /* renamed from: f */
    public final C6644T f26941f;

    /* renamed from: g */
    public final String f26942g;

    /* renamed from: h */
    public final long f26943h;

    /* renamed from: i */
    public final long f26944i;

    /* renamed from: j */
    public C1096d f26945j;

    /* renamed from: k */
    public String f26946k;

    /* renamed from: l */
    public String f26947l;

    /* renamed from: m */
    public String f26948m;

    public C6671Z2(C6644T c6644t, String str) {
        C6620M2 c6620m2 = C6620M2.f26858a;
        C6593G c6593g = new C6593G();
        c6593g.f26802a = c6620m2;
        this.f26936a = c6593g;
        this.f26937b = Collections.synchronizedList(new ArrayList());
        this.f26938c = Collections.synchronizedList(new ArrayList());
        this.f26939d = Collections.synchronizedList(new ArrayList());
        this.f26940e = DesugarCollections.synchronizedMap(new HashMap());
        this.f26941f = c6644t;
        this.f26942g = str;
        this.f26943h = System.currentTimeMillis();
        long j8 = f26935p;
        f26935p = 1 + j8;
        this.f26944i = j8;
    }

    /* renamed from: a */
    public final void m11907a(C1096d c1096d) {
        if (c1096d == null) {
            m11908b(2);
            return;
        }
        AbstractC3556s.m6541b();
        CastDevice castDevice = c1096d.f3897k;
        if (castDevice == null) {
            m11908b(3);
            return;
        }
        this.f26945j = c1096d;
        String str = this.f26947l;
        String str2 = castDevice.f26635x;
        if (str == null) {
            this.f26947l = str2;
            this.f26948m = castDevice.f26628q;
            c1096d.m2213b();
        } else {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            m11908b(5);
        }
    }

    /* renamed from: b */
    public final void m11908b(int i8) {
        Integer valueOf = Integer.valueOf(i8 - 1);
        Map map = this.f26940e;
        C6677b c6677b = (C6677b) map.get(valueOf);
        if (c6677b != null) {
            c6677b.f26961d.incrementAndGet();
            c6677b.f26959b = System.currentTimeMillis();
        } else {
            C6677b c6677b2 = new C6677b(new C4679c(i8));
            c6677b2.f26960c = this.f26943h;
            map.put(valueOf, c6677b2);
        }
    }
}
