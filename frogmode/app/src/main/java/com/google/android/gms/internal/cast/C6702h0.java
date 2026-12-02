package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.util.Log;
import java.math.BigInteger;
import java.util.Map;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.h0 */
/* loaded from: classes3.dex */
public final class C6702h0 {

    /* renamed from: d */
    public static final C1930b f27045d = new C1930b("ApplicationAnalyticsUtils", null);

    /* renamed from: e */
    public static final String f27046e = "21.4.0";

    /* renamed from: a */
    public final String f27047a;

    /* renamed from: b */
    public final Map f27048b;

    /* renamed from: c */
    public final Map f27049c;

    public C6702h0(String str, Bundle bundle) {
        this.f27047a = str;
        this.f27048b = AbstractC6689e.m11957Z("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", bundle);
        this.f27049c = AbstractC6689e.m11957Z("com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON", bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C6762w0 m11995a(C6698g0 c6698g0, int i8) {
        int i9;
        Map map;
        int i10;
        C6758v0 m11996b = m11996b(c6698g0);
        C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
        Map map2 = this.f27049c;
        if (map2 != null) {
            Integer valueOf = Integer.valueOf(i8);
            if (map2.containsKey(valueOf)) {
                Integer num = (Integer) map2.get(valueOf);
                AbstractC3556s.m6544e(num);
                i9 = num.intValue();
                m12027m.m11999c();
                C6742r0.m12032r((C6742r0) m12027m.f27051n, i9);
                map = this.f27048b;
                if (map != null) {
                    Integer valueOf2 = Integer.valueOf(i8);
                    if (map.containsKey(valueOf2)) {
                        Integer num2 = (Integer) map.get(valueOf2);
                        AbstractC3556s.m6544e(num2);
                        i10 = num2.intValue();
                        m12027m.m11999c();
                        C6742r0.m12033s((C6742r0) m12027m.f27051n, i10);
                        m11996b.m12049e((C6742r0) m12027m.m11997a());
                        return (C6762w0) m11996b.m11997a();
                    }
                }
                i10 = i8 + 10000;
                m12027m.m11999c();
                C6742r0.m12033s((C6742r0) m12027m.f27051n, i10);
                m11996b.m12049e((C6742r0) m12027m.m11997a());
                return (C6762w0) m11996b.m11997a();
            }
        }
        i9 = i8 + 10000;
        m12027m.m11999c();
        C6742r0.m12032r((C6742r0) m12027m.f27051n, i9);
        map = this.f27048b;
        if (map != null) {
        }
        i10 = i8 + 10000;
        m12027m.m11999c();
        C6742r0.m12033s((C6742r0) m12027m.f27051n, i10);
        m11996b.m12049e((C6742r0) m12027m.m11997a());
        return (C6762w0) m11996b.m11997a();
    }

    /* renamed from: b */
    public final C6758v0 m11996b(C6698g0 c6698g0) {
        long j8;
        C6758v0 m12051m = C6762w0.m12051m();
        long j9 = c6698g0.f27036d;
        m12051m.m11999c();
        C6762w0.m12058t((C6762w0) m12051m.f27051n, j9);
        int i8 = c6698g0.f27037e;
        c6698g0.f27037e = i8 + 1;
        m12051m.m11999c();
        C6762w0.m12053o((C6762w0) m12051m.f27051n, i8);
        String str = c6698g0.f27035c;
        if (str != null) {
            m12051m.m11999c();
            C6762w0.m12063y((C6762w0) m12051m.f27051n, str);
        }
        String str2 = c6698g0.f27040h;
        if (str2 != null) {
            m12051m.m11999c();
            C6762w0.m12059u((C6762w0) m12051m.f27051n, str2);
        }
        C6730o0 m12019l = C6734p0.m12019l();
        m12019l.m11999c();
        C6734p0.m12021n((C6734p0) m12019l.f27051n, f27046e);
        m12019l.m11999c();
        C6734p0.m12020m((C6734p0) m12019l.f27051n, this.f27047a);
        C6734p0 c6734p0 = (C6734p0) m12019l.m11997a();
        m12051m.m11999c();
        C6762w0.m12056r((C6762w0) m12051m.f27051n, c6734p0);
        C6738q0 m12026l = C6742r0.m12026l();
        if (c6698g0.f27034b != null) {
            C6622N0 m11871l = C6626O0.m11871l();
            String str3 = c6698g0.f27034b;
            m11871l.m11999c();
            C6626O0.m11872m((C6626O0) m11871l.f27051n, str3);
            C6626O0 c6626o0 = (C6626O0) m11871l.m11997a();
            m12026l.m11999c();
            C6742r0.m12029o((C6742r0) m12026l.f27051n, c6626o0);
        }
        m12026l.m11999c();
        C6742r0.m12030p((C6742r0) m12026l.f27051n, false);
        String str4 = c6698g0.f27038f;
        if (str4 != null) {
            try {
                String replace = str4.replace("-", "");
                j8 = new BigInteger(replace.substring(0, Math.min(16, replace.length())), 16).longValue();
            } catch (NumberFormatException e3) {
                Object[] objArr = {str4};
                C1930b c1930b = f27045d;
                Log.w(c1930b.f6967a, c1930b.m3979d("receiverSessionId %s is not valid for hash", objArr), e3);
                j8 = 0;
            }
            m12026l.m11999c();
            C6742r0.m12031q((C6742r0) m12026l.f27051n, j8);
        }
        int i9 = c6698g0.f27039g;
        m12026l.m11999c();
        C6742r0.m12034t((C6742r0) m12026l.f27051n, i9);
        boolean z8 = c6698g0.f27033a.f26969h == 2;
        m12026l.m11999c();
        C6742r0.m12035u((C6742r0) m12026l.f27051n, z8);
        boolean z9 = c6698g0.f27041i;
        m12026l.m11999c();
        C6742r0.m12038x((C6742r0) m12026l.f27051n, z9);
        m12051m.m11999c();
        C6762w0.m12054p((C6762w0) m12051m.f27051n, (C6742r0) m12026l.m11997a());
        return m12051m;
    }
}
