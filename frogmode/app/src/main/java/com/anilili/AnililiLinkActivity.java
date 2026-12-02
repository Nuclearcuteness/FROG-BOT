package com.anilili;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p395t2.AbstractC10980c;
import p446z4.C12408D;
import p446z4.C12414J;
import p446z4.C12429Z;

/* loaded from: classes3.dex */
public final class AnililiLinkActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri data;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null) {
            C12414J c12414j = C12414J.f52388a;
            String uri = data.toString();
            AbstractC5444k.m9027g(uri, "toString(...)");
            String m12376y1 = AbstractC7049p.m12376y1('?', uri, uri);
            boolean m12384B0 = AbstractC7056w.m12384B0(AbstractC7049p.m12336H1(AbstractC7049p.m12376y1('#', m12376y1, m12376y1), '/'), "anilili://auth/simkl", true);
            if (m12384B0) {
                C3057n0.m5402f(C3057n0.f11008a, "auth", "simkl.callback", null, 12);
                String uri2 = data.toString();
                AbstractC5444k.m9027g(uri2, "toString(...)");
                C9528m0 c9528m0 = C12414J.f52399l;
                C12429Z c12429z = C12429Z.f52419a;
                c9528m0.getClass();
                c9528m0.m15773k(null, c12429z);
                AbstractC7635F.m13243x(C12414J.f52390c, null, null, new C12408D(uri2, null), 3);
            } else {
                AbstractC10980c.m17938t("Link forwarded scheme=", data.getScheme(), C3057n0.f11008a);
            }
            Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
            if (!m12384B0) {
                intent2.setAction("android.intent.action.VIEW");
                intent2.setData(data);
            }
            intent2.setFlags(872415232);
            startActivity(intent2);
        }
        finish();
    }
}
