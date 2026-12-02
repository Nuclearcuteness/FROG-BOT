package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.util.Log;
import java.nio.charset.Charset;
import p049F5.AbstractC1099g;
import p049F5.C1094b;
import p049F5.C1096d;
import p049F5.InterfaceC1101i;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

/* renamed from: com.google.android.gms.internal.cast.x2 */
/* loaded from: classes3.dex */
public final class C6768x2 implements InterfaceC1101i {

    /* renamed from: n */
    public static final C6700g2 f27195n = new C6700g2(1);

    /* renamed from: m */
    public final Object f27196m;

    public C6768x2(C6694f0 c6694f0) {
        this.f27196m = c6694f0;
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo1068a(AbstractC1099g abstractC1099g, int i8) {
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        C6694f0.m11983a(c6694f0, i8);
    }

    /* renamed from: b */
    public void m12067b(int i8, Object obj, InterfaceC6612K2 interfaceC6612K2) {
        C6684c2 c6684c2 = (C6684c2) this.f27196m;
        c6684c2.m11925N(i8, 3);
        interfaceC6612K2.mo11758c((AbstractC6662X1) obj, c6684c2.f26972b);
        c6684c2.m11925N(i8, 4);
    }

    /* renamed from: c */
    public void m12068c(int i8, Object obj, InterfaceC6612K2 interfaceC6612K2) {
        AbstractC6662X1 abstractC6662X1 = (AbstractC6662X1) obj;
        C6684c2 c6684c2 = (C6684c2) this.f27196m;
        c6684c2.m11926O((i8 << 3) | 2);
        c6684c2.m11926O(abstractC6662X1.mo11902a(interfaceC6612K2));
        interfaceC6612K2.mo11758c(abstractC6662X1, c6684c2.f26972b);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: g */
    public /* bridge */ /* synthetic */ void mo1072g(AbstractC1099g abstractC1099g, int i8) {
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        C6694f0.m11983a(c6694f0, i8);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: h */
    public void mo1073h(AbstractC1099g abstractC1099g, String str) {
        C6694f0.f27016j.m3977b("onSessionStarted with sessionId = %s", str);
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        c6694f0.m11985c();
        C6698g0 c6698g0 = c6694f0.f27023g;
        c6698g0.f27038f = str;
        c6694f0.f27017a.m11877a((C6762w0) c6694f0.f27019c.m11996b(c6698g0).m11997a(), 222);
        C6694f0.m11984b(c6694f0);
        c6694f0.m11987e();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c1  */
    @Override // p049F5.InterfaceC1101i
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo1074i(AbstractC1099g abstractC1099g, String str) {
        C6698g0 c6698g0;
        boolean z8 = false;
        C1930b c1930b = C6694f0.f27016j;
        c1930b.m3977b("onSessionResuming with sessionId = %s", str);
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        SharedPreferences sharedPreferences = c6694f0.f27022f;
        if (c6694f0.m11989g(str)) {
            c1930b.m3977b("Use the existing ApplicationAnalyticsSession if it is available and valid.", new Object[0]);
            AbstractC3556s.m6544e(c6694f0.f27023g);
        } else {
            BinderC6681c binderC6681c = c6694f0.f27018b;
            if (sharedPreferences == null) {
                C1930b c1930b2 = C6698g0.f27031k;
            } else {
                c6698g0 = new C6698g0(binderC6681c);
                c6698g0.f27041i = sharedPreferences.getBoolean("is_output_switcher_enabled", false);
                if (sharedPreferences.contains("application_id")) {
                    c6698g0.f27034b = sharedPreferences.getString("application_id", "");
                    if (sharedPreferences.contains("receiver_metrics_id")) {
                        c6698g0.f27035c = sharedPreferences.getString("receiver_metrics_id", "");
                        if (sharedPreferences.contains("analytics_session_id")) {
                            c6698g0.f27036d = sharedPreferences.getLong("analytics_session_id", 0L);
                            if (sharedPreferences.contains("event_sequence_number")) {
                                c6698g0.f27037e = sharedPreferences.getInt("event_sequence_number", 0);
                                if (sharedPreferences.contains("receiver_session_id")) {
                                    c6698g0.f27038f = sharedPreferences.getString("receiver_session_id", "");
                                    c6698g0.f27039g = sharedPreferences.getInt("device_capabilities", 0);
                                    c6698g0.f27040h = sharedPreferences.getString("device_model_name", "");
                                    c6698g0.f27042j = sharedPreferences.getInt("analytics_session_start_type", 0);
                                    c6694f0.f27023g = c6698g0;
                                    if (c6694f0.m11989g(str)) {
                                        c1930b.m3977b("The restored ApplicationAnalyticsSession is not valid, create a new one.", new Object[0]);
                                        C6698g0 c6698g02 = new C6698g0(binderC6681c);
                                        C6698g0.f27032l++;
                                        c6694f0.f27023g = c6698g02;
                                        C1096d c1096d = c6694f0.f27024h;
                                        if (c1096d != null && c1096d.f3893g.f27161k) {
                                            z8 = true;
                                        }
                                        c6698g02.f27041i = z8;
                                        C1930b c1930b3 = C1094b.f3856k;
                                        AbstractC3556s.m6541b();
                                        C1094b c1094b = C1094b.f3858m;
                                        AbstractC3556s.m6544e(c1094b);
                                        AbstractC3556s.m6541b();
                                        c6698g02.f27034b = c1094b.f3863e.f3874m;
                                        C6698g0 c6698g03 = c6694f0.f27023g;
                                        AbstractC3556s.m6544e(c6698g03);
                                        c6698g03.f27038f = str;
                                    } else {
                                        c1930b.m3977b("Use the restored ApplicationAnalyticsSession if it is valid.", new Object[0]);
                                        AbstractC3556s.m6544e(c6694f0.f27023g);
                                        C6698g0.f27032l = c6694f0.f27023g.f27036d + 1;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            c6698g0 = null;
            c6694f0.f27023g = c6698g0;
            if (c6694f0.m11989g(str)) {
            }
        }
        AbstractC3556s.m6544e(c6694f0.f27023g);
        C6758v0 m11996b = c6694f0.f27019c.m11996b(c6694f0.f27023g);
        C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
        m12027m.m11999c();
        C6742r0.m12032r((C6742r0) m12027m.f27051n, 10);
        m11996b.m12049e((C6742r0) m12027m.m11997a());
        C6738q0 m12027m2 = C6742r0.m12027m(m11996b.m12048d());
        m12027m2.m11999c();
        C6742r0.m12030p((C6742r0) m12027m2.f27051n, true);
        m11996b.m11999c();
        C6762w0.m12054p((C6762w0) m11996b.f27051n, (C6742r0) m12027m2.m11997a());
        c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 226);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: o */
    public /* synthetic */ void mo1076o(AbstractC1099g abstractC1099g) {
        ((C6694f0) this.f27196m).f27024h = (C1096d) abstractC1099g;
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: p */
    public void mo1077p(AbstractC1099g abstractC1099g, boolean z8) {
        C6694f0.f27016j.m3977b("onSessionResumed with wasSuspended = %b", Boolean.valueOf(z8));
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        c6694f0.m11985c();
        AbstractC3556s.m6544e(c6694f0.f27023g);
        C6758v0 m11996b = c6694f0.f27019c.m11996b(c6694f0.f27023g);
        C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
        m12027m.m11999c();
        C6742r0.m12030p((C6742r0) m12027m.f27051n, z8);
        m11996b.m11999c();
        C6762w0.m12054p((C6762w0) m11996b.f27051n, (C6742r0) m12027m.m11997a());
        c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 227);
        C6694f0.m11984b(c6694f0);
        c6694f0.m11987e();
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: r */
    public void mo1078r(AbstractC1099g abstractC1099g, int i8) {
        C6694f0.f27016j.m3977b("onSessionSuspended with reason = %d", Integer.valueOf(i8));
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        c6694f0.m11985c();
        AbstractC3556s.m6544e(c6694f0.f27023g);
        c6694f0.f27017a.m11877a(c6694f0.f27019c.m11995a(c6694f0.f27023g, i8), 225);
        C6694f0.m11984b(c6694f0);
        c6694f0.f27021e.removeCallbacks(c6694f0.f27020d);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: t */
    public void mo1080t(AbstractC1099g abstractC1099g) {
        C1930b c1930b = C6694f0.f27016j;
        c1930b.m3977b("onSessionStarting", new Object[0]);
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        if (c6694f0.f27023g != null) {
            Log.w(c1930b.f6967a, c1930b.m3979d("Start a session while there's already an active session. Create a new one.", new Object[0]));
        }
        c6694f0.m11986d();
        C6698g0 c6698g0 = c6694f0.f27023g;
        C6758v0 m11996b = c6694f0.f27019c.m11996b(c6698g0);
        if (c6698g0.f27042j == 1) {
            C6738q0 m12027m = C6742r0.m12027m(m11996b.m12048d());
            m12027m.m11999c();
            C6742r0.m12032r((C6742r0) m12027m.f27051n, 17);
            m11996b.m12049e((C6742r0) m12027m.m11997a());
        }
        c6694f0.f27017a.m11877a((C6762w0) m11996b.m11997a(), 221);
    }

    @Override // p049F5.InterfaceC1101i
    /* renamed from: w */
    public /* bridge */ /* synthetic */ void mo1083w(AbstractC1099g abstractC1099g, int i8) {
        C6694f0 c6694f0 = (C6694f0) this.f27196m;
        c6694f0.f27024h = (C1096d) abstractC1099g;
        C6694f0.m11983a(c6694f0, i8);
    }

    public C6768x2() {
        InterfaceC6572A2 interfaceC6572A2;
        try {
            interfaceC6572A2 = (InterfaceC6572A2) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC6572A2 = f27195n;
        }
        C6764w2 c6764w2 = new C6764w2(C6700g2.f27043b, interfaceC6572A2);
        Charset charset = AbstractC6732o2.f27140a;
        this.f27196m = c6764w2;
    }

    public C6768x2(C6684c2 c6684c2) {
        Charset charset = AbstractC6732o2.f27140a;
        this.f27196m = c6684c2;
        c6684c2.f26972b = this;
    }
}
