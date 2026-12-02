package com.anilili.diagnostics;

import android.app.Activity;
import android.os.Bundle;
import p109M4.C3057n0;
import p109M4.C3081z0;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7640H0;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;

/* loaded from: classes3.dex */
public final class ShareDiagnosticsActivity extends Activity {

    /* renamed from: m */
    public final C10207e f26547m;

    public ShareDiagnosticsActivity() {
        C7640H0 m13223d = AbstractC7635F.m13223d();
        C10363e c10363e = AbstractC7655P.f31475a;
        this.f26547m = new C10207e(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C3057n0.f11008a.m5415e("ShareDiagnosticsActivity.onCreate");
        AbstractC7635F.m13243x(this.f26547m, null, null, new C3081z0(this, null), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC7635F.m13228i(this.f26547m, null);
        super.onDestroy();
    }
}
