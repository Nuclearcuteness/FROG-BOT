package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import org.chromium.net.UrlRequest;
import p083J5.C1930b;
import p188W.AbstractC5147m;
import p220Z5.HandlerC5847e;
import p442z0.AbstractC12295c;

/* renamed from: com.google.android.gms.internal.cast.H0 */
/* loaded from: classes3.dex */
public final class C6598H0 {

    /* renamed from: i */
    public static final C1930b f26805i = new C1930b("FeatureUsageAnalytics", null);

    /* renamed from: j */
    public static final String f26806j = "21.4.0";

    /* renamed from: k */
    public static C6598H0 f26807k;

    /* renamed from: a */
    public final C6644T f26808a;

    /* renamed from: b */
    public final SharedPreferences f26809b;

    /* renamed from: c */
    public final String f26810c;

    /* renamed from: h */
    public long f26815h;

    /* renamed from: f */
    public final HashSet f26813f = new HashSet();

    /* renamed from: g */
    public final HashSet f26814g = new HashSet();

    /* renamed from: e */
    public final HandlerC5847e f26812e = new HandlerC5847e(Looper.getMainLooper(), 3);

    /* renamed from: d */
    public final RunnableC6761w f26811d = new RunnableC6761w(2, this);

    public C6598H0(SharedPreferences sharedPreferences, C6644T c6644t, String str) {
        this.f26809b = sharedPreferences;
        this.f26808a = c6644t;
        this.f26810c = str;
    }

    /* renamed from: a */
    public static void m11815a(EnumC6706i0 enumC6706i0) {
        C6598H0 c6598h0;
        if (!C6644T.f26884j || (c6598h0 = f26807k) == null) {
            return;
        }
        String num = Integer.toString(enumC6706i0.f27111m);
        SharedPreferences sharedPreferences = c6598h0.f26809b;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        String m8427F = AbstractC5147m.m8427F("feature_usage_timestamp_reported_feature_", num);
        if (!sharedPreferences.contains(m8427F)) {
            m8427F = AbstractC5147m.m8427F("feature_usage_timestamp_detected_feature_", num);
        }
        edit.putLong(m8427F, System.currentTimeMillis()).apply();
        c6598h0.f26813f.add(enumC6706i0);
        c6598h0.f26812e.post(c6598h0.f26811d);
    }

    /* renamed from: b */
    public static EnumC6706i0 m11816b(String str) {
        EnumC6706i0 enumC6706i0 = EnumC6706i0.f27093n;
        switch (Integer.parseInt(str)) {
            case 0:
                return enumC6706i0;
            case 1:
                return EnumC6706i0.f27095o;
            case 2:
                return EnumC6706i0.f27097p;
            case 3:
                return EnumC6706i0.f27099q;
            case 4:
                return EnumC6706i0.f27101r;
            case 5:
                return EnumC6706i0.f27103s;
            case 6:
                return EnumC6706i0.f27104t;
            case 7:
                return EnumC6706i0.f27105u;
            case 8:
                return EnumC6706i0.f27106v;
            case 9:
                return EnumC6706i0.f27107w;
            case 10:
                return EnumC6706i0.f27108x;
            case 11:
                return EnumC6706i0.f27109y;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return EnumC6706i0.f27110z;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return EnumC6706i0.f27054A;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return EnumC6706i0.f27055B;
            case AbstractC12295c.f51960e /* 15 */:
                return EnumC6706i0.f27056C;
            case 16:
                return EnumC6706i0.f27057D;
            case 17:
                return EnumC6706i0.f27058E;
            case 18:
                return EnumC6706i0.f27059F;
            case 19:
                return EnumC6706i0.f27060G;
            case 20:
                return EnumC6706i0.f27061H;
            case 21:
                return EnumC6706i0.f27062I;
            case 22:
                return EnumC6706i0.f27063J;
            case 23:
                return EnumC6706i0.f27064K;
            case 24:
                return EnumC6706i0.f27065L;
            case 25:
                return EnumC6706i0.f27066M;
            case 26:
                return EnumC6706i0.f27067N;
            case 27:
                return EnumC6706i0.f27068O;
            case 28:
                return EnumC6706i0.f27069P;
            case 29:
                return EnumC6706i0.f27070Q;
            case 30:
                return EnumC6706i0.f27071R;
            case 31:
                return EnumC6706i0.f27072S;
            case 32:
                return EnumC6706i0.f27073T;
            case 33:
                return EnumC6706i0.f27074U;
            case 34:
                return EnumC6706i0.f27075V;
            case 35:
                return EnumC6706i0.f27076W;
            case 36:
                return EnumC6706i0.f27077X;
            case 37:
                return EnumC6706i0.f27078Y;
            case 38:
                return EnumC6706i0.f27079Z;
            case 39:
                return EnumC6706i0.f27080a0;
            case 40:
                return EnumC6706i0.f27081b0;
            case 41:
                return EnumC6706i0.f27082c0;
            case 42:
                return EnumC6706i0.f27083d0;
            case 43:
                return EnumC6706i0.f27084e0;
            case 44:
                return EnumC6706i0.f27085f0;
            case 45:
                return EnumC6706i0.f27086g0;
            case 46:
                return EnumC6706i0.f27087h0;
            case 47:
                return EnumC6706i0.f27088i0;
            case AbstractC12295c.f51961f /* 48 */:
                return EnumC6706i0.f27089j0;
            case 49:
                return EnumC6706i0.f27090k0;
            case 50:
                return EnumC6706i0.f27091l0;
            case 51:
                return EnumC6706i0.f27092m0;
            case 52:
                return EnumC6706i0.f27094n0;
            case 53:
                return EnumC6706i0.f27096o0;
            case 54:
                return EnumC6706i0.f27098p0;
            case 55:
                return EnumC6706i0.f27100q0;
            default:
                return null;
        }
    }

    /* renamed from: c */
    public final void m11817c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.f26809b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}
