package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.w */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC6761w implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f27182m;

    /* renamed from: n */
    public final /* synthetic */ Object f27183n;

    public /* synthetic */ RunnableC6761w(int i8, Object obj) {
        this.f27182m = i8;
        this.f27183n = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27182m) {
            case 0:
                List list = ((C6765x) this.f27183n).f27190e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                C6694f0 c6694f0 = (C6694f0) this.f27183n;
                C6698g0 c6698g0 = c6694f0.f27023g;
                if (c6698g0 != null) {
                    c6694f0.f27017a.m11877a((C6762w0) c6694f0.f27019c.m11996b(c6698g0).m11997a(), 223);
                }
                c6694f0.m11987e();
                return;
            default:
                C6598H0 c6598h0 = (C6598H0) this.f27183n;
                if (c6598h0.f26813f.isEmpty()) {
                    return;
                }
                HashSet hashSet = c6598h0.f26814g;
                HashSet hashSet2 = c6598h0.f26813f;
                long j8 = true != hashSet.equals(hashSet2) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j9 = c6598h0.f26815h;
                if (j9 == 0 || currentTimeMillis - j9 >= j8) {
                    C6598H0.f26805i.m3977b("Upload the feature usage report.", new Object[0]);
                    C6730o0 m12019l = C6734p0.m12019l();
                    String str = C6598H0.f26806j;
                    m12019l.m11999c();
                    C6734p0.m12021n((C6734p0) m12019l.f27051n, str);
                    m12019l.m11999c();
                    C6734p0.m12020m((C6734p0) m12019l.f27051n, c6598h0.f26810c);
                    C6734p0 c6734p0 = (C6734p0) m12019l.m11997a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet2);
                    C6714k0 m12013l = C6718l0.m12013l();
                    m12013l.m11999c();
                    C6718l0.m12015n((C6718l0) m12013l.f27051n, arrayList);
                    m12013l.m11999c();
                    C6718l0.m12014m((C6718l0) m12013l.f27051n, c6734p0);
                    C6718l0 c6718l0 = (C6718l0) m12013l.m11997a();
                    C6758v0 m12051m = C6762w0.m12051m();
                    m12051m.m11999c();
                    C6762w0.m12057s((C6762w0) m12051m.f27051n, c6718l0);
                    c6598h0.f26808a.m11877a((C6762w0) m12051m.m11997a(), 243);
                    SharedPreferences sharedPreferences = c6598h0.f26809b;
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet.equals(hashSet2)) {
                        hashSet.clear();
                        hashSet.addAll(hashSet2);
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((EnumC6706i0) it.next()).f27111m);
                            String m8427F = AbstractC5147m.m8427F("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(m8427F)) {
                                m8427F = AbstractC5147m.m8427F("feature_usage_timestamp_detected_feature_", num);
                            }
                            String m8427F2 = AbstractC5147m.m8427F("feature_usage_timestamp_reported_feature_", num);
                            if (!TextUtils.equals(m8427F, m8427F2)) {
                                long j10 = sharedPreferences.getLong(m8427F, 0L);
                                edit.remove(m8427F);
                                if (j10 != 0) {
                                    edit.putLong(m8427F2, j10);
                                }
                            }
                        }
                    }
                    c6598h0.f26815h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
        }
    }
}
