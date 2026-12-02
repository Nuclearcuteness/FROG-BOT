package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import p049F5.C1094b;
import p049F5.C1096d;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p220Z5.HandlerC5847e;

/* renamed from: com.google.android.gms.internal.cast.f0 */
/* loaded from: classes3.dex */
public final class C6694f0 {

    /* renamed from: j */
    public static final C1930b f27016j = new C1930b("ApplicationAnalytics", null);

    /* renamed from: a */
    public final C6644T f27017a;

    /* renamed from: b */
    public final BinderC6681c f27018b;

    /* renamed from: c */
    public final C6702h0 f27019c;

    /* renamed from: f */
    public final SharedPreferences f27022f;

    /* renamed from: g */
    public C6698g0 f27023g;

    /* renamed from: h */
    public C1096d f27024h;

    /* renamed from: i */
    public boolean f27025i;

    /* renamed from: e */
    public final HandlerC5847e f27021e = new HandlerC5847e(Looper.getMainLooper(), 3);

    /* renamed from: d */
    public final RunnableC6761w f27020d = new RunnableC6761w(1, this);

    public C6694f0(SharedPreferences sharedPreferences, C6644T c6644t, BinderC6681c binderC6681c, Bundle bundle, String str) {
        this.f27022f = sharedPreferences;
        this.f27017a = c6644t;
        this.f27018b = binderC6681c;
        this.f27019c = new C6702h0(str, bundle);
    }

    /* renamed from: a */
    public static void m11983a(C6694f0 c6694f0, int i8) {
        f27016j.m3977b("log session ended with error = %d", Integer.valueOf(i8));
        c6694f0.m11985c();
        c6694f0.f27017a.m11877a(c6694f0.f27019c.m11995a(c6694f0.f27023g, i8), 228);
        c6694f0.f27021e.removeCallbacks(c6694f0.f27020d);
        if (c6694f0.f27025i) {
            return;
        }
        c6694f0.f27023g = null;
    }

    /* renamed from: b */
    public static void m11984b(C6694f0 c6694f0) {
        C6698g0 c6698g0 = c6694f0.f27023g;
        c6698g0.getClass();
        SharedPreferences sharedPreferences = c6694f0.f27022f;
        if (sharedPreferences == null) {
            return;
        }
        C6698g0.f27031k.m3977b("Save the ApplicationAnalyticsSession to SharedPreferences %s", sharedPreferences);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("application_id", c6698g0.f27034b);
        edit.putString("receiver_metrics_id", c6698g0.f27035c);
        edit.putLong("analytics_session_id", c6698g0.f27036d);
        edit.putInt("event_sequence_number", c6698g0.f27037e);
        edit.putString("receiver_session_id", c6698g0.f27038f);
        edit.putInt("device_capabilities", c6698g0.f27039g);
        edit.putString("device_model_name", c6698g0.f27040h);
        edit.putInt("analytics_session_start_type", c6698g0.f27042j);
        edit.putBoolean("is_output_switcher_enabled", c6698g0.f27041i);
        edit.apply();
    }

    /* renamed from: c */
    public final void m11985c() {
        CastDevice castDevice;
        C6698g0 c6698g0;
        if (!m11988f()) {
            C1930b c1930b = f27016j;
            Log.w(c1930b.f6967a, c1930b.m3979d("The analyticsSession should not be null for logging. Create a dummy one.", new Object[0]));
            m11986d();
            return;
        }
        C1096d c1096d = this.f27024h;
        if (c1096d != null) {
            AbstractC3556s.m6541b();
            castDevice = c1096d.f3897k;
        } else {
            castDevice = null;
        }
        if (castDevice != null) {
            String str = this.f27023g.f27035c;
            String str2 = castDevice.f26635x;
            if (!TextUtils.equals(str, str2) && (c6698g0 = this.f27023g) != null) {
                c6698g0.f27035c = str2;
                c6698g0.f27039g = castDevice.f26632u;
                c6698g0.f27040h = castDevice.f26628q;
            }
        }
        AbstractC3556s.m6544e(this.f27023g);
    }

    /* renamed from: d */
    public final void m11986d() {
        CastDevice castDevice;
        C6698g0 c6698g0;
        f27016j.m3977b("Create a new ApplicationAnalyticsSession based on CastSession", new Object[0]);
        C6698g0 c6698g02 = new C6698g0(this.f27018b);
        C6698g0.f27032l++;
        this.f27023g = c6698g02;
        C1096d c1096d = this.f27024h;
        c6698g02.f27041i = c1096d != null && c1096d.f3893g.f27161k;
        C1930b c1930b = C1094b.f3856k;
        AbstractC3556s.m6541b();
        C1094b c1094b = C1094b.f3858m;
        AbstractC3556s.m6544e(c1094b);
        AbstractC3556s.m6541b();
        c6698g02.f27034b = c1094b.f3863e.f3874m;
        C1096d c1096d2 = this.f27024h;
        if (c1096d2 == null) {
            castDevice = null;
        } else {
            AbstractC3556s.m6541b();
            castDevice = c1096d2.f3897k;
        }
        if (castDevice != null && (c6698g0 = this.f27023g) != null) {
            c6698g0.f27035c = castDevice.f26635x;
            c6698g0.f27039g = castDevice.f26632u;
            c6698g0.f27040h = castDevice.f26628q;
        }
        C6698g0 c6698g03 = this.f27023g;
        AbstractC3556s.m6544e(c6698g03);
        C1096d c1096d3 = this.f27024h;
        c6698g03.f27042j = c1096d3 != null ? c1096d3.m2213b() : 0;
        AbstractC3556s.m6544e(this.f27023g);
    }

    /* renamed from: e */
    public final void m11987e() {
        HandlerC5847e handlerC5847e = this.f27021e;
        AbstractC3556s.m6544e(handlerC5847e);
        RunnableC6761w runnableC6761w = this.f27020d;
        AbstractC3556s.m6544e(runnableC6761w);
        handlerC5847e.postDelayed(runnableC6761w, 300000L);
    }

    /* renamed from: f */
    public final boolean m11988f() {
        String str;
        C6698g0 c6698g0 = this.f27023g;
        C1930b c1930b = f27016j;
        if (c6698g0 == null) {
            c1930b.m3977b("The analytics session is null when matching with application ID.", new Object[0]);
            return false;
        }
        C1930b c1930b2 = C1094b.f3856k;
        AbstractC3556s.m6541b();
        C1094b c1094b = C1094b.f3858m;
        AbstractC3556s.m6544e(c1094b);
        AbstractC3556s.m6541b();
        String str2 = c1094b.f3863e.f3874m;
        if (str2 == null || (str = this.f27023g.f27034b) == null || !TextUtils.equals(str, str2)) {
            c1930b.m3977b("The analytics session doesn't match the application ID %s", str2);
            return false;
        }
        AbstractC3556s.m6544e(this.f27023g);
        return true;
    }

    /* renamed from: g */
    public final boolean m11989g(String str) {
        String str2;
        if (!m11988f()) {
            return false;
        }
        AbstractC3556s.m6544e(this.f27023g);
        if (str != null && (str2 = this.f27023g.f27038f) != null && TextUtils.equals(str2, str)) {
            return true;
        }
        f27016j.m3977b("The analytics session doesn't match the receiver session ID %s.", str);
        return false;
    }
}
