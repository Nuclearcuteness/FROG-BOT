package com.anilili.data.discord;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import p031D4.AbstractC0600N;
import p031D4.C0624m;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;

/* loaded from: classes3.dex */
public final class DiscordOAuthCallbackActivity extends Activity {
    /* renamed from: a */
    public static void m11540a(Intent intent) {
        Uri data;
        String uri = (intent == null || (data = intent.getData()) == null) ? null : data.toString();
        if (uri == null) {
            C3057n0.m5402f(C3057n0.f11008a, "auth", "discord.callback_empty", null, 12);
            return;
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0624m c0624m = C0624m.f2214a;
        C3057n0.m5402f(c3057n0, "auth", "discord.callback", AbstractC1125G.m2225d0(new C0911j("answered", Boolean.valueOf(C0624m.m1477i(uri)))), 8);
        AbstractC0600N.f2148a.m15741r(uri);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m11540a(getIntent());
        finish();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m11540a(intent);
        finish();
    }
}
