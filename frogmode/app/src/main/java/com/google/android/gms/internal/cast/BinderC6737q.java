package com.google.android.gms.internal.cast;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import androidx.mediarouter.media.MediaTransferReceiver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p049F5.AbstractBinderC1104l;
import p049F5.C1095c;
import p083J5.C1930b;
import p083J5.C1945q;
import p335m2.C10127h;
import p403u3.C11272S;
import p436y3.AbstractC12105q;
import p436y3.C12068C;
import p436y3.C12104p;
import p436y3.C12112x;

/* renamed from: com.google.android.gms.internal.cast.q */
/* loaded from: classes3.dex */
public final class BinderC6737q extends AbstractBinderC1104l {

    /* renamed from: l */
    public static final C1930b f27156l = new C1930b("MediaRouterProxy", null);

    /* renamed from: g */
    public final C12068C f27157g;

    /* renamed from: h */
    public final C1095c f27158h;

    /* renamed from: i */
    public final HashMap f27159i;

    /* renamed from: j */
    public final C6749t f27160j;

    /* renamed from: k */
    public final boolean f27161k;

    public BinderC6737q(Context context, C12068C c12068c, C1095c c1095c, C1945q c1945q) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", 1);
        this.f27159i = new HashMap();
        this.f27157g = c12068c;
        this.f27158h = c1095c;
        int i8 = Build.VERSION.SDK_INT;
        C1930b c1930b = f27156l;
        if (i8 <= 32) {
            Log.i(c1930b.f6967a, c1930b.m3979d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        c1930b.m3977b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.f27160j = new C6749t(c1095c);
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f27161k = !isEmpty;
        if (!isEmpty) {
            C6598H0.m11815a(EnumC6706i0.f27076W);
        }
        c1945q.m4016d(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).m1209a(new C11272S(this, 24, c1095c));
    }

    /* renamed from: Q1 */
    public final void m12022Q1(C6062z c6062z) {
        this.f27157g.getClass();
        C12068C.m19243b();
        C12112x m19244c = C12068C.m19244c();
        m19244c.f51078E = c6062z;
        C10127h c10127h = c6062z != null ? new C10127h(m19244c, c6062z) : null;
        C10127h c10127h2 = m19244c.f51077D;
        if (c10127h2 != null) {
            c10127h2.m16239q();
        }
        m19244c.f51077D = c10127h;
        if (c10127h != null) {
            m19244c.m19348m();
        }
    }

    /* renamed from: R1 */
    public final void m12023R1(C12104p c12104p, int i8) {
        Set set = (Set) this.f27159i.get(c12104p);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f27157g.m19252a(c12104p, (AbstractC12105q) it.next(), i8);
        }
    }

    /* renamed from: S1 */
    public final void m12024S1(C12104p c12104p) {
        Set set = (Set) this.f27159i.get(c12104p);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.f27157g.m19253j((AbstractC12105q) it.next());
        }
    }
}
